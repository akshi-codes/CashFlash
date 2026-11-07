package com.cashflash.service;

import com.cashflash.dto.request.ActivateUserRequest;
import com.cashflash.dto.request.DeactivateUserRequest;
import com.cashflash.dto.response.ActivateUserResponse;
import com.cashflash.dto.response.AdminOverviewResponse;
import com.cashflash.dto.response.AdminUserResponse;
import com.cashflash.dto.response.DeactivateUserResponse;

import java.util.List;

// Defines admin dashboard and account-control operations.
public interface AdminService {
    AdminOverviewResponse getOverview();
    List<AdminUserResponse> getAllUsers();
    ActivateUserResponse activateUser(Long userId, ActivateUserRequest request);
    DeactivateUserResponse deactivateUser(Long userId, DeactivateUserRequest request);

}
