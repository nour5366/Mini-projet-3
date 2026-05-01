package com.nour.series.restcontrollers;

import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestMethod;
import com.nour.series.entites.Image;
import com.nour.series.entites.Series;
import com.nour.series.service.ImageService;
import com.nour.series.service.SeriesService;
import com.nour.series.dto.SeriesDTO;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/image")
@CrossOrigin
public class ImageRestController {

    @Autowired
    ImageService imageService;

    @Autowired
    SeriesService seriesService;

    @PostMapping("/upload")
    public Image uploadImage(@RequestParam("image") MultipartFile file) throws IOException {
        return imageService.uplaodImage(file);
    }

    @GetMapping("/get/info/{id}")
    public Image getImageDetails(@PathVariable("id") Long id) throws IOException {
        return imageService.getImageDetails(id);
    }

    @GetMapping("/load/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable("id") Long id) throws IOException {
        return imageService.getImage(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteImage(@PathVariable("id") Long id) {
        imageService.deleteImage(id);
    }

    @PostMapping(value = "/uplaodImageProd/{idProd}")
    public Image uploadMultiImages(@RequestParam("image") MultipartFile file,
            @PathVariable("idProd") Long idProd)
            throws IOException {
        return imageService.uplaodImageProd(file, idProd);
    }

    @RequestMapping(value = "/getImagesProd/{idProd}", method = RequestMethod.GET)
    public List<Image> getImagesProd(@PathVariable("idProd") Long idProd)
            throws IOException {
        return imageService.getImagesParProd(idProd);
    }

    @RequestMapping(value = "/uploadFS/{id}", method = RequestMethod.POST)
    public void uploadImageFS(@RequestParam("image") MultipartFile file, @PathVariable("id") Long id) throws IOException {
        SeriesDTO s = seriesService.getSeries(id);
        s.setImagePath(id + ".jpg");

        String uploadDir = System.getProperty("user.home") + "/images/";
        java.nio.file.Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Files.write(uploadPath.resolve(s.getImagePath()), file.getBytes());
        seriesService.saveSeries(s);
    }

    @RequestMapping(value = "/loadfromFS/{id}", method = RequestMethod.GET, produces = org.springframework.http.MediaType.IMAGE_JPEG_VALUE)
    public byte[] getImageFS(@PathVariable("id") Long id) throws IOException {
        SeriesDTO s = seriesService.getSeries(id);
        return Files.readAllBytes(Paths.get(System.getProperty("user.home") + "/images/" + s.getImagePath()));
    }
}
