package com.example.bookstore.Repository;

import org.springframework.data.repository.CrudRepository;

import com.example.bookstore.Models.BookstoreModels;

public interface BookstoreRepository extends CrudRepository<BookstoreModels,Integer> {

}