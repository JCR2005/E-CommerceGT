package e_comerce_gt.e_commerce_gt.Logic.ClienteLogic;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.model.tarjeta;
import e_comerce_gt.e_commerce_gt.repository.TarjetaRepository;

@Service("tarjetaLogic")
public class TarjetaLogic {

    @Autowired
    private TarjetaRepository tarjetaRepository;

    public boolean registrarTarjeta(tarjeta tarjeta) {
        if (validarTarjetaExistente(tarjeta.getNumeroTarjeta())) {
            return false;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        YearMonth yearMonth = YearMonth.parse(tarjeta.getFechaExpiracion().toString(), formatter);
        tarjeta.setFechaExpiracion(yearMonth);

        tarjetaRepository.save(tarjeta);
        return true;
    }

    public boolean validarTarjetaExistente(String numeroTarjeta) {
        tarjeta tarjetaExistente = tarjetaRepository.findByNumeroTarjeta(numeroTarjeta);
        return tarjetaExistente != null;
    }

    public List<tarjeta> obtenerTarjetasPorUsuario(int idUsuario) {
        return tarjetaRepository.findAll().stream()
                .filter(tarjeta -> tarjeta.getIdUsuario() == idUsuario)
                .toList();
    }

    public boolean eliminarTarjeta(int idTarjeta) {
        tarjeta tarjetaExistente = tarjetaRepository.findById(idTarjeta).orElse(null);
        System.out.println("ID Tarjeta a eliminar: " + idTarjeta);
        if (tarjetaExistente != null) {
            tarjetaRepository.delete(tarjetaExistente);
            return true;
        }
        return false;
    }
}
