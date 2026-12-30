package johnathonmasias.amt_theaters.backend.dto;

public record MovieDto(Long id, String title, String description, String rating, String startDate, int lengthHours, int lengthMinutes) {
}
