package com.eventmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.eventmanagement.Service.EventService;
import com.eventmanagement.entity.Event;

@RestController
public class EventController {
	
	private EventService eventService;
	
	@PostMapping("/events")
	public ResponseEntity<Event> createEvent(@RequestBody Event event) {
		Event createdEvent = eventService.createEvent(event);
		return new ResponseEntity<>(createdEvent, HttpStatus.CREATED);
	}
	
	@GetMapping("/getevents")
	public ResponseEntity<List<Event>> getAllEvents() {
		List<Event> events = eventService.getAllEvents();
		return new ResponseEntity<>(events, HttpStatus.OK);
	}
	
	@GetMapping("/events/{id}")
	public ResponseEntity<Event> getEventById(Long id) {
		Event event = eventService.getEventById(id);
		return new ResponseEntity<>(event, HttpStatus.OK);
	}
	
	@PostMapping("/updateevents/{id}")
	public ResponseEntity<Event> updateEvent(Long id, @RequestBody Event event) {
		Event updatedEvent = eventService.updateEvent(id, event);
		return new ResponseEntity<>(updatedEvent, HttpStatus.OK);
	}
	
	@DeleteMapping("/events/{id}")
	public ResponseEntity<String> deleteEvent(Long id) {
	    eventService.deleteEvent(id);
	    return new ResponseEntity<>("Event deleted successfully", HttpStatus.NO_CONTENT);
	}

	
	
		

}
