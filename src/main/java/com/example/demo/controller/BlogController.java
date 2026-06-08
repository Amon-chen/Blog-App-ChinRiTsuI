package com.example.demo.controller;
import java.util.Optional;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Blog;
import com.example.demo.repository.BlogRepository;
@Controller
public class BlogController {

    @Autowired
    private BlogRepository blogRepository;

    @GetMapping("/blog/list")
    public String showList(Model model) {

        List<Blog> blogList =
                blogRepository.findAll();

        model.addAttribute(
                "blogList",
                blogList);

        return "blog-list";
    }

    @GetMapping("/blog/register")
    public String showRegister() {

        return "blog-register";
    }

    @PostMapping("/blog/register")
    public String registerBlog(
            @RequestParam String blogTitle,
            @RequestParam String categoryName,
            @RequestParam String blogImage,
            @RequestParam String article) {

        Blog blog = new Blog();

        blog.setBlogTitle(blogTitle);
        blog.setCategoryName(categoryName);
        blog.setBlogImage(blogImage);
        blog.setArticle(article);

        // 临时固定为登录用户ID=1
        blog.setAccountId(1L);

        blogRepository.save(blog);

        return "redirect:/blog/list";
    }

    @GetMapping("/blog/edit")
    public String showEdit(
            @RequestParam Long blogId,
            Model model) {

        Optional<Blog> blog =
                blogRepository.findById(blogId);

        model.addAttribute(
                "blog",
                blog.get());

        return "blog-edit";
    }

    @PostMapping("/blog/edit")
    public String editBlog(
            @RequestParam Long blogId,
            @RequestParam String blogTitle,
            @RequestParam String categoryName,
            @RequestParam String blogImage,
            @RequestParam String article) {

        Blog blog =
                blogRepository.findById(blogId).get();

        blog.setBlogTitle(blogTitle);
        blog.setCategoryName(categoryName);
        blog.setBlogImage(blogImage);
        blog.setArticle(article);

        blogRepository.save(blog);

        return "redirect:/blog/list";
    }


    @GetMapping("/blog/delete")
    public String deleteBlog(
            @RequestParam Long blogId) {

        blogRepository.deleteById(blogId);

        return "redirect:/blog/list";
    }
}