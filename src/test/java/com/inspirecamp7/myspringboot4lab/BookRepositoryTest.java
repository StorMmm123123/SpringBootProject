package com.inspirecamp7.myspringboot4lab;

import com.inspirecamp7.myspringboot4lab.Entity.Book;
import com.inspirecamp7.myspringboot4lab.Repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    private Book createBook() {
        return Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();
    }

    @Test
    void testCreateBook() {

        // Given
        Book book = createBook();

        // When
        Book savedBook = bookRepository.save(book);

        // Then
        assertNotNull(savedBook.getId());
        assertEquals("스프링 부트 입문",
                savedBook.getTitle());
        assertEquals("홍길동",
                savedBook.getAuthor());
    }

    @Test
    void testFindByIsbn() {

        // Given
        bookRepository.save(createBook());

        // When
        Optional<Book> result =
                bookRepository.findByIsbn("9788956746425");

        // Then
        assertTrue(result.isPresent());
        assertEquals("스프링 부트 입문",
                result.get().getTitle());
    }

    // 3. 저자명으로 도서 목록 조회 테스트
    @Test
    void testFindByAuthor() {

        // Given
        bookRepository.save(createBook());

        Book book2 = Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build();

        bookRepository.save(book2);

        List<Book> books =
                bookRepository.findByAuthor("홍길동");

        assertEquals(1, books.size());
        assertEquals("홍길동",
                books.get(0).getAuthor());
        assertEquals("스프링 부트 입문",
                books.get(0).getTitle());
    }

    @Test
    void testUpdateBook() {

        Book savedBook =
                bookRepository.save(createBook());

        Long id = savedBook.getId();

        Book book = bookRepository.findById(id)
                .orElseThrow();

        book.setTitle("스프링 부트 심화");
        book.setPrice(40000);

        bookRepository.flush();

        Book updatedBook =
                bookRepository.findById(id)
                        .orElseThrow();

        assertEquals("스프링 부트 심화",
                updatedBook.getTitle());
        assertEquals(40000,
                updatedBook.getPrice());
    }

    @Test
    void testDeleteBook() {

        // G - W - T 방식
        Book savedBook =
                bookRepository.save(createBook());

        Long id = savedBook.getId();

        bookRepository.deleteById(id);
        bookRepository.flush();

        Optional<Book> result =
                bookRepository.findById(id);

        assertTrue(result.isEmpty());
    }
}