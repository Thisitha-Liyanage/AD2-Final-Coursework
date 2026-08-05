package lk.ijse.ad2.user_service.Service;

import lk.ijse.ad2.user_service.Dto.UserDto;
import lk.ijse.ad2.user_service.Dto.authRequestDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {
    UserDto registerUser(UserDto userDto);
    String loginUser(authRequestDto authRequest);
    UserDto getUserProfile(Long id);
    UserDto updateUserProfile(Long id, UserDto userDto);
    List<Object> getUserBookingHistory(Long id);
    List<String> getUserLogs(Long id);
}
