package com.sena.database_connection.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sena.database_connection.entities.Post;
import com.sena.database_connection.repositories.PostRepository;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Optional<Post> findById(Long id) {
        return postRepository.findById(id);
    }

    public Post save(Post post) {
        return postRepository.save(post);
    }

    public Optional<Post> update(Long id, Post postDetails) {
        return postRepository.findById(id).map(existingPost -> {
            existingPost.setTitle(postDetails.getTitle());
            existingPost.setDescription(postDetails.getDescription());
            existingPost.setLikes(postDetails.getLikes());
            existingPost.setUser(postDetails.getUser());
            return postRepository.save(existingPost);
        });
    }

    public boolean delete(Long id) {
        return postRepository.findById(id).map(post -> {
            postRepository.delete(post);
            return true;
        }).orElse(false);
    }
}
