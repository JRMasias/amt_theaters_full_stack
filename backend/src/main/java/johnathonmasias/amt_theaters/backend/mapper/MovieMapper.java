package johnathonmasias.amt_theaters.backend.mapper;

import johnathonmasias.amt_theaters.backend.dto.MovieDto;
import johnathonmasias.amt_theaters.backend.entity.Movie;

public class MovieMapper {
    public static MovieDto mapToMovieDto(Movie movie) {
        return new MovieDto(movie.getId(), movie.getTitle(), movie.getDescription(), movie.getRating(), movie.getStartDate(), movie.getLengthHours(), movie.getLengthMinutes());
    }

    public static Movie mapToMovie(MovieDto movieDto) {
        return new Movie(movieDto.id(), movieDto.title(), movieDto.description(), movieDto.rating(), movieDto.startDate(), movieDto.lengthHours(), movieDto.lengthMinutes());
    }
}
