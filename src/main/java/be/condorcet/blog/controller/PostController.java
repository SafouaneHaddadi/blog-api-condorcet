package be.condorcet.blog.controller;

import be.condorcet.blog.model.Post;
import be.condorcet.blog.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@Valid @RequestBody Post post) {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(post));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @Valid @RequestBody Post postDetails) {
        return ResponseEntity.ok(postService.updatePost(id, postDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<Post>> getPostsByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(postService.getPostsByAuthor(authorId));
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<Post>> searchByTitle(@RequestParam String title) {
        return ResponseEntity.ok(postService.searchByTitle(title));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Post>> getPostsByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(postService.getPostsByCategory(categoryId));
    }

    @GetMapping("/tag/{tagId}")
    public ResponseEntity<List<Post>> getPostsByTag(@PathVariable Long tagId) {
        return ResponseEntity.ok(postService.getPostsByTag(tagId));
    }

    @GetMapping("/latest")
    public ResponseEntity<List<Post>> getLatestPosts() {
        return ResponseEntity.ok(postService.getLatestPosts());
    }

    @PostMapping("/{postId}/category/{categoryId}")
    public ResponseEntity<Post> addCategoryToPost(@PathVariable Long postId, @PathVariable Long categoryId) {
        return ResponseEntity.ok(postService.addCategoryToPost(postId, categoryId));
    }

    @DeleteMapping("/{postId}/category/{categoryId}")
    public ResponseEntity<Post> removeCategoryFromPost(@PathVariable Long postId, @PathVariable Long categoryId) {
        return ResponseEntity.ok(postService.removeCategoryFromPost(postId, categoryId));
    }

    @PostMapping("/{postId}/tag/{tagId}")
    public ResponseEntity<Post> addTagToPost(@PathVariable Long postId, @PathVariable Long tagId) {
        return ResponseEntity.ok(postService.addTagToPost(postId, tagId));
    }

    @DeleteMapping("/{postId}/tag/{tagId}")
    public ResponseEntity<Post> removeTagFromPost(@PathVariable Long postId, @PathVariable Long tagId) {
        return ResponseEntity.ok(postService.removeTagFromPost(postId, tagId));
    }
}
