package com.nour.series.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nour.series.entites.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
