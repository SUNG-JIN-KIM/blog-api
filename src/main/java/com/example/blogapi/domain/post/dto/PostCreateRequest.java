package com.example.blogapi.domain.post.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
@Schema(description = "게시글 생성 요청")
public class PostCreateRequest {

    @NotBlank(message = "제목은 필수입니다.")
    @Schema(description = "게시글 제목", example = "첫 번째 게시글")
    private String title;

    @NotBlank(message = "내용은 필수입니다.")
    @Schema(description = "게시글 내용", example = "내용입니다.")
    private String content;

    @NotBlank(message = "작성자는 필수입니다.")
    @Schema(description = "작성자", example = "홍길동")
    private String author;
}