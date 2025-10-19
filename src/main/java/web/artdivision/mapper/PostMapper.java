package web.artdivision.mapper;

import org.mapstruct.Mapper;
import web.artdivision.dto.PostDto;
import web.artdivision.model.Post;

@Mapper(componentModel = "spring")
public interface PostMapper extends Mappable<PostDto, Post>{

}
