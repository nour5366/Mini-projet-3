package com.nour.series.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.nour.series.entites.Pays;
import com.nour.series.entites.Series;
import com.nour.series.dto.SeriesDTO;

public interface SeriesService {
    SeriesDTO saveSeries(SeriesDTO s);

    SeriesDTO updateSeries(SeriesDTO s);

    void deleteSeries(Series s);

    void deleteSeriesById(Long id);

    SeriesDTO getSeries(Long id);

    List<SeriesDTO> getAllSeries();

    SeriesDTO convertEntityToDto (Series series);

    Series convertDtoToEntity(SeriesDTO seriesDto);

    Page<Series> getAllSeriesParPage(int page, int size);

    List<SeriesDTO> findByTitreSerie(String titre);

    List<SeriesDTO> findByTitreSerieContains(String titre);

    List<SeriesDTO> findByTitreSerieAndNombreEpisodes(String titre, Long nb);

    List<SeriesDTO> findByPays(Pays pays);

    List<SeriesDTO> findByPaysCodePays(Long id);

    List<SeriesDTO> findByOrderByTitreSerieAsc();

    List<SeriesDTO> trierSeriesTitresEpisodes();

    List<Pays> getAllPays();
}