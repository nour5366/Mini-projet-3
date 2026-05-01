package com.nour.series.service;

import java.io.IOException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import com.nour.series.entites.Image;

public interface ImageService {
    Image uplaodImage(MultipartFile file) throws IOException;
    Image getImageDetails(Long id) throws IOException;
    ResponseEntity<byte[]> getImage(Long id) throws IOException;
    void deleteImage(Long id);
    Image uplaodImageProd(MultipartFile file, Long idProd) throws IOException;
    java.util.List<Image> getImagesParProd(Long prodId);
}
