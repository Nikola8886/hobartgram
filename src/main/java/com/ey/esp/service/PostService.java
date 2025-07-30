package com.ey.esp.service;

import com.ey.esp.dto.PostRequest;
import com.ey.esp.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface PostService {

	Post createPost(PostRequest postRequest);

	Page<Post> getAllPosts(Pageable pageable);

	Post getPostById(Integer id);

	Post updatePost(Integer id, PostRequest postRequest);

	String deletePost(Integer id);

	List<Post> getAllPostsUnpaged();

}
