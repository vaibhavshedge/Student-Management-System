package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.student.entity.Admin;
import com.student.response.APIResponse;
import com.student.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping
    public ResponseEntity<APIResponse<Admin>> saveAdmin(@RequestBody @Valid Admin admin) {

        return new ResponseEntity<>(
                new APIResponse<>(201, "Admin Saved Successfully", adminService.saveAdmin(admin)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Admin>> getAdminById(@PathVariable int id) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Admin Found", adminService.getAdminById(id)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Admin>>> getAllAdmins() {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Admins Retrieved Successfully", adminService.getAllAdmins()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Admin>> updateAdmin(@PathVariable int id,
            @RequestBody @Valid Admin admin) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Admin Updated Successfully", adminService.updateAdmin(id, admin)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteAdmin(@PathVariable int id) {

        return ResponseEntity.ok(
                new APIResponse<>(200, adminService.deleteAdmin(id), null));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<APIResponse<Admin>> getAdminByEmail(@PathVariable String email) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Admin Found", adminService.getAdminByEmail(email)));
    }
}