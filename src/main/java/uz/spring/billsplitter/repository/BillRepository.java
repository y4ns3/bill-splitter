package uz.spring.billsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.spring.billsplitter.entity.Bill;

public interface BillRepository extends JpaRepository<Bill,Long> {
}
