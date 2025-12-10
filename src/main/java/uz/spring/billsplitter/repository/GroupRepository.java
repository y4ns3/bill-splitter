package uz.spring.billsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.spring.billsplitter.entity.Group;

public interface GroupRepository extends JpaRepository<Group,Long> {

}
