package web.artdivision.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import web.artdivision.model.Post;
import web.artdivision.repository.PostsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostsService {

    private final PostsRepository postsRepository;

    public Post createPost(Post post) {
        return postsRepository.save(post);
    }

    public Post getPost(String id) {
        return postsRepository.findById(id).orElseThrow();
    }

    public Post getPostByTitle(String title) {
        return postsRepository.findByTitle(title).orElseThrow();
    }

    public Post getPostByAuthor(String author) {
        return postsRepository.findByAuthor(author).orElseThrow();
    }

    public Post getPostByTitleAndAuthor(String title, String author) {
        return postsRepository.findByTitleAndAuthor(title, author).orElseThrow();
    }

    public List<Post> getAllPosts() {
        return postsRepository.findAll();
    }

}
