package com.example.library;

import com.example.library.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final LibraryService libraryService;

    public DatabaseSeeder(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @Override
    public void run(String... args) throws Exception {
        libraryService.populateDatabase();
    }
}
