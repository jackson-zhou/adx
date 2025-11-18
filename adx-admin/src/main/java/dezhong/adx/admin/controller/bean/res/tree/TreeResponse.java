package com.dezhong.adx.admin.controller.bean.res.tree;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

/**
 * 树状结构Response DTO
 *
 * @author Yuxh
 * @date 2019/3/25
 */
@Data
public class TreeResponse {

    private Integer id;
    private String value;
    private String label;
    private String type;
    private Integer pId;
    //查询菜单中需要用到
    private String path;
    private String icon;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<TreeResponse> children = null;

}
