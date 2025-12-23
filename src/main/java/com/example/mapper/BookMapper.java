package com.example.mapper;

import com.example.dto.BookRequestDto;
import com.example.dto.BookResponseDto;
import com.example.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book mapDTOToEntity(BookRequestDto dto){
        if(dto == null) return null;
        Book book = new Book();
        book.setTitle(dto.title());
        book.setAuthor(dto.author());
        book.setIsbn(dto.isbn());

        return book;

    }

    public BookResponseDto mapEntityToDTO(Book book){
        if(book == null ) return null;

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublishedDate()
        );
    }
}

