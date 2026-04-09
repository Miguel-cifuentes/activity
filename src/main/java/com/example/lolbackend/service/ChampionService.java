package com.example.lolbackend.service;

import com.example.lolbackend.dto.ChampionDto;
import com.example.lolbackend.entity.Champion;
import com.example.lolbackend.repository.ChampionRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    @RequiredArgsConstructor
    public class ChampionService {
        private final ChampionRepository championRepository;

    public ChampionDto save(ChampionDto request){
        Champion championToSave = Champion.builder()
                .name(request.getName())
                .heroType(request.getHeroType())
                .damageType(request.getDamageType())
                .attackType(request.getAttackType())
                .health(request.getHealth())
                .mana(request.getMana())
                .gender(request.getGender())
                .build();
        Champion champion = championRepository.save(championToSave);
        ChampionDto response = championToDto(champion);
        return response;
    }

    public void deleteChampion(@NonNull Long id){
        championRepository.deleteById(id);
    }

    public List<ChampionDto> getAll(){
        List<Champion> champions = championRepository.findAll();
        List<ChampionDto> response = champions.stream()
                .map(this::championToDto)
                .toList();
        return response;
    }
    public ChampionDto getChampionById(@NonNull Long id){
        Champion champion = championRepository.getById(id);
        ChampionDto response = championToDto(champion);
        return response;
    }

    private ChampionDto championToDto(Champion champion){
    return ChampionDto.builder()

            .id(champion.getId())
            .name(champion.getName())
            .heroType(champion.getHeroType())
            .damageType(champion.getDamageType())
            .attackType(champion.getAttackType())
            .health(champion.getHealth())
            .mana(champion.getMana())
            .gender(champion.getGender())
            .build();
    }
    }
