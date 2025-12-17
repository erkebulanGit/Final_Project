package kz.narxoz.Final_Project;

import jakarta.transaction.Transactional;
import kz.narxoz.Final_Project.dto.MovieDto;
import kz.narxoz.Final_Project.service.MovieService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@SpringBootTest
@Transactional
public class MovieServiceTest {

    @Autowired
    private MovieService movieService;

    @Test
    void getAllTest(){

        List<MovieDto> list = movieService.getAll();

        Assertions.assertNotNull(list);

        Assertions.assertNotEquals(0, list.size());

        for (int i = 0; i < list.size(); i++) {
            MovieDto movieDto = list.get(i);

            Assertions.assertNotNull(movieDto);
            Assertions.assertNotNull(movieDto.getId());
            Assertions.assertNotNull(movieDto.getTitle());
            Assertions.assertNotNull(movieDto.getReleaseYear());
            Assertions.assertNotNull(movieDto.getRating());

            if (movieDto.getGenre() != null) {
                Assertions.assertNotNull(movieDto.getGenre().getId());
                Assertions.assertNotNull(movieDto.getGenre().getName());
            }

        }

    }

    @Test
    void getByIdTest(){

        List<MovieDto> all = movieService.getAll();
        Assertions.assertNotNull(all);
        Assertions.assertNotEquals(0, all.size());

        Random random = new Random();

        int randomIndex = random.nextInt(movieService.getAll().size());

        Long someIndex = movieService.getAll().get(randomIndex).getId();

        MovieDto movieDto = movieService.getById(someIndex);

        Assertions.assertNotNull(movieDto);

        Assertions.assertNotNull(movieDto.getId());
        Assertions.assertNotNull(movieDto.getTitle());
        Assertions.assertNotNull(movieDto.getReleaseYear());
        Assertions.assertNotNull(movieDto.getRating());

        if (movieDto.getGenre() != null) {
            Assertions.assertNotNull(movieDto.getGenre().getId());
            Assertions.assertNotNull(movieDto.getGenre().getName());
        }

        MovieDto checkMovie = movieService.getById(-1L);
        Assertions.assertNull(checkMovie);

    }

    @Test
    void addPcTest(){

        MovieDto movieDto = new MovieDto();
        movieDto.setTitle("test");
        movieDto.setReleaseYear("testYear");
        movieDto.setRating(9);

        MovieDto createdMovie = movieService.addMovie(movieDto);
        Assertions.assertNotNull(createdMovie);

        Assertions.assertNotNull(createdMovie.getId());
        Assertions.assertNotNull(createdMovie.getTitle());
        Assertions.assertNotNull(createdMovie.getReleaseYear());
        Assertions.assertNotNull(createdMovie.getRating());

        Assertions.assertEquals(movieDto.getTitle(), createdMovie.getTitle());
        Assertions.assertEquals(movieDto.getReleaseYear(), createdMovie.getReleaseYear());
        Assertions.assertEquals(movieDto.getRating(), createdMovie.getRating());

        MovieDto getMovie = movieService.getById(createdMovie.getId());

        Assertions.assertNotNull(getMovie);

        Assertions.assertNotNull(getMovie.getId());
        Assertions.assertNotNull(getMovie.getTitle());
        Assertions.assertNotNull(getMovie.getReleaseYear());
        Assertions.assertNotNull(getMovie.getRating());


        Assertions.assertEquals(createdMovie.getId(), getMovie.getId());
        Assertions.assertEquals(createdMovie.getTitle(), getMovie.getTitle());
        Assertions.assertEquals(createdMovie.getReleaseYear(), getMovie.getReleaseYear());
        Assertions.assertEquals(createdMovie.getRating(), getMovie.getRating());

    }

    @Test
    void updatePcTest(){

        Random random = new Random();

        int randomIndex = random.nextInt(movieService.getAll().size());

        Long someIndex = movieService.getAll().get(randomIndex).getId();

        MovieDto movieDto = new MovieDto();
        movieDto.setId(someIndex);
        movieDto.setTitle("test1");
        movieDto.setReleaseYear("1234");
        movieDto.setRating(9);

        MovieDto updateDto = movieService.updateMovie(movieDto.getId(),movieDto);
        Assertions.assertNotNull(updateDto);

        Assertions.assertNotNull(updateDto.getId());
        Assertions.assertNotNull(updateDto.getTitle());
        Assertions.assertNotNull(updateDto.getReleaseYear());
        Assertions.assertNotNull(updateDto.getRating());

        Assertions.assertEquals(movieDto.getId(), updateDto.getId());
        Assertions.assertEquals(movieDto.getTitle(), updateDto.getTitle());
        Assertions.assertEquals(movieDto.getReleaseYear(), updateDto.getReleaseYear());
        Assertions.assertEquals(movieDto.getRating(), updateDto.getRating());


        MovieDto checkMovie = movieService.getById(someIndex);
        Assertions.assertNotNull(checkMovie);

        Assertions.assertNotNull(checkMovie.getId());
        Assertions.assertNotNull(checkMovie.getTitle());
        Assertions.assertNotNull(checkMovie.getReleaseYear());
        Assertions.assertNotNull(checkMovie.getRating());

        Assertions.assertEquals(checkMovie.getId(), updateDto.getId());
        Assertions.assertEquals(checkMovie.getTitle(), updateDto.getTitle());
        Assertions.assertEquals(checkMovie.getReleaseYear(), updateDto.getReleaseYear());
        Assertions.assertEquals(checkMovie.getRating(), updateDto.getRating());


    }

    @Test
    void deletePcTest(){
        Random random = new Random();

        int randomIndex = random.nextInt(movieService.getAll().size());

        Long someIndex = movieService.getAll().get(randomIndex).getId();

        Assertions.assertTrue(movieService.deleteMovie(someIndex));

        MovieDto checkMovie = movieService.getById(someIndex);
        Assertions.assertNull(checkMovie);

    }
}
