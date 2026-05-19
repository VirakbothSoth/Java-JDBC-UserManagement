package model;
import lombok.Data;
import lombok.AllArgsConstructor;


@Data
@AllArgsConstructor
public class User {
    private Integer id;
    private String uuid;
    private String name;
    private String email;
    private String password;
    private String profile;
}
