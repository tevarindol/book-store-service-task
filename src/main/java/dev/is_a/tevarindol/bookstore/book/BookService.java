package dev.is_a.tevarindol.bookstore.book;

import dev.is_a.tevarindol.bookstore.common.ConflictException;
import dev.is_a.tevarindol.bookstore.common.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class BookService {
  private final BookRepository books;

  @Transactional(readOnly = true)
  public Page<Book> availableBooks(String query, Pageable pageable) {
    return books.searchActive(query, pageable);
  }

  @Transactional(readOnly = true)
  public Page<Book> allBooks(Pageable pageable) {
    return books.findAllByOrderByTitleAscIdAsc(pageable);
  }

  @Transactional(readOnly = true)
  public Book get(long id) {
    return books
        .findByIdAndActiveTrue(id)
        .orElseThrow(() -> new NotFoundException("error.bookNotFound"));
  }

  @Transactional(readOnly = true)
  public Book getIncludingInactive(long id) {
    return books.findById(id).orElseThrow(() -> new NotFoundException("error.bookNotFound"));
  }

  public Book create(BookForm form) {
    if (books.existsByIsbnIgnoreCase(form.getIsbn()))
      throw new ConflictException("error.duplicateIsbn");
    return books.save(new Book(form));
  }

  public Book update(long id, BookForm form) {
    Book book = getIncludingInactive(id);
    if (books.existsByIsbnIgnoreCaseAndIdNot(form.getIsbn(), id))
      throw new ConflictException("error.duplicateIsbn");
    book.update(form);
    return book;
  }

  public void deactivate(long id) {
    getIncludingInactive(id).updateActive(false);
  }
}
