package com.hobartgram.service;

import com.hobartgram.dto.PostRequest;
import com.hobartgram.entity.Post;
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
