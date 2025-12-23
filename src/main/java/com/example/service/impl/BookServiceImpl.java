package com.example.service.impl;

import com.example.dto.BookRequestDto;
import com.example.dto.BookResponseDto;
import com.example.entity.Book;
import com.example.exception.BookNotFoundException;
import com.example.exception.DuplicateIsbnException;
import com.example.mapper.BookMapper;
import com.example.repository.BookRepository;
import com.example.service.BookService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    @Override
    public BookResponseDto createBook(BookRequestDto requestDto) {
        if(bookRepository.existsByIsbn(requestDto.isbn())){
            throw new DuplicateIsbnException("Book with ISBN already exists ");
        }
        Book book = bookMapper.mapDTOToEntity(requestDto);
        Book savedBook = bookRepository.save(book);
        return bookMapper.mapEntityToDTO(savedBook);
    }

    @Override
    public BookResponseDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book is not found "));
        return bookMapper.mapEntityToDTO(book);
    }

    @Override
    public List<BookResponseDto> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(bookMapper::mapEntityToDTO)
                .toList();
    }

    @Override
    public BookResponseDto updateBook(Long id, BookRequestDto requestDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found "));

        book.setTitle(requestDto.title());
        book.setAuthor(requestDto.author());
        book.setIsbn(requestDto.isbn());

        Book updatedBook = bookRepository.save(book);
        return bookMapper.mapEntityToDTO(updatedBook);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found "));
        bookRepository.delete(book);


    }
}
