package com.irctc.onlinetrainticketbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.irctc.onlinetrainticketbooking.dto.Admin;
import com.irctc.onlinetrainticketbooking.repsonse.ResponseStructure;
import com.irctc.onlinetrainticketbooking.service.AdminService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private HttpSession httpSession;

    // ✅ Register a new admin
    @PostMapping("/register")
    public Admin registerAdmin(@RequestBody Admin admin) {
        return adminService.registerAdmin(admin);
    }

    // ✅ Delete admin by ID
    @DeleteMapping("/delete/{adminId}")
    public String deleteAdmin(@PathVariable int adminId) {
        return adminService.deleteAdmin(adminId);
    }

    // ✅ Login and create session
    @PostMapping("/login")
    public ResponseStructure<Admin> loginAdmin(@RequestBody Admin admin) {
        ResponseStructure<Admin> response = adminService.loginWithAdmin(admin.getAdminName(), admin.getAdminPassword());
        
        if (response.getStatusCode() == 200) {
            httpSession.setAttribute("adminSession", admin.getAdminName());
            System.out.println("✅ Session started for admin: " + admin.getAdminName());
        }
        return response;
    }

    // ✅ Logout and invalidate session
    @PostMapping("/logout")
    public String logoutAdmin() {
        if (httpSession.getAttribute("adminSession") != null) {
            httpSession.invalidate();
            return "✅ Admin logged out successfully.";
        } else {
            return "⚠️ No active admin session found.";
        }
    }

    // ✅ Check admin session
    @GetMapping("/checkSession")
    public String checkSession() {
        String loggedInAdmin = (String) httpSession.getAttribute("adminSession");
        if (loggedInAdmin != null) {
            return "✅ Admin logged in as: " + loggedInAdmin;
        } else {
            return "⚠️ No admin session found.";
        }
    }
}
