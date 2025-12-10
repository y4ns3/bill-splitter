package uz.spring.billsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.spring.billsplitter.entity.Group;
import uz.spring.billsplitter.entity.Person;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person,Long> {
    }
