package cohort_65.java.todospringsecurity.accounting.service;


import cohort_65.java.todospringsecurity.accounting.dto.PasswordUpdateDto;
import cohort_65.java.todospringsecurity.accounting.dto.UserDto;
import cohort_65.java.todospringsecurity.accounting.dto.UserRegisterDto;
import cohort_65.java.todospringsecurity.accounting.dto.UserUpdateDto;

public interface UserAccountService {
    UserDto register(UserRegisterDto userRegisterDto);

    UserDto getUserByLogin(String login);

    UserDto removeUserByLogin(String login);

    UserDto updateUserByLogin(String login, UserUpdateDto userUpdateDto);

    UserDto changeRoleForUser(String login, String role, boolean isAddRole);

    UserDto updatePassword(String login, PasswordUpdateDto passwordUpdateDto);

}
