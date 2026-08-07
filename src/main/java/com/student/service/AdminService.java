package com.student.service;

import java.util.List;

import com.student.entity.Admin;

public interface AdminService {

    Admin saveAdmin(Admin admin);

    Admin getAdminById(int adminId);

    List<Admin> getAllAdmins();

    Admin updateAdmin(int adminId, Admin admin);

    String deleteAdmin(int adminId);

    Admin getAdminByEmail(String adminEmail);
}