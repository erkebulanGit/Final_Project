package kz.narxoz.Final_Project.service.impl;

import kz.narxoz.Final_Project.dto.GenreDto;
import kz.narxoz.Final_Project.mapper.GenreMapper;
import kz.narxoz.Final_Project.model.Genre;
import kz.narxoz.Final_Project.repository.GenreRepository;
import kz.narxoz.Final_Project.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;


    @Override
    public List<GenreDto> getAll() {
        return genreMapper.toDtoList(genreRepository.findAll());
    }

    @Override
    public GenreDto getById(Long id) {
        return genreMapper.toDto(genreRepository.findById(id).orElseThrow());
    }

    @Override
    public GenreDto addGenre(GenreDto genreDto) {
        Genre entity = genreMapper.toEntity(genreDto);
        return genreMapper.toDto(genreRepository.save(entity));

    }

    @Override
    public GenreDto updateGenre(Long id, GenreDto genreDto) {
        Genre genre = genreRepository.findById(id).orElseThrow();

        genre.setName(genreDto.getName());

        return genreMapper.toDto(genreRepository.save(genre));
    }

    @Override
    public boolean deleteGenre(Long id) {
        if (!genreRepository.existsById(id)) {
            return false;
        }
        genreRepository.deleteById(id);
        return true;
    }
}
