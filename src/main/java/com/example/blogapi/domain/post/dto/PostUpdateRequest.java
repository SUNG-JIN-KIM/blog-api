package com.example.blogapi.domain.post.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
@Schema(description = "게시글 수정 요청")
public class PostUpdateRequest {

    @NotBlank(message = "제목은 필수입니다.")
    @Schema(description = "수정할 제목", example = "수정된 제목")
    private String title;

    @NotBlank(message = "내용은 필수입니다.")
    @Schema(description = "수정할 내용", example = "수정된 내용입니다.")
    private String content;
}