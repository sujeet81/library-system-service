package com.example.service;

import com.example.dto.BookRequestDto;
import com.example.dto.BookResponseDto;
import com.example.entity.Book;
import com.example.exception.BookNotFoundException;
import com.example.exception.DuplicateIsbnException;
import com.example.mapper.BookMapper;
import com.example.repository.BookRepository;
import com.example.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceImpTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookServiceImpl bookService;

    private BookRequestDto bookRequestDto;
    private BookResponseDto bookResponseDto;
    private Book book;

    @BeforeEach
    void setUp() {
        bookRequestDto = new BookRequestDto(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884"
        );

        book = new Book();
        book.setId(1L);
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setIsbn("9780132350884");
        book.setPublishedDate(LocalDate.now());

        bookResponseDto = new BookResponseDto(
                1L,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                book.getPublishedDate()
        );
    }


    @Test
    void createBook_shouldCreateSuccessfully(){
        when(bookRepository.existsByIsbn(bookRequestDto.isbn()))
                .thenReturn(false);

        when(bookMapper.mapDTOToEntity(bookRequestDto))
                .thenReturn(book);

        when(bookRepository.save(book))
                .thenReturn(book);

        when(bookMapper.mapEntityToDTO(book))
                .thenReturn(bookResponseDto);

        BookResponseDto result = bookService.createBook(bookRequestDto);

        assertThat(result).isNotNull();
        assertThat(result.isbn()).isEqualTo("93738299837223");

        verify(bookRepository).save(book);
    }

    @Test
    void createBook_whenIsbnAlreadyExists() {

        when(bookRepository.existsByIsbn(bookRequestDto.isbn()))
                .thenReturn(true);

        assertThatThrownBy(() -> bookService.createBook(bookRequestDto))
                .isInstanceOf(DuplicateIsbnException.class)
                .hasMessageContaining("Book with ISBN already exists");

        verify(bookRepository, never()).save(any());
    }


    @Test
    void createBook_WhenDuplicateIsbn(){
        when(bookRepository.existsByIsbn(bookRequestDto.isbn())).thenReturn(true);

        assertThatThrownBy(() -> bookService.createBook(bookRequestDto))
                .isInstanceOf(DuplicateIsbnException.class)
                .hasMessageContaining("ISBN");

        verify(bookRepository, never()).save(any());
    }

    @Test
    void getBookById_shouldReturnBook(){
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookMapper.mapEntityToDTO(book)).thenReturn(bookResponseDto);

        BookResponseDto result = bookService.getBookById(1L);

        assertThat(result.id()).isEqualTo(1L);
    }


    @Test
    void getBookById_whenNotFound(){
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(1L))
                .isInstanceOf(BookNotFoundException.class);
    }

    @Test
    void getAllBooks_shouldReturnList() {

        when(bookRepository.findAll()).thenReturn(List.of(book));
        when(bookMapper.mapEntityToDTO(book)).thenReturn(bookResponseDto);

        List<BookResponseDto> result = bookService.getAllBooks();

        assertThat(result).hasSize(1);
    }

    @Test
    void deleteBook_shouldDeleteSuccessfully() {

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        bookService.deleteBook(1L);

        verify(bookRepository).delete(book);
    }
}
