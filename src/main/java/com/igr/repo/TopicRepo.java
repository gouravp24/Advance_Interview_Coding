package com.igr.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.igr.entity.Topic;

public interface TopicRepo extends JpaRepository<Topic, String>  {

}
