package com.dezhong.adx.rtb.manager.microengine.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * MicroEngine User
 *
 * @author jackson
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEngineUser {
    private String id;
    private String gender;
    private Integer age;
    private List<String> audience_tag;
    private List<String> app_list;
}

