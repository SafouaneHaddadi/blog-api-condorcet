package be.condorcet.blog.service;

import be.condorcet.blog.model.Comment;
import be.condorcet.blog.model.Post;
import be.condorcet.blog.model.User;
import be.condorcet.blog.repository.CommentRepository;
import be.condorcet.blog.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostService postService;
    private final UserService userService;

    public CommentService(CommentRepository commentRepository, PostService postService, UserService userService) {
        this.commentRepository = commentRepository;
        this.postService = postService;
        this.userService = userService;
    }

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public Comment getCommentById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire avec l'ID " + id + " non trouvé"));
    }

    public Comment createComment(Comment comment) {
        Post post = postService.getPostById(comment.getPost().getId());
        User author = userService.getUserById(comment.getAuthor().getId());
        comment.setPost(post);
        comment.setAuthor(author);
        return commentRepository.save(comment);
    }

    public Comment updateComment(Long id, Comment commentDetails) {
        Comment comment = getCommentById(id);
        if (commentDetails.getText() != null) comment.setText(commentDetails.getText());
        return commentRepository.save(comment);
    }

    public void deleteComment(Long id) {
        Comment comment = getCommentById(id);
        commentRepository.delete(comment);
    }

    public List<Comment> getCommentsByPost(Long postId) {
        Post post = postService.getPostById(postId);
        return commentRepository.findByPostOrderByCreatedAtDesc(post);
    }

    public List<Comment> getCommentsByAuthor(Long authorId) {
        User author = userService.getUserById(authorId);
        return commentRepository.findByAuthor(author);
    }
}
