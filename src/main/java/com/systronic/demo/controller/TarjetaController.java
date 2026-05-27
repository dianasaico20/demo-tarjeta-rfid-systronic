package com.systronic.demo.controller;
import com.systronic.demo.service.TarjetaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rfid")
public class TarjetaController {

    private final TarjetaService tarjetaService;

    public TarjetaController(TarjetaService tarjetaService) {
        this.tarjetaService = tarjetaService;
    }


    // CONSULTAR SALDO
    @GetMapping("/leer")
    public String leerTarjeta(@RequestParam String uid) {

        return tarjetaService.consultarSaldo(uid);

    }


    // DESCONTAR SALDO
    @PostMapping("/cobrar")
    public String cobrarTarjeta(@RequestParam String uid) {

        return tarjetaService.procesarPago(uid);

    }
}