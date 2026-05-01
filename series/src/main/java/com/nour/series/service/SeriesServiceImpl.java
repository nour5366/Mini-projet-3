package com.nour.series.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.nour.series.entites.Pays;
import com.nour.series.entites.Series;
import com.nour.series.repos.PaysRepository;
import com.nour.series.repos.SeriesRepository;
import com.nour.series.dto.SeriesDTO;
import org.modelmapper.ModelMapper;
import java.util.stream.Collectors;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class SeriesServiceImpl implements SeriesService {

    @Autowired
    private SeriesRepository seriesRepository;

    @Autowired
    private PaysRepository paysRepository;

    @Override
    public SeriesDTO saveSeries(SeriesDTO s) {
        return convertEntityToDto(seriesRepository.save(convertDtoToEntity(s)));
    }

    @Override
    public SeriesDTO updateSeries(SeriesDTO s) {
        return convertEntityToDto(seriesRepository.save(convertDtoToEntity(s)));
    }

    @Override
    public void deleteSeries(Series s) {
        seriesRepository.delete(s);
    }

    @Override
    public void deleteSeriesById(Long id) {
        Series s = seriesRepository.findById(id).get();
        // supprimer l'image avant de supprimer la série
        try {
            if (s != null && s.getImagePath() != null) {
                java.nio.file.Path path = Paths.get(System.getProperty("user.home") + "/images/" + s.getImagePath());
                Files.deleteIfExists(path);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        seriesRepository.deleteById(id);
    }

    @Override
    public SeriesDTO getSeries(Long id) {
        return convertEntityToDto(seriesRepository.findById(id).get());
    }

    @Override
    public List<SeriesDTO> getAllSeries() {
        return seriesRepository.findAll().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<Series> getAllSeriesParPage(int page, int size) {
        return seriesRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<SeriesDTO> findByTitreSerie(String titre) {
        return seriesRepository.findByTitreSerie(titre).stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SeriesDTO> findByTitreSerieContains(String titre) {
        return seriesRepository.findByTitreSerieContains(titre).stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SeriesDTO> findByTitreSerieAndNombreEpisodes(String titre, Long nb) {
        return seriesRepository.findByTitreSerieAndNombreEpisodes(titre, nb).stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SeriesDTO> findByPays(Pays pays) {
        return seriesRepository.findByPays(pays).stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SeriesDTO> findByPaysCodePays(Long id) {
        return seriesRepository.findByPaysCodePays(id).stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SeriesDTO> findByOrderByTitreSerieAsc() {
        return seriesRepository.findByOrderByTitreSerieAsc().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SeriesDTO> trierSeriesTitresEpisodes() {
        return seriesRepository.trierSeriesTitresEpisodes().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<Pays> getAllPays() {
        return paysRepository.findAll();
    }

    @Autowired
    ModelMapper modelMapper;

    @Override
    public SeriesDTO convertEntityToDto(Series series) {
        modelMapper.getConfiguration().setMatchingStrategy(org.modelmapper.convention.MatchingStrategies.LOOSE);
        SeriesDTO seriesDTO = modelMapper.map(series, SeriesDTO.class);
        return seriesDTO;
    }

    @Override
    public Series convertDtoToEntity(SeriesDTO seriesDto) {
        Series series = modelMapper.map(seriesDto, Series.class);
        return series;
    }
}