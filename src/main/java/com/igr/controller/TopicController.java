package com.igr.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.igr.customexception.BusinessException;
import com.igr.customexception.ControllerException;
import com.igr.entity.Topic;
import com.igr.service.TopicService;

@RestController
public class TopicController {

	@Autowired
	private TopicService topicService;
//simple 1st
//	@RequestMapping("/topic")
//	public List<Topic> getTopic() {
//		return Arrays.asList(new Topic("Spring", "Spring Framework", "Spring FrameWork Description"),
//				new Topic("java", "java Framework", "java FrameWork Description"),
//				new Topic("javaScript", "javaScript Framework", "javaScript FrameWork Description"));
//
//	}

//	2nd 
	// this line is tell that map this is method to get /topics
	@GetMapping("/topics")
	public ResponseEntity<List<Topic>> getTopic() {
		List<Topic> topics = topicService.getAllTopics();
		return new ResponseEntity<>(topics, HttpStatus.ACCEPTED);
	}

	// this line is tell that map this is method to get /topics/id
	@GetMapping("/topics/{id}")
	public ResponseEntity<?> getTopic(@PathVariable String id) {
	Topic topic  = topicService.getTopic(id);
		return new ResponseEntity<>(topic, HttpStatus.FOUND);

	}

	// this line is tell that map this is method to any request thats post on the
	// /topics
	// request preload contain json representation of the Topic instance
	// and we are asking take that request body convert into topic and pass to add
	// topic
	@PostMapping("/topics")
	public ResponseEntity<?> addTopic(@RequestBody Topic topic) {
		Topic topicSave = topicService.addTopic(topic);
			return new ResponseEntity<>(topicSave, HttpStatus.CREATED);
		
	}

	@PutMapping("/topics/{id}")
	public void updateTopic(@RequestBody Topic topic) {
		topicService.addTopic(topic);

	}

	@DeleteMapping("/topics/{id}")
	public void deleteTopic(@PathVariable String id) {
		topicService.deleteTopic(id);

	}

}
