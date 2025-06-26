package com.wt.admin3.domain.vo;

import com.wt.admin3.util.AssertUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserVO implements Serializable {

    private Integer id;

    private String token;

    private Integer tenantId;

    private String nickName;

    private String email;

    private Date expiredTime;

    private SysRoleVO role;

    private Boolean update;

    private Boolean expired;

}
