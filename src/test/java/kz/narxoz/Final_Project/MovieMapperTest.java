package kz.narxoz.Final_Project;

import kz.narxoz.Final_Project.dto.GenreDto;
import kz.narxoz.Final_Project.dto.MovieDto;
import kz.narxoz.Final_Project.mapper.MovieMapper;
import kz.narxoz.Final_Project.model.Genre;
import kz.narxoz.Final_Project.model.Movie;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class MovieMapperTest {

    @Autowired
    private MovieMapper movieMapper;


    @Test
    void convertEntityToDtoTest() {
        Genre genre = new Genre(1L, "Comedy");

        Movie movieEntity = new Movie(1L, "Home Alone", "1990", 9, genre);

        MovieDto movieDto = movieMapper.toDto(movieEntity);

        Assertions.assertNotNull(movieDto);

        Assertions.assertNotNull(movieDto.getId());
        Assertions.assertNotNull(movieDto.getTitle());
        Assertions.assertNotNull(movieDto.getReleaseYear());
        Assertions.assertNotNull(movieDto.getRating());
        Assertions.assertNotNull(movieDto.getGenre());


        Assertions.assertEquals(movieEntity.getId(), movieDto.getId());
        Assertions.assertEquals(movieEntity.getTitle(), movieDto.getTitle());
        Assertions.assertEquals(movieEntity.getReleaseYear(), movieDto.getReleaseYear());
        Assertions.assertEquals(movieEntity.getRating(), movieDto.getRating());
        Assertions.assertEquals(movieEntity.getGenre().getName(), movieDto.getGenre().getName());


    }

    @Test
    void convertDtoToEntityTest() {
        GenreDto genreDto = new GenreDto(1L, "Comedy");

        MovieDto movieDto = new MovieDto(1L, "Home Alone", "1990", 9, genreDto);

        Movie movieEntity = movieMapper.toEntity(movieDto);

        Assertions.assertNotNull(movieEntity);
        Assertions.assertNotNull(movieEntity.getId());
        Assertions.assertNotNull(movieEntity.getTitle());
        Assertions.assertNotNull(movieEntity.getReleaseYear());
        Assertions.assertNotNull(movieEntity.getRating());
        Assertions.assertNotNull(movieEntity.getGenre());


        Assertions.assertEquals(movieDto.getId(), movieEntity.getId());
        Assertions.assertEquals(movieDto.getTitle(), movieEntity.getTitle());
        Assertions.assertEquals(movieDto.getReleaseYear(), movieEntity.getReleaseYear());
        Assertions.assertEquals(movieDto.getRating(), movieEntity.getRating());
        Assertions.assertEquals(movieDto.getGenre().getName(), movieEntity.getGenre().getName());


    }

    @Test
    void convertListEntityToDto(){
        Genre genre = new Genre(1L, "Comedy");

        List<Movie> entityList = new ArrayList<>();
        entityList.add(new Movie(1L, "Home Alone", "1990", 9, genre));
        entityList.add(new Movie(2L, "Home Alone 2", "1992", 8, genre));
        entityList.add(new Movie(3L, "Home Alone 3", "1997", 6, genre));

        List<MovieDto> dtoList = movieMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {

            Movie movieEntity = entityList.get(i);
            MovieDto movieDto = movieMapper.toDto(movieEntity);

            Assertions.assertNotNull(movieDto);

            Assertions.assertNotNull(movieDto.getId());
            Assertions.assertNotNull(movieDto.getTitle());
            Assertions.assertNotNull(movieDto.getReleaseYear());
            Assertions.assertNotNull(movieDto.getRating());
            Assertions.assertNotNull(movieDto.getGenre());


            Assertions.assertEquals(movieEntity.getId(), movieDto.getId());
            Assertions.assertEquals(movieEntity.getTitle(), movieDto.getTitle());
            Assertions.assertEquals(movieEntity.getReleaseYear(), movieDto.getReleaseYear());
            Assertions.assertEquals(movieEntity.getRating(), movieDto.getRating());
            Assertions.assertEquals(movieEntity.getGenre().getName(), movieDto.getGenre().getName());
        }
    }
}
