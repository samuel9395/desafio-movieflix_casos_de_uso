package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository repository;

    @Transactional(readOnly = true)
    public MovieDetailsDTO findById(Long id) {
        Optional<Movie> list = repository.findById(id);
        Movie entity = list.orElseThrow(() -> new ResourceNotFoundException("Entity not found with id " + id));

        return new MovieDetailsDTO(entity);
    }

    @Transactional(readOnly = true)
    public Page<MovieDetailsDTO> findByGenre(Long genreId, Pageable pageable) {
        Page<Movie> result = repository.findByGenre(genreId, pageable);
        return result.map(MovieDetailsDTO::new);
    }

    @Transactional(readOnly = true)
    public List<ReviewDTO> findReviewsByMovieId(Long id) {
        Movie entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Entity not found with id " + id));

        return entity.getReviews().stream().map(ReviewDTO::new).toList();
    }
}
