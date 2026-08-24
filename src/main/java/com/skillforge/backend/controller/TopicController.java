package com.skillforge.backend.controller;

import com.skillforge.backend.entity.Topic;
import com.skillforge.backend.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/topics")
@CrossOrigin(origins = "*")
public class TopicController {
    @Autowired
    private TopicRepository topicRepository;

    @GetMapping
    public List<Topic> getAllTopics() {
        return topicRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Topic getTopic(@PathVariable Long id) {
        return topicRepository.findById(id).orElse(null);
    }
    
    @GetMapping("/subject/{subjectId}")
    public List<Topic> getTopicsBySubject(@PathVariable Long subjectId) {
        return topicRepository.findBySubjectId(subjectId);
    }

    @PostMapping
    public Topic createTopic(@RequestBody Topic topic) {
        return topicRepository.save(topic);
    }
    
    @PutMapping("/{id}")
    public Topic updateTopic(@PathVariable Long id, @RequestBody Topic details) {
        Topic topic = topicRepository.findById(id).orElse(null);
        if(topic != null) {
            topic.setName(details.getName());
            topic.setDescription(details.getDescription());
            if(details.getSubject() != null) {
                topic.setSubject(details.getSubject());
            }
            return topicRepository.save(topic);
        }
        return null;
    }
    
    @DeleteMapping("/{id}")
    public void deleteTopic(@PathVariable Long id) {
        topicRepository.deleteById(id);
    }
}
