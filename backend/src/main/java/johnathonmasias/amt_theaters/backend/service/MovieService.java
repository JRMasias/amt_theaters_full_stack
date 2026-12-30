package johnathonmasias.amt_theaters.backend.service;

import johnathonmasias.amt_theaters.backend.dto.MovieDto;

public interface MovieService {
    public MovieDto getMovieById(Long id);
}
