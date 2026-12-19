package com.app.service;

import com.app.dto.response.OwnerDashboardResponse;

public interface OwnerDashboardService {

    OwnerDashboardResponse getDashboard(Long ownerId);

}