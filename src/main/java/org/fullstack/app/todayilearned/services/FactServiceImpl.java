package org.fullstack.app.todayilearned.services;

import lombok.AllArgsConstructor;
import org.fullstack.app.todayilearned.dtos.FactDto;
import org.fullstack.app.todayilearned.entities.Fact;
import org.fullstack.app.todayilearned.enums.VoteType;
import org.fullstack.app.todayilearned.repositories.FactRepo;
import org.fullstack.app.todayilearned.utilities.FactMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
@AllArgsConstructor
public class FactServiceImpl implements IFactService{


    private FactRepo factRepo;

    @Override
    public List<FactDto> getAllFacts() {
        List<Fact> fetchedFacts =  factRepo.findAll();
        return fetchedFacts.stream().map(FactMapper::mapToDto).toList();
    }

    @Override
    public FactDto addFact(FactDto factDto) {
        Fact newCreatedFact = factRepo.save(FactMapper.mapToEntity(factDto));
        return FactMapper.mapToDto(newCreatedFact);
    }

    @Override
    public FactDto updateFact(Integer factId, VoteType voteType, Integer voteCount) {

        if(VoteType.VOTES_INTERESTING.equals(voteType))
        {
            Fact updatedFact = factRepo.updateFactVotesInteresting(factId, voteCount);
            return FactMapper.mapToDto(updatedFact);
        }

        if(VoteType.VOTES_MINDBLOWING.equals(voteType))
        {
            Fact updatedFact = factRepo.updateFactVotesMindBlowing(factId, voteCount);
            return FactMapper.mapToDto(updatedFact);
        }
        if(VoteType.VOTES_FALSE.equals(voteType))
        {
            Fact updatedFact = factRepo.updateFactVotesFalse(factId, voteCount);
            return FactMapper.mapToDto(updatedFact);
        }

        return null;
    }

    @Override
    public FactDto incrementFactVoteCount(Integer factId, VoteType voteType) {

        if(VoteType.VOTES_INTERESTING.equals(voteType))
        {
            Fact updatedFact = factRepo.incrementFactVoteInteresting(factId);
            return FactMapper.mapToDto(updatedFact);
        }

        if(VoteType.VOTES_MINDBLOWING.equals(voteType))
        {
            Fact updatedFact = factRepo.incrementFactVotesMindBlowing(factId);
            return FactMapper.mapToDto(updatedFact);
        }

        if(VoteType.VOTES_FALSE.equals(voteType))
        {
            Fact updatedFact = factRepo.incrementFactVotesFalse(factId);
            return FactMapper.mapToDto(updatedFact);
        }

        return null;
    }

    @Override
    public List<FactDto> addFacts(List<FactDto> facts) {
        return List.of();
    }
}
