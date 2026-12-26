package com.revlimit.controller;

import com.revlimit.dto.VehicleRequest;
import com.revlimit.dto.VehicleResponse;
import com.revlimit.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service){
        this.service = service;
    }

    @GetMapping
    public List<VehicleResponse> buscar(@RequestParam(required = false) String marca, @RequestParam(required = false) String modelo, @RequestParam(required = false) Integer ano){
        return service.buscar(marca, modelo, ano);
    }

    @PostMapping
    public ResponseEntity<VehicleResponse> cadastrar(@Valid @RequestBody VehicleRequest request){
        VehicleResponse response = service.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
