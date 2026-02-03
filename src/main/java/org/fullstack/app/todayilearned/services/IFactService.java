package org.fullstack.app.todayilearned.services;

import org.fullstack.app.todayilearned.dtos.FactDto;
import org.fullstack.app.todayilearned.entities.Fact;
import org.fullstack.app.todayilearned.enums.VoteType;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IFactService {

    public List<FactDto> getAllFacts();
    public FactDto addFact(FactDto factDto);
    public FactDto updateFact(Integer factId, VoteType voteType, Integer voteCount);
    public FactDto incrementFactVoteCount(Integer factId, VoteType voteType);
    public List<FactDto> addFacts(List<FactDto> facts);

}
