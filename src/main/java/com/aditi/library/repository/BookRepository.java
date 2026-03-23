package com.aditi.library.repository;
import com.aditi.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
@Repository

public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByGenreIgnoreCase(String genre);
    List<Book> findByAgeRatingLessThanEqual(Integer ageRating);
    List<Book> findByAgeRatingGreaterThanEqual(Integer ageRating);
    List<Book> findByAvailable(Boolean available);

    @Query("SELECT b FROM Book b JOIN Author a ON b.authorId = a.authorId WHERE " +
            "(:title IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', CAST(:title AS string), '%'))) AND " +
            "(:genre IS NULL OR LOWER(b.genre) = LOWER(CAST(:genre AS string))) AND " +
            "(:maxAge IS NULL OR b.ageRating <= :maxAge) AND " +
            "(:author IS NULL OR LOWER(a.name) LIKE LOWER(CONCAT('%', CAST(:author AS string), '%')))")
    List<Book> searchBooks(@Param("title") String title, @Param("genre") String genre,@Param("maxAge") Integer maxAge,@Param("author") String author);
}
