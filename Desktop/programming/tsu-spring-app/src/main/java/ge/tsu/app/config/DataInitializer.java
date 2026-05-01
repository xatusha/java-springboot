package ge.tsu.app.config;

import ge.tsu.app.model.Category;
import ge.tsu.app.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            categoryRepository.save(new Category(null, "Electronics", null));
            categoryRepository.save(new Category(null, "Books", null));
            categoryRepository.save(new Category(null, "Clothing", null));
        }
    }
}
