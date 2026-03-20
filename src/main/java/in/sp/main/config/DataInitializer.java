package in.sp.main.config;

import in.sp.main.entity.AdminUser;
import in.sp.main.entity.Category;
import in.sp.main.repository.AdminUserRepository;
import in.sp.main.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with initial data on startup (only if tables are empty).
 * Default admin credentials: admin / admin123
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final AdminUserRepository adminUserRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create default admin if none exists
        if (!adminUserRepository.existsByUsername("admin")) {
            AdminUser admin = new AdminUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFullName("Administrator");
            admin.setRole("ROLE_ADMIN");
            admin.setActive(true);
            adminUserRepository.save(admin);
            log.info("Default admin created – username: admin, password: admin123");
        }

        // Seed sample categories
        String[] defaultCategories = {"Electronics", "Clothing", "Food & Beverages", "Home & Kitchen", "Books"};
        for (String name : defaultCategories) {
            if (!categoryRepository.existsByName(name)) {
                Category cat = new Category();
                cat.setName(name);
                cat.setDescription("Browse our " + name + " collection");
                categoryRepository.save(cat);
            }
        }

        log.info("Data initialization complete.");
    }
}
