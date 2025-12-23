package com.example.service;

import com.example.dto.BookRequestDto;
import com.example.dto.BookResponseDto;

import java.util.List;

public interface BookService {

    BookResponseDto createBook(BookRequestDto requestDto);
    BookResponseDto getBookById(Long id);
    List<BookResponseDto> getAllBooks();
    BookResponseDto updateBook(Long id, BookRequestDto requestDto);
    void deleteBook(Long id);
}
