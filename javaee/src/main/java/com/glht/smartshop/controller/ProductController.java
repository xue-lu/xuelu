package com.glht.smartshop.controller;

import com.github.pagehelper.PageInfo;
import com.glht.smartshop.entity.Product;
import com.glht.smartshop.service.CategoryService;
import com.glht.smartshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Value("${file.upload.path:uploads}")
    private String uploadPath;

    @Value("${file.upload.base-url:/uploads/}")
    private String baseUrl;

    // ========== 商品列表 ==========
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "5") int pageSize,
                       @RequestParam(required = false) Integer catId,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) Double minPrice,
                       @RequestParam(required = false) Double maxPrice,
                       Model model) {
        PageInfo<Product> pageInfo = productService.findPage(pageNum, pageSize, catId, name, minPrice, maxPrice);
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("catId", catId);
        model.addAttribute("name", name);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        return "product/list";
    }

    // ========== 跳转到添加页面 ==========
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "product/add";
    }

    // ========== 跳转到编辑页面 ==========
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        return "product/add";
    }

    // ========== 保存商品（新增或编辑） ==========
    @PostMapping("/save")
    public String saveProduct(
            @RequestParam(required = false) String id,               // 编辑时存在
            @RequestParam String name,
            @RequestParam Double price,
            @RequestParam Integer catId,
            @RequestParam(required = false) String descp,
            @RequestParam(required = false) String releaseDate,     // 接收字符串 yyyy-MM-dd
            @RequestParam(value = "photo", required = false) MultipartFile photoFile) throws IOException {

        // 构建商品对象
        Product product = new Product();
        if (id != null && !id.isEmpty()) {
            product.setId(Integer.parseInt(id));
        }
        product.setName(name);
        product.setPrice(price);
        product.setCatId(catId);
        product.setDescp(descp);

        // 手动解析日期
        if (releaseDate != null && !releaseDate.isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date parsedDate = sdf.parse(releaseDate);
                product.setReleaseDate(parsedDate);
            } catch (Exception e) {
                product.setReleaseDate(null);
            }
        } else {
            product.setReleaseDate(null);
        }

        // 图片上传处理
        if (photoFile != null && !photoFile.isEmpty()) {
            String originalFilename = photoFile.getOriginalFilename();
            String ext = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String newFileName = UUID.randomUUID().toString() + ext;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            Path filePath = Paths.get(uploadPath, newFileName);
            Files.write(filePath, photoFile.getBytes());
            product.setPhotoUrl(baseUrl + newFileName);
        }

        // 保存到数据库
        if (product.getId() == null) {
            productService.addProduct(product);
        } else {
            productService.updateProduct(product);
        }

        return "redirect:/product/list";
    }

    // ========== 删除商品 ==========
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
        return "redirect:/product/list";
    }
}