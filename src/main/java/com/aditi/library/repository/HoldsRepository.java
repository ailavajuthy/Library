package com.aditi.library.repository;
import com.aditi.library.model.Holds;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HoldsRepository extends JpaRepository<Holds, Integer>{
    List<Holds> findByUserId(Integer userId);
    List<Holds> findByUserIdAndStatus(Integer userId, String status);
    List<Holds> findByBookIdAndStatus(Integer bookId, String status);
}


