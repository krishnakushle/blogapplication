package com.boot1.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.boot1.entities.Post;
import com.boot1.repository.PostRepository;

@Service
public class PostService {
	  private final PostRepository postRepository;
	    public PostService(PostRepository postRepository) {
	        this.postRepository = postRepository;
	    }
	    public List<Post> getAllPosts() {
	        return postRepository.findAll();
	    }
	    public Optional<Post> getPostById(Long id) {
	        return postRepository.findById(id);
	    }
	    public Post createPost(Post post) {
	        post.setCreatedAt(LocalDateTime.now());
	        return postRepository.save(post);
	    }
	    public Post updatePost(Long id, Post postDetails) {
	        Post post = postRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
	        post.setTitle(postDetails.getTitle());
	        post.setContent(postDetails.getContent());
	        post.setAuthor(postDetails.getAuthor());
	        return postRepository.save(post);
	    }
	    public void deletePost(Long id) {
	        postRepository.deleteById(id);
	    }

}
