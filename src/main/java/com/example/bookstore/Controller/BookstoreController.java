package com.example.bookstore.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.bookstore.Repository.BookstoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.bookstore.Models.BookstoreModels;

@Controller
public class BookstoreController {

    @Autowired
    private BookstoreRepository repo;

    @GetMapping("/")
    public String showForm() {
        return "add_book";
    }

    @PostMapping("/save")

    public String saveBook(BookstoreModels book) 
    {
        repo.save(book);
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("bookList", repo.findAll());
        return "book_list";
    }
}
