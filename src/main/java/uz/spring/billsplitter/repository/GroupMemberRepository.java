package uz.spring.billsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uz.spring.billsplitter.entity.Group;
import uz.spring.billsplitter.entity.GroupMember;
import uz.spring.billsplitter.entity.Person;

import java.util.List;

public interface GroupMemberRepository extends JpaRepository<GroupMember,Long> {

    @Query("SELECT gm.person FROM GroupMember gm WHERE gm.group.id = :groupId")
    List<Person> findPersonsByGroupId(@Param("groupId") Long groupId);

}
