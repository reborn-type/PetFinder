package petproject.noticeservice.dto;

import petproject.noticeservice.enums.NoticeStatus;
import petproject.noticeservice.enums.NoticeType;

public record NoticeResponse(
        Long postId,
        Long userId,
        String title,
        String content,
        String imageKey,
        Double latitude,
        Double longitude,
        String address,
        NoticeType noticeType,
        NoticeStatus noticeStatus
) {}
