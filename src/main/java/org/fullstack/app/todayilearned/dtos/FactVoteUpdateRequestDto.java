package org.fullstack.app.todayilearned.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.fullstack.app.todayilearned.enums.VoteType;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FactVoteUpdateRequestDto {
    private VoteType voteType;
    private Integer voteCount;
}
