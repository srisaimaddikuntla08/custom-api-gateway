package com.gatekeeper.api_management_service.controller;


import com.gatekeeper.api_management_service.dto.requestDto.OrganizationRequest;
import com.gatekeeper.api_management_service.dto.requestDto.OrganizationStatusRequest;
import com.gatekeeper.api_management_service.dto.requestDto.TenantAdminRequest;
import com.gatekeeper.api_management_service.dto.responseDto.OrganizationResponse;
import com.gatekeeper.api_management_service.dto.responseDto.TenantAdminResponse;
import com.gatekeeper.api_management_service.service.PlatformOrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platform/organizations")
public class PlatformOrganizationController {


    private final PlatformOrganizationService platformOrganizationService;


    public PlatformOrganizationController(PlatformOrganizationService platformOrganizationService){
        this.platformOrganizationService = platformOrganizationService;
    }


    @PostMapping
    public ResponseEntity<OrganizationResponse> create(@Valid @RequestBody OrganizationRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(platformOrganizationService.create(request));


    }

    @GetMapping
    public ResponseEntity<List<OrganizationResponse>> findAll(){
        return ResponseEntity.ok(platformOrganizationService.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<OrganizationResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(platformOrganizationService.findById(id));
    }


    @PutMapping("{id}")
    public ResponseEntity<OrganizationResponse> update(@PathVariable Long id,@Valid @RequestBody OrganizationRequest request){

        return ResponseEntity.ok(platformOrganizationService.update(id,request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrganizationResponse> changeStatus(@PathVariable Long id,@Valid @RequestBody OrganizationStatusRequest request){
        return ResponseEntity.ok(platformOrganizationService.changeStatus(id,request));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        platformOrganizationService.delete(id);
        return ResponseEntity.noContent().build();
    }





    @PostMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<TenantAdminResponse> createTenantAdmin(@PathVariable Long organizationId,
                                                                 @Valid @RequestBody TenantAdminRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(platformOrganizationService.createTenantAdmin(organizationId, request));
    }

    @GetMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<TenantAdminResponse> getTenantAdmin(@PathVariable Long organizationId) {
        return ResponseEntity.ok(platformOrganizationService.getTenantAdmin(organizationId));
    }

    @PutMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<TenantAdminResponse> updateTenantAdmin(@PathVariable Long organizationId,
                                                                 @Valid @RequestBody TenantAdminRequest request) {
        return ResponseEntity.ok(platformOrganizationService.updateTenantAdmin(organizationId, request));
    }

    @DeleteMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<Void> deleteTenantAdmin(@PathVariable Long organizationId) {
        platformOrganizationService.deleteTenantAdmin(organizationId);
        return ResponseEntity.noContent().build();
    }






}
