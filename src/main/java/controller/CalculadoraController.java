package controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

// Imports de DTO
import dto.NumeroMayorDTO;
import dto.AreaTrianguloDTO;
import dto.VolumenEsferaDTO;
import dto.SuperficieCilindroDTO;
import dto.VolumenDodecaedroDTO;
import dto.PromedioDTO;
import dto.TasaCambioDTO;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CalculadoraController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // =========================================================================
    // 1. NÚMERO MAYOR
    // =========================================================================
    @PostMapping("/mayor")
    public Map<String, Object> guardarNumeroMayor(@RequestBody NumeroMayorDTO data) {
        String sql = "INSERT INTO numeros_mayores (n1, n2, n3, n4, resultado) VALUES (?, ?, ?, ?, ?)";
        try {
            jdbcTemplate.update(sql, data.getN1(), data.getN2(), data.getN3(), data.getN4(), data.getResultado());
            return Map.of("success", true, "message", "El número mayor fue guardado con exito.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar el Número Mayor: " + e.getMessage());
        }
    }

    // =========================================================================
    // 2. ÁREA TRIÁNGULO
    // =========================================================================
    @PostMapping("/triangulo")
    public Map<String, Object> guardarAreaTriangulo(@RequestBody AreaTrianguloDTO data) {
        String sql = "INSERT INTO area_triangulo (base, altura, resultado) VALUES (?, ?, ?)";
        try {
            jdbcTemplate.update(sql, data.getBase(), data.getAltura(), data.getResultado());
            return Map.of("success", true, "message", "Área de Triángulo guardada OK.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar Área de Triángulo: " + e.getMessage());
        }
    }

    // =========================================================================
    // 3. VOLUMEN ESFERA
    // =========================================================================
    @PostMapping("/esfera")
    public Map<String, Object> guardarVolumenEsfera(@RequestBody VolumenEsferaDTO data) {
        String sql = "INSERT INTO volumen_esfera (radio, resultado) VALUES (?, ?)";
        try {
            jdbcTemplate.update(sql, data.getRadio(), data.getResultado());
            return Map.of("success", true, "message", "Volumen de Esfera guardado OK.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar Volumen de Esfera: " + e.getMessage());
        }
    }

    // =========================================================================
    // 4. SUPERFICIE TOTAL CILINDRO
    // =========================================================================
    @PostMapping("/cilindro")
    public Map<String, Object> guardarSuperficieCilindro(@RequestBody SuperficieCilindroDTO data) {
        String sql = "INSERT INTO superficie_cilindro (radioc, alturac, resultado) VALUES (?, ?, ?)";
        try {
            jdbcTemplate.update(sql, data.getRadioc(), data.getAlturac(), data.getResultado());
            return Map.of("success", true, "message", "Superficie de Cilindro guardada OK.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar el Cilindro: " + e.getMessage());
        }
    }

    // =========================================================================
    // 5. VOLUMEN DODECAEDRO
    // =========================================================================
    @PostMapping("/dodecaedro")
    public Map<String, Object> guardarVolumenDodecaedro(@RequestBody VolumenDodecaedroDTO data) {
        String sql = "INSERT INTO volumen_dodecaedro (arista, resultado) VALUES (?, ?)";
        try {
            jdbcTemplate.update(sql, data.getArista(), data.getResultado());
            return Map.of("success", true, "message", "Volumen de Dodecaedro guardado OK.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar el dodecaedro: " + e.getMessage());
        }
    }

    // =========================================================================
    // 6. MAYOR, MENOR Y PROMEDIO (10 NÚMEROS)
    // =========================================================================
    @PostMapping("/promedio")
    public Map<String, Object> guardarPromedio(@RequestBody PromedioDTO data) {
        String sql = "INSERT INTO mayor_menor_promedio (n1, n2, n3, n4, n5, n6, n7, n8, n9, n10, mayor, menor, promedio) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            jdbcTemplate.update(sql, data.getN1(), data.getN2(), data.getN3(), data.getN4(), data.getN5(), data.getN6(), data.getN7(), data.getN8(), data.getN9(), data.getN10(), data.getMayor(), data.getMenor(), data.getPromedio());
            return Map.of("success", true, "message", "Promedio y extremos guardados OK.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar Promedio: " + e.getMessage());
        }
    }

    // =========================================================================
    // 7. TASA DE CAMBIO
    // =========================================================================
    @PostMapping("/tasa")
    public Map<String, Object> guardarTasaCambio(@RequestBody TasaCambioDTO data) {
        String sql = "INSERT INTO tasa_cambio (montousd, resultado) VALUES (?, ?)";
        try {
            jdbcTemplate.update(sql, data.getMontousd(), data.getResultado());
            return Map.of("success", true, "message", "Tasa de Cambio guardada OK.");
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false, "message", "Error de DB al guardar Tasa de Cambio: " + e.getMessage());
        }
    }
}