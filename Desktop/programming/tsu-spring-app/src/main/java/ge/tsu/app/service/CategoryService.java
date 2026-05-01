package ge.tsu.app.service;

import ge.tsu.app.model.Category;
import ge.tsu.app.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        log.info("Fetching all categories");
        return categoryRepository.findAll();
    }

    public Category saveCategory(Category category) {
        if (category.getName() == null || category.getName().isEmpty()) {
            log.warn("Attempted to save category with empty name");
        }
        log.info("Saving category: {}", category.getName());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        log.info("Deleting category with id: {}", id);
        categoryRepository.deleteById(id);
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
