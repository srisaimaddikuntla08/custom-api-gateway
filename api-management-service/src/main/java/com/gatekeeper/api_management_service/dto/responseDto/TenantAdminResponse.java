package com.gatekeeper.api_management_service.dto.responseDto;


import com.gatekeeper.api_management_service.entity.ManagementUser;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TenantAdminResponse {

    private Long id;
    private Long organization;
    private String username;
    private boolean enabled;


    public static TenantAdminResponse from(ManagementUser user){
        return new TenantAdminResponse(user.getId(),user.getOrganization().getId(),user.getUsername(),user.isEnabled());
    }

}
