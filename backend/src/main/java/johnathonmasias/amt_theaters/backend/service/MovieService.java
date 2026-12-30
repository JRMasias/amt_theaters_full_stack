package johnathonmasias.amt_theaters.backend.service;

import johnathonmasias.amt_theaters.backend.dto.MovieDto;

import java.util.List;

public interface MovieService {
    // POST METHODS
    public MovieDto addMovie(MovieDto movieDto);

    // GET METHODS
    public MovieDto getMovieById(Long id);

    public List<MovieDto> getAllMovies();

    // UPDATE METHODS
    public MovieDto updateMovie(MovieDto movieDto, Long id);

    // DELETE METHODS
    public void deleteMovie(Long id);
}
