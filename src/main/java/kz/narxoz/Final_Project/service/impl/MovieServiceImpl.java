package kz.narxoz.Final_Project.service.impl;

import kz.narxoz.Final_Project.dto.MovieDto;
import kz.narxoz.Final_Project.mapper.MovieMapper;
import kz.narxoz.Final_Project.model.Movie;
import kz.narxoz.Final_Project.repository.MovieRepository;
import kz.narxoz.Final_Project.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final  MovieMapper movieMapper;

    @Override
    public List<MovieDto> getAll() {
        return movieMapper.toDtoList(movieRepository.findAll());
    }

    @Override
    public MovieDto getById(Long id) {
        return movieRepository.findById(id).map(movieMapper::toDto).orElse(null);
    }

    @Override
    public MovieDto addMovie(MovieDto movieDto) {
        Movie entity = movieMapper.toEntity(movieDto);
        return movieMapper.toDto(movieRepository.save(entity));
    }

    @Override
    public MovieDto updateMovie(Long id, MovieDto movieDto) {
        Movie entity = movieRepository.findById(id).orElseThrow();

        entity.setTitle(movieDto.getTitle());
        entity.setReleaseYear(movieDto.getReleaseYear());
        entity.setRating(movieDto.getRating());

        return movieMapper.toDto(movieRepository.save(entity));
    }

    @Override
    public boolean deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            return false;
        }
        movieRepository.deleteById(id);
        return true;
    }
}
