package sv.edu.udb.service;

import sv.edu.udb.entity.Event;

import java.util.List;

public interface EventService {

    List<Event> getAllEvents();

    Event saveEvent(Event event);

    Event getEventById(Long id);

    void deleteEvent(Long id);
}
