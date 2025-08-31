package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.com.entity.Product;
import ra.com.service.ProductService;

import java.util.List;

@Controller
@RequestMapping("/product" )
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public String getAllProducts(Model model, @RequestParam(name = "name", required = false, defaultValue = "") String name) {
        List<Product> products = productService.getProductsByName(name);
        model.addAttribute("products", products);
        model.addAttribute("name", name);
        return "product";
    }
}
