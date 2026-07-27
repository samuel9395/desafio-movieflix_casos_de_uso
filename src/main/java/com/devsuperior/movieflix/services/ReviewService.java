package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository repository;
    private final AuthService authService;
    private final MovieRepository movieRepository;

    public ReviewService(ReviewRepository repository, AuthService authService, MovieRepository movieRepository) {
        this.repository = repository;
        this.authService = authService;
        this.movieRepository = movieRepository;
    }

    @Transactional
    public ReviewDTO insert(ReviewDTO dto) {
        Review entity = new Review();
        copyEntity(dto, entity);
        User user = authService.authenticated();
        entity.setUser(user);
        entity = repository.save(entity);
        return new ReviewDTO(entity);
    }


    private void copyEntity(ReviewDTO dto, Review entity) {
        entity.setText(dto.getText());

        // Obtém a referência do Movie apenas com o ID fornecido no DTO
        Movie movie = movieRepository.getReferenceById(dto.getMovieId());
        entity.setMovie(movie);
    }
}
