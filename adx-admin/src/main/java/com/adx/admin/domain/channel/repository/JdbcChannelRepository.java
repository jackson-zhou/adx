package com.adx.admin.domain.channel.repository;

import com.adx.admin.domain.channel.dto.ChannelListRequest;
import com.adx.admin.domain.channel.dto.ChannelNameResponse;
import com.adx.admin.domain.channel.model.Channel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 渠道仓储 JDBC 实现
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class JdbcChannelRepository implements ChannelRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<Channel> findAll(ChannelListRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT wuc.channel_id, wuc.account_id, wuc.ekey, wuc.uri, wuc.macro_params, ");
        sql.append("wuc.channel_name, wuc.account_nature, wuc.company_name, wuc.contact_name, ");
        sql.append("wuc.contact_phone, wuc.channel_type, wuc.image_url, wuc.tax_point, ");
        sql.append("wuc.on_the_order, wuc.bank_name, wuc.bank, wuc.bank_account, ");
        sql.append("wuc.subject_id, wuc.channel_subject ");
        sql.append("FROM web_user_channel wuc ");
        sql.append("LEFT JOIN web_user_account wua ON wuc.account_id = wua.account_id ");
        sql.append("WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (request.getChannelType() != null) {
            sql.append("AND wuc.channel_type = ? ");
            params.add(request.getChannelType());
        }

        if (request.getIsEnable() != null) {
            sql.append("AND wua.is_enable = ? ");
            params.add(request.getIsEnable());
        }

        if (StringUtils.hasText(request.getSearchKey())) {
            sql.append("AND (wuc.channel_name LIKE ? OR wuc.company_name LIKE ? OR wua.account_name LIKE ?) ");
            String searchPattern = "%" + request.getSearchKey() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        sql.append("ORDER BY wuc.channel_id DESC ");
        sql.append("LIMIT ? OFFSET ? ");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());

        return jdbcTemplate.query(sql.toString(), params.toArray(), new ChannelRowMapper());
    }

    @Override
    public Long count(ChannelListRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(*) ");
        sql.append("FROM web_user_channel wuc ");
        sql.append("LEFT JOIN web_user_account wua ON wuc.account_id = wua.account_id ");
        sql.append("WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (request.getChannelType() != null) {
            sql.append("AND wuc.channel_type = ? ");
            params.add(request.getChannelType());
        }

        if (request.getIsEnable() != null) {
            sql.append("AND wua.is_enable = ? ");
            params.add(request.getIsEnable());
        }

        if (StringUtils.hasText(request.getSearchKey())) {
            sql.append("AND (wuc.channel_name LIKE ? OR wuc.company_name LIKE ? OR wua.account_name LIKE ?) ");
            String searchPattern = "%" + request.getSearchKey() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        Long result = jdbcTemplate.queryForObject(sql.toString(), params.toArray(), Long.class);
        return result != null ? result : 0L;
    }

    @Override
    public Optional<Channel> findById(Integer channelId) {
        String sql = "SELECT channel_id, account_id, ekey, uri, macro_params, channel_name, " +
                "account_nature, company_name, contact_name, contact_phone, channel_type, " +
                "image_url, tax_point, on_the_order, bank_name, bank, bank_account, " +
                "subject_id, channel_subject " +
                "FROM web_user_channel WHERE channel_id = ?";
        List<Channel> channels = jdbcTemplate.query(sql, new ChannelRowMapper(), channelId);
        return channels.isEmpty() ? Optional.empty() : Optional.of(channels.get(0));
    }

    @Override
    public void save(Channel channel) {
        // 注意：渠道创建需要同时创建用户账号，这里简化处理
        String sql = "INSERT INTO web_user_channel (account_id, ekey, uri, macro_params, channel_name, " +
                "account_nature, company_name, contact_name, contact_phone, channel_type, " +
                "image_url, tax_point, on_the_order, bank_name, bank, bank_account, " +
                "subject_id, channel_subject) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                channel.getAccountId(),
                channel.getEkey(),
                channel.getUri(),
                channel.getMacroParams(),
                channel.getChannelName(),
                channel.getAccountNature(),
                channel.getCompanyName(),
                channel.getContactName(),
                channel.getContactPhone(),
                channel.getChannelType(),
                channel.getImageUrl(),
                channel.getTaxPoint(),
                channel.getOnTheOrder(),
                channel.getBankName(),
                channel.getBank(),
                channel.getBankAccount(),
                channel.getSubjectId(),
                channel.getChannelSubject());
    }

    @Override
    public void update(Channel channel) {
        String sql = "UPDATE web_user_channel SET ekey = ?, uri = ?, macro_params = ?, channel_name = ?, " +
                "account_nature = ?, company_name = ?, contact_name = ?, contact_phone = ?, " +
                "channel_type = ?, image_url = ?, tax_point = ?, on_the_order = ?, " +
                "bank_name = ?, bank = ?, bank_account = ?, subject_id = ?, channel_subject = ? " +
                "WHERE channel_id = ?";
        jdbcTemplate.update(sql,
                channel.getEkey(),
                channel.getUri(),
                channel.getMacroParams(),
                channel.getChannelName(),
                channel.getAccountNature(),
                channel.getCompanyName(),
                channel.getContactName(),
                channel.getContactPhone(),
                channel.getChannelType(),
                channel.getImageUrl(),
                channel.getTaxPoint(),
                channel.getOnTheOrder(),
                channel.getBankName(),
                channel.getBank(),
                channel.getBankAccount(),
                channel.getSubjectId(),
                channel.getChannelSubject(),
                channel.getChannelId());
    }

    @Override
    public void delete(Integer channelId) {
        // 软删除：更新关联账号状态
        String sql = "UPDATE web_user_account SET is_enable = 0 " +
                "WHERE account_id = (SELECT account_id FROM web_user_channel WHERE channel_id = ?)";
        jdbcTemplate.update(sql, channelId);
    }

    @Override
    public List<ChannelNameResponse.ChannelNameItem> findChannelNames(Integer channelType) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT channel_id, channel_name, channel_type ");
        sql.append("FROM web_user_channel WHERE 1=1 ");
        List<Object> params = new ArrayList<>();
        
        if (channelType != null) {
            sql.append("AND channel_type = ? ");
            params.add(channelType);
        }
        
        sql.append("ORDER BY channel_id DESC");
        
        return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) -> 
            ChannelNameResponse.ChannelNameItem.builder()
                .channelId(rs.getInt("channel_id"))
                .channelName(rs.getString("channel_name"))
                .channelType(rs.getInt("channel_type"))
                .build()
        );
    }

    private static class ChannelRowMapper implements RowMapper<Channel> {
        @Override
        public Channel mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Channel.builder()
                    .channelId(rs.getInt("channel_id"))
                    .accountId(rs.getInt("account_id"))
                    .ekey(rs.getString("ekey"))
                    .uri(rs.getString("uri"))
                    .macroParams(rs.getString("macro_params"))
                    .channelName(rs.getString("channel_name"))
                    .accountNature(rs.getInt("account_nature"))
                    .companyName(rs.getString("company_name"))
                    .contactName(rs.getString("contact_name"))
                    .contactPhone(rs.getString("contact_phone"))
                    .channelType(rs.getInt("channel_type"))
                    .imageUrl(rs.getString("image_url"))
                    .taxPoint(rs.getString("tax_point"))
                    .onTheOrder(rs.getBigDecimal("on_the_order") != null ? 
                        BigInteger.valueOf(rs.getBigDecimal("on_the_order").longValue()) : null)
                    .bankName(rs.getString("bank_name"))
                    .bank(rs.getString("bank"))
                    .bankAccount(rs.getString("bank_account"))
                    .subjectId(rs.getInt("subject_id"))
                    .channelSubject(rs.getInt("channel_subject"))
                    .build();
        }
    }
}

