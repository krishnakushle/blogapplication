package com.boot1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.boot1.entities.Post;

@Repository
public interface PostRepository extends JpaRepository <Post ,Long>{
	

}
