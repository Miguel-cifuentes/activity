package com.example.lolbackend.controller;

import com.example.lolbackend.dto.ChampionDto;
import com.example.lolbackend.entity.Champion;
import com.example.lolbackend.service.ChampionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/champions")
@RequiredArgsConstructor
public class ChampionController {
    private final ChampionService championService;

    @PostMapping("save")
    public ChampionDto save(@RequestBody ChampionDto champion){

        return championService.save(champion);
    }

    @GetMapping("/get")
    public List<ChampionDto> getChampions(){
        return championService.getAll();
    }
    @GetMapping("/{id}")
    public ChampionDto getChampionId(@PathVariable Long id){
        return championService.getChampionById(id);

    }
    @DeleteMapping("/delete/{id}")
    public void deleteChampion(@PathVariable Long id){
        championService.deleteChampion(id);
    }
}
