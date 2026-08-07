package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Admin;
import com.student.exception.AdminNotFoundException;
import com.student.repository.AdminRepository;
import com.student.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public Admin getAdminById(int adminId) {
        return adminRepository.findById(adminId)
                .orElseThrow(() -> new AdminNotFoundException("Admin Not Found"));
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public Admin updateAdmin(int adminId, Admin admin) {

        Admin dbAdmin = getAdminById(adminId);

        dbAdmin.setAdminEmail(admin.getAdminEmail());
        dbAdmin.setAdminPassword(admin.getAdminPassword());
        dbAdmin.setAdminDepartment(admin.getAdminDepartment());

        return adminRepository.save(dbAdmin);
    }

    @Override
    public String deleteAdmin(int adminId) {

        Admin admin = getAdminById(adminId);
        adminRepository.delete(admin);

        return "Admin Deleted Successfully";
    }

    @Override
    public Admin getAdminByEmail(String adminEmail) {

        return adminRepository.findByAdminEmail(adminEmail)
                .orElseThrow(() -> new AdminNotFoundException("Admin Not Found"));
    }

}