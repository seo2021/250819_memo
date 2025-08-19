package memo.model.dto;

import java.time.LocalDateTime;

public record UserDTO(
        Long userId,
        String username,
        String displayName,
        LocalDateTime createdAt
) {}
