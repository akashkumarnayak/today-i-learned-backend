package org.fullstack.app.todayilearned.repositories;

import org.fullstack.app.todayilearned.entities.Fact;
import org.fullstack.app.todayilearned.enums.VoteType;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FactRepo extends JpaRepository<Fact, Integer> {

    @Override
    public List<Fact> findAll();

    @Override
    public Fact save(Fact fact);

    @Query(value = "UPDATE Fact SET votes_interesting=:voteCount WHERE id=:factId RETURNING *;",nativeQuery = true)
    public Fact updateFactVotesInteresting(Integer factId, Integer voteCount);

    @Query(value = "UPDATE Fact SET votes_mindblowing=:voteCount WHERE id=:factId RETURNING *;",nativeQuery = true)
    public Fact updateFactVotesMindBlowing(Integer factId, Integer voteCount);

    @Query(value = "UPDATE Fact SET votes_false=:voteCount WHERE id=:factId RETURNING *;",nativeQuery = true)
    public Fact updateFactVotesFalse(Integer factId, Integer voteCount);

    @Query(value = "UPDATE Fact SET votes_interesting = votes_interesting + 1 WHERE id =:factId RETURNING *;", nativeQuery = true)
    public Fact incrementFactVoteInteresting(Integer factId);

    @Query(value = "UPDATE Fact SET votes_mindblowing = votes_mindblowing + 1 WHERE id =:factId RETURNING *;", nativeQuery = true)
    public Fact incrementFactVotesMindBlowing(Integer factId);

    @Query(value = "UPDATE fact SET votes_false = votes_false + 1 WHERE id =:factId RETURNING *;", nativeQuery = true)
    public Fact incrementFactVotesFalse(Integer factId);
}
