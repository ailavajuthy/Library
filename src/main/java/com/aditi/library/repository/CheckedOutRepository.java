package com.aditi.library.repository;
import com.aditi.library.model.CheckedOut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CheckedOutRepository extends JpaRepository<CheckedOut, Integer>{
    List<CheckedOut> findByUserId(Integer userId);
    List<CheckedOut> findByUserIdAndReturned(Integer userId, Boolean returned);
    CheckedOut findByBookIdAndReturned(Integer bookId, Boolean returned);
}
