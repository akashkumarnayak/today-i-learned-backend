package org.fullstack.app.todayilearned.utilities;

import org.fullstack.app.todayilearned.dtos.FactDto;
import org.fullstack.app.todayilearned.entities.Fact;

public class FactMapper {

    public static FactDto mapToDto(Fact fact) {
        return FactDto.builder()
                .source(fact.getSource())
                .text(fact.getText())
                .category(fact.getCategory())
                .id(fact.getId())
                .votesInteresting(fact.getVotesInteresting())
                .votesFalse(fact.getVotesFalse())
                .votesMindblowing(fact.getVotesMindblowing())
                .createdAt(fact.getCreatedAt())
                .build();
    }

    public static Fact mapToEntity(FactDto factDto) {
        return Fact.builder()
                .source(factDto.getSource())
                .text(factDto.getText())
                .category(factDto.getCategory())
                .votesInteresting(factDto.getVotesInteresting())
                .votesFalse(factDto.getVotesFalse())
                .votesMindblowing(factDto.getVotesMindblowing())
                .createdAt(factDto.getCreatedAt())
                .id(factDto.getId())
                .build();
    }
}
