package kz.narxoz.Final_Project.mapper;

import kz.narxoz.Final_Project.dto.GenreDto;
import kz.narxoz.Final_Project.model.Genre;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    GenreDto toDto(Genre genre);

    Genre toEntity(GenreDto genreDto);

    List<GenreDto> toDtoList(List<Genre> entities);
}
