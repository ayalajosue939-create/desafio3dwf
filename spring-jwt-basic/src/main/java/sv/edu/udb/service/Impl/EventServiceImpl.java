package sv.edu.udb.service.Impl;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import sv.edu.udb.entity.Event;

import sv.edu.udb.repository.EventRepository;

import sv.edu.udb.service.EventService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    public List<Event> getAllEvents() {

        return eventRepository.findAll();
    }

    @Override
    public Event saveEvent(Event event) {

        return eventRepository.save(event);
    }

    @Override
    public Event getEventById(Long id) {

        return eventRepository.findById(id)
                .orElseThrow();
    }

    @Override
    public void deleteEvent(Long id) {

        eventRepository.deleteById(id);
    }
}