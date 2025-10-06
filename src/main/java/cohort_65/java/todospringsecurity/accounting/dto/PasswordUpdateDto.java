package cohort_65.java.todospringsecurity.accounting.dto;

import lombok.Getter;

@Getter
public class PasswordUpdateDto {
    String   currentPassword;
    String  newPassword;
}
