package com.example.blogapi.domain.post.controller;

import com.example.blogapi.common.response.ApiResponse;
import com.example.blogapi.domain.post.dto.*;
import com.example.blogapi.domain.post.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Tag(name = "Post", description = "게시글 CRUD API")
public class PostController {

    private final PostService postService;

    @GetMapping
    @Operation(summary = "게시글 목록 조회", description = "페이지네이션으로 게시글 목록을 조회합니다.")
    public ApiResponse<Page<PostResponse>> getPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ApiResponse.ok("게시글 목록 조회 성공", postService.getPosts(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "게시글 단건 조회")
    public ApiResponse<PostResponse> getPost(@PathVariable Long id) {
        return ApiResponse.ok("게시글 조회 성공", postService.getPost(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "게시글 생성")
    public ApiResponse<PostResponse> createPost(@Valid @RequestBody PostCreateRequest request) {
        return ApiResponse.ok("게시글이 생성되었습니다.", postService.createPost(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "게시글 수정")
    public ApiResponse<PostResponse> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody PostUpdateRequest request
    ) {
        return ApiResponse.ok("게시글이 수정되었습니다.", postService.updatePost(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "게시글 삭제")
    public ApiResponse<?> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ApiResponse.ok("게시글이 삭제되었습니다.");
    }
}