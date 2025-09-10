package com.igr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.igr.customexception.BusinessException;
import com.igr.customexception.EmptyInputException;
import com.igr.entity.Topic;
import com.igr.repo.TopicRepo;

@Service
public class TopicService {

	@Autowired
	private TopicRepo repo;

//	private List<Topic> topics = new ArrayList<>(
//			Arrays.asList(new Topic("spring", "Spring Framework", "Spring FrameWork Description"),
//					new Topic("java", "java Framework", "java FrameWork Description"),
//					new Topic("javaScript", "javaScript Framework", "javaScript FrameWork Description")));

	@RequestMapping()
	public List<Topic> getAllTopics() {
		List<Topic> topics = null;
		try {
			topics = repo.findAll();
			if (topics.isEmpty()) {
				throw new BusinessException("604", "list is completly empty");
			}
			return repo.findAll();
		} catch (Exception e) {
			throw new BusinessException("605", "somthing went wrong when fetching all topic" + e.getMessage());
		}

	}

	public Topic getTopic(String id) {	
			return repo.findById(id).get();
	
	}

	public Topic addTopic(Topic topic) {
		if (topic.getName().isEmpty() || topic.getName().length() == 0) {
			throw new EmptyInputException("601", "send proper name..");
		}
		try {
			Topic t1 = repo.save(topic);
			return t1;
		} catch (IllegalArgumentException e) {
			throw new BusinessException("602", "given employ is null" + e.getMessage());
		} catch (Exception e) {
			throw new BusinessException("603", "something went wrong in service layer " + e.getMessage());
		}
	}

	public void deleteTopic(String id) {

		try {
			repo.deleteById(id);
		} catch (IllegalArgumentException e) {
			throw new BusinessException("608", "given employ is null" + e.getMessage());
		}
	}

}
