package com.systronic.demo.service;
import com.systronic.demo.model.Tarjeta;
import com.systronic.demo.repository.TarjetaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaService(TarjetaRepository tarjetaRepository) {
        this.tarjetaRepository = tarjetaRepository;
    }

    // CONSULTAR SALDO
    public String consultarSaldo(String uid) {

        Optional<Tarjeta> tarjetaOptional = tarjetaRepository.findByUid(uid);

        if (tarjetaOptional.isEmpty()) {
            return "TARJETA_NO_EXISTE";
        }

        Tarjeta tarjeta = tarjetaOptional.get();

        return "SALDO_ACTUAL: " + tarjeta.getSaldo();
    }

    // COBRAR
    public String procesarPago(String uid) {

        Optional<Tarjeta> tarjetaOptional = tarjetaRepository.findByUid(uid);

        if (tarjetaOptional.isEmpty()) {
            return "TARJETA_NO_EXISTE";
        }

        Tarjeta tarjeta = tarjetaOptional.get();

        if (tarjeta.getSaldo() <= 0) {
            return "SIN_SALDO";
        }

        tarjeta.setSaldo(tarjeta.getSaldo() - 1);

        tarjetaRepository.save(tarjeta);

        return "OK|Saldo actual: " + tarjeta.getSaldo();
    }
}