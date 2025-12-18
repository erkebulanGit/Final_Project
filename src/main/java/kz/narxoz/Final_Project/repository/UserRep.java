package kz.narxoz.Final_Project.repository;

import kz.narxoz.Final_Project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRep extends JpaRepository<User, Long> {

    User findByLogin(String login);

}
