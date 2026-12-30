package johnathonmasias.amt_theaters.backend.service;

import johnathonmasias.amt_theaters.backend.dto.MovieDto;

import java.util.List;

public interface MovieService {
    public MovieDto getMovieById(Long id);
    public List<MovieDto> getAllMovies();
}
