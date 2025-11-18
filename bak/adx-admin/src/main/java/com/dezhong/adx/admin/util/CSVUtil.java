package com.dezhong.adx.admin.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.admin.annotation.CsvFieldMeta;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.BOMInputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CSV 工具类
 *
 * @author cjf on 2018/1/3.
 */
public class CSVUtil {

    private static final Logger logger = LoggerFactory.getLogger(CSVUtil.class);

    private static final String SPLITTER_COMMA = ",";

    /**
     * 将对象变成 CSV 保存的格式
     *
     * @param codSeq     是否生成序列号
     * @param exportData 集合对象
     * @param destClazz  集合中遍历的对象
     * @return String
     */
    public static String createCSVString(Boolean codSeq, List<?> exportData, Class<?> destClazz) throws IntrospectionException, InvocationTargetException, IllegalAccessException {

        StringBuilder total = new StringBuilder();

        Field[] fs = destClazz.getDeclaredFields();
        if (codSeq) {
            total.append("序号" + ",");
        }

        // 必须用 rowMapper 来作为循环体，获取target
        int num = 0;
        for (Object target : exportData) {
            StringBuilder tempDate = new StringBuilder();
            if (codSeq) {
                num++;
                tempDate.append(num).append(",");
            }
            // 通过反射获取对象中的值
            for (Field f : fs) {
                if ("serialVersionUID".equals(f.getName())) {
                    continue;
                }
                PropertyDescriptor descriptor = new PropertyDescriptor(f.getName(), destClazz);
                Method getMethod = descriptor.getReadMethod();

                tempDate.append(getMethod.invoke(target)).append(",");

            }
            total.append(tempDate.replace(tempDate.length() - 1, tempDate.length(), "\n"));
        }
        return total.toString();
    }

    /**
     * 封装数据
     */
    public static String packageData(String data, String[] column) {
        StringBuilder total = new StringBuilder();

        JSONArray list = JSON.parseArray(data);
        for (int i = 0; i < list.size(); ++i) {
            JSONObject item = list.getJSONObject(i);
            for (String aColumn : column) {
                total.append(item.get(aColumn) == null ? "" : item.get(aColumn).toString().replace(",", "/")).append(",");
            }
            total.append("\n");
        }
        return total.toString();
    }


    /**
     * 将对象变成 CSV 保存的格式
     *
     * @param exportData 集合对象
     * @param destClazz  集合中遍历的对象
     * @return String
     */
    public static String generateCsvContent(List<?> exportData, Class<?> destClazz) {

        if (exportData == null || exportData.size() == 0) {
            return "";
        }

        StringBuilder total = new StringBuilder();

        // 排序字段
        List<Field> fields = sortField(destClazz);
        // 生成标题
        total.append(generateCsvHeader(fields));

        for (Object target : exportData) {
            StringBuilder tempDate = new StringBuilder();
            fields.forEach(p -> {
                try {
                    PropertyDescriptor descriptor = new PropertyDescriptor(p.getName(), destClazz);
                    Method getMethod = descriptor.getReadMethod();
                    Object res = getMethod.invoke(target);
                    tempDate.append(res != null ? res : 0).append(SPLITTER_COMMA);
                } catch (Exception e) {
                    logger.info("CSV 反射实体异常：{}", e.getMessage());
                }
            });
            tempDate.deleteCharAt(tempDate.length() - 1).append("\n");
            total.append(tempDate);
        }
        return total.toString();

    }

    private static String generateCsvHeader(List<Field> fields) {
        StringBuilder header = new StringBuilder();
        fields.forEach(p -> header.append(p.getAnnotation(ApiModelProperty.class).value()).append(SPLITTER_COMMA));
        header.deleteCharAt(header.length() - 1).append("\n");
        return header.toString();
    }

    private static List<Field> sortField(Class<?> destClazz) {
        List<Field> fields = new ArrayList<>();
        Class<?> currentClass = destClazz;
        while (currentClass != null) {
            final Field[] declaredFields = currentClass.getDeclaredFields();
            Collections.addAll(fields, declaredFields);
            currentClass = currentClass.getSuperclass();
        }

        fields = fields.stream()
                .filter(field -> field.isAnnotationPresent(ApiModelProperty.class))
                .filter(field -> {
                    if (field.isAnnotationPresent(CsvFieldMeta.class)) {
                        return field.getAnnotation(CsvFieldMeta.class).required();
                    } else {
                        return true;
                    }
                }).collect(Collectors.toList());

        fields.sort((o1, o2) -> {
            ApiModelProperty meta1 = o1.getAnnotation(ApiModelProperty.class);
            ApiModelProperty meta2 = o2.getAnnotation(ApiModelProperty.class);
            return Integer.compare(meta1.position(), meta2.position());
        });
        return fields;
    }


    /**
     * csv 转化为对象
     *
     * @param inputStream CSV 输入流
     * @param charsetName CSV 编码格式
     * @param destClazz   对象类型
     * @param <T>         对象类型
     * @return List 返回数据集
     * @throws IOException 异常
     */
    public static <T> List<T> analysisCSV(InputStream inputStream, String charsetName, Class<T> destClazz) throws IOException {

        CsvMapper csvMapper = new CsvMapper();
        CsvSchema csvSchema;
        if (destClazz.isAnnotationPresent(JsonPropertyOrder.class)) {
            // Schema from POJO (usually has @JsonPropertyOrder annotation)
            csvSchema = csvMapper.schemaFor(destClazz).withHeader();
        } else {
            //使用csv文件的第一行列名作为schema，
            //但这种方式就没办法定义每个字段的类型，只有个名字而已
            csvSchema = CsvSchema.builder().setUseHeader(true).build();
        }

        MappingIterator<T> mappingIterator;
        BOMInputStream bomi = new BOMInputStream(inputStream, false);
        if (bomi.hasBOM()) {
            mappingIterator = csvMapper.readerFor(destClazz).with(csvSchema).readValues(bomi);
        } else {
            mappingIterator = csvMapper.readerFor(destClazz).with(csvSchema).readValues(new InputStreamReader(bomi, "gbk"));
        }
        return mappingIterator.readAll();
    }

    /**
     * csv 转化为对象
     *
     * @param inputStream CSV 输入流
     * @param charsetName CSV 编码格式
     * @param destClazz   对象类型
     * @param <T>         对象类型
     * @param ignoreRow   忽略行数
     * @return List 返回数据集
     * @throws IOException 异常
     */
    public static <T> List<T> analysisCSV(InputStream inputStream, String charsetName, Class<T> destClazz, int[] ignoreRow) throws IOException {

        // 去掉 csv 文件的说明列
        List<String> content = IOUtils.readLines(inputStream, charsetName);
        StringBuilder csvData = new StringBuilder();
        if (!CollectionUtils.isEmpty(content)) {
            int count = 0;
            for (int row : ignoreRow) {
                count++;
                if (content.size() >= row) {
                    content.remove(row - count);
                }
            }
            content.forEach(item -> csvData.append(item, 0, item.length() - 1).append("\r\n"));
        }
        return analysisCSV(IOUtils.toInputStream(csvData, charsetName), charsetName, destClazz);
    }


}
