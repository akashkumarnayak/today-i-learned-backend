package org.fullstack.app.todayilearned.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FactDto {

    private Integer id;
    private LocalDateTime createdAt;
    private String text;
    private String source;
    private String category;
    private Integer votesInteresting;
    private Integer votesMindblowing;
    private Integer votesFalse;
}
