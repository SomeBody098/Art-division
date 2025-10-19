package web.artdivision.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.Value;

import java.io.Serializable;
import java.util.UUID;

/**
 * DTO for {@link web.artdivision.model.Account}
 */
@Value
@Data
@RequiredArgsConstructor
public class AccountDto implements Serializable {
    UUID id;
    String name;
    String email;
    String password;
}