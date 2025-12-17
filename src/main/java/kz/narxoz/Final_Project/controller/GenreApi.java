package kz.narxoz.Final_Project.controller;

import kz.narxoz.Final_Project.dto.GenreDto;
import kz.narxoz.Final_Project.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/genre")
public class GenreApi {

    @Autowired
    private GenreService genreService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(genreService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id) {
        return new ResponseEntity<>(genreService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addGenre(@RequestBody GenreDto genreDto) {
        genreService.addGenre(genreDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGenre(@PathVariable(name = "id") Long id,
                                         @RequestBody GenreDto genreDto) {
        genreService.updateGenre(id, genreDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGenre(@PathVariable("id") Long id) {
        if (genreService.deleteGenre(id)) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
