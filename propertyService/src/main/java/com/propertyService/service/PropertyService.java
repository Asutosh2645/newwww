package com.propertyService.service;

import com.propertyService.component.PropertyKafkaProducer;
import com.propertyService.dto.PropertyDto;
import com.propertyService.dto.PropertyEvent;
import com.propertyService.entity.Property;
import com.propertyService.entity.Rooms;
import com.propertyService.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PropertyService {
    @Autowired
    private PropertyRepository propertyRepository;
    @Autowired
    private AreaRepository areaRepository;
    @Autowired
    private CityRepository cityRepository;
    @Autowired
    private StateRepository stateRepository;
    @Autowired
    private RoomsRepository roomsRepository;
    @Autowired
    private PropertyKafkaProducer producer;
    public PropertyDto addProperty(PropertyDto dto, MultipartFile[] files) {



        Property property = new Property();
        property.setNumberOfBathrooms(dto.getNumberOfBathrooms());
        property.setNumberOfBeds(dto.getNumberOfBeds());
        property.setName(dto.getName());
        property.setNumberOfGuestAllowed(dto.getNumberOfGuestAllowed());
        property.setNumberOfRooms(dto.getNumberOfRooms());
        property.setArea(areaRepository.findByName(dto.getArea()));
        property.setCity(cityRepository.findByName(dto.getCity()));
        property.setState((stateRepository.findByName(dto.getState())));

        Property savedProperty = propertyRepository.save(property);

        for(Rooms roomsDto : dto.getRooms()){
            Rooms rooms = new Rooms();
            rooms.setProperty(savedProperty);
            rooms.setRoomType(roomsDto.getRoomType());
            rooms.setBasePrice(roomsDto.getBasePrice());
            roomsRepository.save(rooms);

            PropertyEvent event = new PropertyEvent();
            event.setEventType("CREATE");
            event.setPropertyName(savedProperty.getName());
            event.setCity(dto.getCity());

            // 🔥 Send to Kafka
            producer.publishEvent(event);

        }
        return dto;
    }
}
