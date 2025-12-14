package be.condorcet.blog.repository;

import be.condorcet.blog.model.Comment;
import be.condorcet.blog.model.Post;
import be.condorcet.blog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPost(Post post);
    List<Comment> findByAuthor(User author);
    List<Comment> findByPostOrderByCreatedAtDesc(Post post);
}
