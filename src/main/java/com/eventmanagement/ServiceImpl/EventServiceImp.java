package com.eventmanagement.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eventmanagement.Repository.EventRepository;
import com.eventmanagement.Service.EventService;
import com.eventmanagement.entity.Event;

@Service
public class EventServiceImp implements EventService {
	
	private EventRepository eventRepository;

	@Override
	public Event createEvent(Event event) {
		
		return eventRepository.save(event);
	}

	@Override
	public List<Event> getAllEvents() {
		// TODO Auto-generated method stub
		return eventRepository.findAll();
	}

	@Override
	public Event getEventById(Long id) {
		// TODO Auto-generated method stub
		return eventRepository.findById(id).orElse(null);
	}

	@Override
	public Event updateEvent(Long id, Event event) {
		Event existingEvent = eventRepository.findById(id).orElse(null);
		if(existingEvent != null) {
			
			return eventRepository.save(existingEvent);
		}
		return null;
	}

	@Override
	public void deleteEvent(Long id) {
		Event existingEvent = eventRepository.findById(id).orElse(null);
		if(existingEvent != null) {
			eventRepository.deleteById(id);
		}
		return;
	}

}
