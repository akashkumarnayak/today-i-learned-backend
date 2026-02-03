package org.fullstack.app.todayilearned.controllers;

import lombok.AllArgsConstructor;
import org.fullstack.app.todayilearned.dtos.FactDto;
import org.fullstack.app.todayilearned.dtos.FactVoteIncrementRequestDto;
import org.fullstack.app.todayilearned.dtos.FactVoteUpdateRequestDto;
import org.fullstack.app.todayilearned.enums.VoteType;
import org.fullstack.app.todayilearned.services.IFactService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/facts")
@AllArgsConstructor
public class FactController {


    IFactService factService;

    @GetMapping
    public List<FactDto> getAllFacts(@RequestParam(required = false, defaultValue = "ascending") String sortBy,
                                     @RequestParam(required = false,defaultValue = "100") Integer limit)
    {
        return factService.getAllFacts();
    }

    @PostMapping
    public FactDto addFact(@RequestBody FactDto factDto) {
        return factService.addFact(factDto);
    }


    @PatchMapping("/{factId}/votes")
    public FactDto updateFactVoteCount(@RequestBody FactVoteUpdateRequestDto factVoteUpdateRequestDto,
                                    @PathVariable Integer factId) {

        return factService.updateFact(factId, factVoteUpdateRequestDto.getVoteType(), factVoteUpdateRequestDto.getVoteCount());
    }

    @PatchMapping("/{factId}/votes/increment")
    public FactDto incrementFactVoteCount(@RequestBody FactVoteIncrementRequestDto factVoteIncrementRequestDto,
                                          @PathVariable Integer factId) {
        return factService.incrementFactVoteCount(factId, factVoteIncrementRequestDto.getVoteType());
    }
}
