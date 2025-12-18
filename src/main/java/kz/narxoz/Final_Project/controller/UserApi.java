package kz.narxoz.Final_Project.controller;

import kz.narxoz.Final_Project.model.User;
import kz.narxoz.Final_Project.service.MovieService;
import kz.narxoz.Final_Project.service.impl.MyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserApi {

    private final MyService myService;
    private final MovieService movieService;

    @GetMapping
    public String getAuth() {
        return "successful";
    }

    @PostMapping("/registr")
    public String getRegistr(@RequestBody User user) {
        myService.registr(user);
        return "done";

    }

    @GetMapping("/movie_role")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(movieService.getAll(), HttpStatus.OK);
    }

}
