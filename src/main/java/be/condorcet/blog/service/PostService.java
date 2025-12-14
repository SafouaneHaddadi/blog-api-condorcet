package be.condorcet.blog.service;

import be.condorcet.blog.model.Post;
import be.condorcet.blog.model.User;
import be.condorcet.blog.model.Category;
import be.condorcet.blog.model.Tag;
import be.condorcet.blog.repository.PostRepository;
import be.condorcet.blog.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final CategoryService categoryService;
    private final TagService tagService;

    public PostService(PostRepository postRepository, UserService userService,
                       CategoryService categoryService, TagService tagService) {
        this.postRepository = postRepository;
        this.userService = userService;
        this.categoryService = categoryService;
        this.tagService = tagService;
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post avec l'ID " + id + " non trouvé"));
    }

    public Post createPost(Post post) {
        User author = userService.getUserById(post.getAuthor().getId());
        post.setAuthor(author);
        return postRepository.save(post);
    }

    public Post updatePost(Long id, Post postDetails) {
        Post post = getPostById(id);

        if (postDetails.getTitle() != null) post.setTitle(postDetails.getTitle());
        if (postDetails.getContent() != null) post.setContent(postDetails.getContent());
        if (postDetails.getAuthor() != null && postDetails.getAuthor().getId() != null) {
            User author = userService.getUserById(postDetails.getAuthor().getId());
            post.setAuthor(author);
        }

        return postRepository.save(post);
    }

    public void deletePost(Long id) {
        Post post = getPostById(id);
        postRepository.delete(post);
    }

    public List<Post> getPostsByAuthor(Long authorId) {
        User author = userService.getUserById(authorId);
        return postRepository.findByAuthor(author);
    }

    public List<Post> searchByTitle(String title) {
        return postRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Post> getPostsByCategory(Long categoryId) {
        Category category = categoryService.getCategoryById(categoryId);
        return postRepository.findByCategoriesContaining(category);
    }

    public List<Post> getPostsByTag(Long tagId) {
        Tag tag = tagService.getTagById(tagId);
        return postRepository.findByTagsContaining(tag);
    }

    public List<Post> getLatestPosts() {
        return postRepository.findTop10ByOrderByCreatedAtDesc();
    }

    public Post addCategoryToPost(Long postId, Long categoryId) {
        Post post = getPostById(postId);
        Category category = categoryService.getCategoryById(categoryId);
        post.addCategory(category);
        return postRepository.save(post);
    }

    public Post removeCategoryFromPost(Long postId, Long categoryId) {
        Post post = getPostById(postId);
        Category category = categoryService.getCategoryById(categoryId);
        post.removeCategory(category);
        return postRepository.save(post);
    }

    public Post addTagToPost(Long postId, Long tagId) {
        Post post = getPostById(postId);
        Tag tag = tagService.getTagById(tagId);
        post.addTag(tag);
        return postRepository.save(post);
    }

    public Post removeTagFromPost(Long postId, Long tagId) {
        Post post = getPostById(postId);
        Tag tag = tagService.getTagById(tagId);
        post.removeTag(tag);
        return postRepository.save(post);
    }
}
