package com.example.mvccrudlogin.config;

import com.example.mvccrudlogin.auth.AppUser;
import com.example.mvccrudlogin.auth.AppUserRepository;
import com.example.mvccrudlogin.books.Book;
import com.example.mvccrudlogin.books.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final AppUserRepository users;
    private final BookRepository books;
    private final PasswordEncoder enc;

    public DataLoader(AppUserRepository users, BookRepository books, PasswordEncoder enc) {
        this.users = users;
        this.books = books;
        this.enc = enc;
    }

    @Override
    public void run(String... args) {
        // Crear usuario admin si no existe
        if (users.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(enc.encode("admin123"));
            admin.setRole("ROLE_USER");
            admin.setEnabled(true);
            users.save(admin);
            System.out.println("✅ Usuario admin creado con contraseña encriptada (admin123)");
        }

        // Insertar libros iniciales si no existen
        if (books.count() == 0) {
            Book b1 = new Book();
            b1.setTitle("Clean Code");
            b1.setAuthor("Robert C. Martin");
            b1.setPublishedYear(2008);
            books.save(b1);

            Book b2 = new Book();
            b2.setTitle("Effective Java");
            b2.setAuthor("Joshua Bloch");
            b2.setPublishedYear(2018);
            books.save(b2);

            System.out.println("📚 Libros de ejemplo añadidos correctamente");
        }
    }
}
