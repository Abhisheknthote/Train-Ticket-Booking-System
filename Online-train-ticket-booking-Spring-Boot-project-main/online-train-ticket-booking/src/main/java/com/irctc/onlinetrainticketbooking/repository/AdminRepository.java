package com.irctc.onlinetrainticketbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.irctc.onlinetrainticketbooking.dto.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
    Admin getByAdminName(String adminName);
}
