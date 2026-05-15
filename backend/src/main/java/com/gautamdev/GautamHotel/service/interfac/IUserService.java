package com.gautamdev.GautamHotel.service.interfac;

import com.gautamdev.GautamHotel.dto.LoginRequest;
import com.gautamdev.GautamHotel.dto.Response;
import com.gautamdev.GautamHotel.entity.User;

public interface IUserService {

    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);
}
