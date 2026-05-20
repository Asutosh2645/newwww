package com.propertyService.repository;

import com.propertyService.entity.PropertyPhotos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyPhotosRepository extends JpaRepository<PropertyPhotos, Long> {
}