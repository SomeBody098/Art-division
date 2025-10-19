package web.artdivision.mapper;

import org.mapstruct.Mapper;
import web.artdivision.dto.AccountDto;
import web.artdivision.model.Account;

@Mapper(componentModel = "spring")
public interface AccountMapper extends Mappable<Account, AccountDto> {
}
