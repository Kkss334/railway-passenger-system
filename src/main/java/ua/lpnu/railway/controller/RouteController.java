package ua.lpnu.railway.controller;

import org.springframework.web.bind.annotation.*;
import ua.lpnu.railway.model.RouteDto;
import ua.lpnu.railway.service.RouteService;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {
    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping
    public List<RouteDto> getRoutes() {
        return routeService.getAllRoutes();
    }

    @PostMapping
    public RouteDto createRoute(@RequestBody RouteDto route) {
        return routeService.addRoute(route);
    }

    @DeleteMapping("/{id}")
    public void deleteRoute(@PathVariable Long id) {
        routeService.deleteRoute(id);
    }
}
