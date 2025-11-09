package com.eventmanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventmanagement.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

}
