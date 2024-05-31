package com.wt.scaffold.domain.vo;

import com.wt.scaffold.domain.entity.sys.SysRoleEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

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

    private SysRoleVO role;

}
