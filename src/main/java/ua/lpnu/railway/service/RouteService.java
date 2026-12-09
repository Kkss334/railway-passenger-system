package ua.lpnu.railway.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ua.lpnu.railway.model.RouteDto;

import java.util.List;

@Service
public class RouteService {
    private final JdbcTemplate jdbcTemplate;

    public RouteService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<RouteDto> getAllRoutes() {
        return jdbcTemplate.query(
            "SELECT id, train_number, departure_station, arrival_station, ticket_price FROM ROUTES",
            (rs, rowNum) -> new RouteDto(
                rs.getLong("id"),
                rs.getString("train_number"),
                rs.getString("departure_station"),
                rs.getString("arrival_station"),
                rs.getDouble("ticket_price")
            )
        );
    }

    public RouteDto addRoute(RouteDto route) {
        jdbcTemplate.update(
            "INSERT INTO ROUTES (id, train_number, departure_station, arrival_station, ticket_price) VALUES (?, ?, ?, ?, ?)",
            route.getId(), route.getTrainNumber(), route.getDepartureStation(), route.getArrivalStation(), route.getTicketPrice()
        );
        return route;
    }

    public void deleteRoute(Long id) {
        jdbcTemplate.update("DELETE FROM ROUTES WHERE id = ?", id);
    }
}
