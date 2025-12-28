package com.job.posting.jobListing;

import com.job.posting.jobListing.model.Post;
import com.job.posting.jobListing.repository.PostRepository;
import com.job.posting.jobListing.repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class PostController {

    @Autowired
    PostRepository repo;
    @Autowired
    SearchRepository sRepo;
    @ApiIgnore
    @RequestMapping(value="/")
    public void redirect(HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui.html");
    }

    @GetMapping("/allPosts")
    public List<Post> getAllPosts(){
        return repo.findAll();
    }

    @GetMapping("/allPosts/{text}")
    public List<Post> searchText(@PathVariable String text){
        List<Post> posts = sRepo.searchByText(text);
        return posts;
    }

    @PostMapping("/savePost")
    public Post addData(@RequestBody Post post){
        return repo.save(post);
    }
}
