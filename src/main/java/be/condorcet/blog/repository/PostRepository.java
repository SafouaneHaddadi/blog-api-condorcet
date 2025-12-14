package be.condorcet.blog.repository;

import be.condorcet.blog.model.Post;
import be.condorcet.blog.model.User;
import be.condorcet.blog.model.Category;
import be.condorcet.blog.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByAuthor(User author);
    List<Post> findByTitleContainingIgnoreCase(String title);
    List<Post> findByCategoriesContaining(Category category);
    List<Post> findByTagsContaining(Tag tag);
    List<Post> findTop10ByOrderByCreatedAtDesc();
}
