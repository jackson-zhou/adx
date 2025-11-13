package com.dezhong.adx.rtb.manager.microengine.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * MicroEngine Imp
 *
 * @author jackson
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEngineImp {

    private String id;
    private String slotid;
    private Integer w;
    private Integer h;
    private Integer minduration;
    private Integer maxduration;
    private List<Integer> formids;
    private Integer adtype;
    private List<Integer> ctype;
    private Float bidfloor;
    private Integer bidtype;
    private MicroEnginePmp pmp;
    private Integer secure;
    private List<Integer> support_interact;
    private List<Integer> support_size_type;
}

