package lk.ijse.driving_school_orm.dto.tm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class UserTM {
    private String userName;
    private String password;
    private String email;
    private String role;
}
