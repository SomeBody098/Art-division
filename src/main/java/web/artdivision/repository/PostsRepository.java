package web.artdivision.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import web.artdivision.model.Post;

import java.util.Optional;

@Repository
public interface PostsRepository extends MongoRepository<Post, String> {

    Optional<Post> findByTitle(String title);

    Optional<Post> findByAuthor(String author);

    Optional<Post> findByTitleAndAuthor(String title, String author);
}
