package dev.is_a.tevarindol.bookstore.book;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {
  @Query(
      "SELECT b FROM Book b "
          + "WHERE b.active = true "
          + "AND (:query IS NULL OR TRIM(:query) = '' "
          + "OR LOWER(b.title) LIKE LOWER(CONCAT('%', TRIM(:query), '%')) "
          + "OR LOWER(b.author) LIKE LOWER(CONCAT('%', TRIM(:query), '%'))) "
          + "ORDER BY b.title ASC, b.id ASC")
  Page<Book> searchActive(@Param("query") String query, Pageable pageable);

  Page<Book> findAllByOrderByTitleAscIdAsc(Pageable pageable);

  Optional<Book> findByIdAndActiveTrue(Long id);

  Optional<Book> findByIsbnIgnoreCase(String isbn);

  boolean existsByIsbnIgnoreCase(String isbn);

  boolean existsByIsbnIgnoreCaseAndIdNot(String isbn, Long id);
}
