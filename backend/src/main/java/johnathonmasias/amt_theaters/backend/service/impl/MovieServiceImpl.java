package johnathonmasias.amt_theaters.backend.service.impl;

import johnathonmasias.amt_theaters.backend.dto.MovieDto;
import johnathonmasias.amt_theaters.backend.entity.Movie;
import johnathonmasias.amt_theaters.backend.mapper.MovieMapper;
import johnathonmasias.amt_theaters.backend.repository.MovieRepository;
import johnathonmasias.amt_theaters.backend.service.MovieService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MovieServiceImpl implements MovieService {
    private MovieRepository movieRepository;

    /*
     *
     * POST METHODS
     *
     */
    @Override
    public MovieDto addMovie(MovieDto movieDto) {
        Movie movie = new Movie(movieDto.id(), movieDto.title(), movieDto.description(), movieDto.rating(), movieDto.startDate(), movieDto.lengthHours(), movieDto.lengthMinutes());
        Movie savedMovie = movieRepository.save(movie);

        return MovieMapper.mapToMovieDto(savedMovie);
    }

    /*
     *
     * GET METHODS
     *
     */
    @Override
    public MovieDto getMovieById(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("message"));
        return MovieMapper.mapToMovieDto(movie);
    }

    @Override
    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();

        return movies.stream().map(MovieMapper::mapToMovieDto).toList();
    }

    /*
     *
     * UPDATE METHODS
     *
     */
    @Override
    public MovieDto updateMovie(MovieDto movieDto, Long id) {
        Movie foundMovie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Could not find movie"));

        foundMovie.setTitle(movieDto.title());
        foundMovie.setDescription(movieDto.description());
        foundMovie.setRating(movieDto.rating());
        foundMovie.setStartDate(movieDto.startDate());
        foundMovie.setLengthHours(movieDto.lengthHours());
        foundMovie.setLengthMinutes(movieDto.lengthMinutes());

        Movie updatedMovie = movieRepository.save(foundMovie);

        return MovieMapper.mapToMovieDto(updatedMovie);
    }

    /*
     *
     * DELETE METHODS
     *
     */
    @Override
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Could not find movie"));

        movieRepository.delete(movie);
    }
}
