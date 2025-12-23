package com.example.controller;

import com.example.dto.BookRequestDto;
import com.example.dto.BookResponseDto;
import com.example.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @Operation(summary = "Create a new book")
    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@RequestBody @Valid BookRequestDto requestDto){
        BookResponseDto responseDto = bookService.createBook(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @Operation(summary = "Get book By ID")
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id){
        BookResponseDto bookById = bookService.getBookById(id);
        return ResponseEntity.ok(bookById);
    }

    @Operation(summary = "Get all books ")
    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAllBook(){
        List<BookResponseDto> allBooks = bookService.getAllBooks();
        return ResponseEntity.ok(allBooks);
    }

    @Operation(summary = "Update book by ID ")
    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequestDto requestDto){
        BookResponseDto responseDto = bookService.updateBook(id, requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Delete book by ID ")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }



}
