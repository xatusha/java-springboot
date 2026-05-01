package ge.tsu.app.controller;

import ge.tsu.app.config.AppConfig;
import ge.tsu.app.model.Product;
import ge.tsu.app.service.CategoryService;
import ge.tsu.app.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final AppConfig appConfig;

    @GetMapping
    public String listProducts(Model model) {
        log.info("Accessing product list page");
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("appConfig", appConfig);
        return "product-list";
    }

    @GetMapping("/add")
    public String addProductForm(Model model) {
        log.info("Accessing add product form");
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-form";
    }

    @GetMapping("/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        log.info("Accessing edit product form for id: {}", id);
        Product product = productService.getProductById(id);
        if (product == null) {
            log.warn("Product with id {} not found for editing", id);
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-form";
    }

    @PostMapping("/save")
    public String saveProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult result,
                              @RequestParam("image") MultipartFile image,
                              Model model) {
        if (result.hasErrors()) {
            log.error("Validation errors occurred while saving product");
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product-form";
        }

        try {
            productService.saveProduct(product, image);
        } catch (IOException e) {
            log.error("Error occurred while saving product image", e);
            model.addAttribute("error", "Could not save image");
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product-form";
        }

        log.info("Product saved successfully, redirecting (PRG)");
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}
