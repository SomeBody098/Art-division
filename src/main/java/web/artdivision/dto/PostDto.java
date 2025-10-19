package web.artdivision.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.Value;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for {@link web.artdivision.model.Post}
 */
@Value
@Data
@RequiredArgsConstructor
public class PostDto implements Serializable {
    String id;
    String author;
    String title;
    String content;
    LocalDateTime createdAt;
}