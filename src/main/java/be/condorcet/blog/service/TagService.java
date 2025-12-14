package be.condorcet.blog.service;

import be.condorcet.blog.model.Tag;
import be.condorcet.blog.repository.TagRepository;
import be.condorcet.blog.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    public Tag getTagById(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tag avec l'ID " + id + " non trouvé"));
    }

    public Tag createTag(Tag tag) {
        if (tagRepository.existsByName(tag.getName())) {
            throw new RuntimeException("Un tag avec le nom '" + tag.getName() + "' existe déjà");
        }
        return tagRepository.save(tag);
    }

    public Tag updateTag(Long id, Tag tagDetails) {
        Tag tag = getTagById(id);

        if (tagDetails.getName() != null && !tagDetails.getName().equals(tag.getName())) {
            if (tagRepository.existsByName(tagDetails.getName())) {
                throw new RuntimeException("Un tag avec le nom '" + tagDetails.getName() + "' existe déjà");
            }
            tag.setName(tagDetails.getName());
        }

        return tagRepository.save(tag);
    }

    public void deleteTag(Long id) {
        Tag tag = getTagById(id);
        tagRepository.delete(tag);
    }

    public Tag getTagByName(String name) {
        return tagRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Tag '" + name + "' non trouvé"));
    }
}
