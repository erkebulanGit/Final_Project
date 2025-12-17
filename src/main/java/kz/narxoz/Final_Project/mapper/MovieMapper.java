package kz.narxoz.Final_Project.mapper;

import kz.narxoz.Final_Project.dto.MovieDto;
import kz.narxoz.Final_Project.model.Movie;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GenreMapper.class})
public interface MovieMapper {

    MovieDto toDto(Movie movie);

    Movie toEntity(MovieDto movieDto);

    List<MovieDto> toDtoList(List<Movie> entities);
}
