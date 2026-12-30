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
}
