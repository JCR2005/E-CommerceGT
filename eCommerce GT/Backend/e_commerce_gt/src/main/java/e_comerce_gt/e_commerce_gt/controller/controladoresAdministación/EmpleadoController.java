package e_comerce_gt.e_commerce_gt.controller.controladoresAdministación;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import e_comerce_gt.e_commerce_gt.Responces.AuthResponce;
import e_comerce_gt.e_commerce_gt.Security.JwtUtil;
import e_comerce_gt.e_commerce_gt.model.User;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;

@RequestMapping("/api/empleados")
public class EmpleadoController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/registro")
    public ResponseEntity<AuthResponce> signup(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");
        String password = body.get("password");
        String nombre = body.get("nombre");
        String rol = body.get("rol");
        String fechaRegistro = body.get("fechaRegistro");

        if (correo == null || password == null || rol == null || nombre == null || correo.isEmpty() || password.isEmpty() || rol.isEmpty() || nombre.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new AuthResponce(null, "", "Faltan campos obligatorios."));
        }

        Optional<User> existingUser = userRepository.findByCorreo(correo);
        if (existingUser.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new AuthResponce(null, "", "Hey, parece que ya tienes una cuenta con ese correo, por favor inicia sesión."));
        }

        String hashedPassword = passwordEncoder.encode(password);

        User newUser = new User();
        newUser.setCorreo(correo);
        newUser.setPassword(hashedPassword);
        newUser.setRol(rol);
        newUser.setNombre(nombre);
        newUser.setFechaRegistro(Date.valueOf(LocalDate.parse(fechaRegistro)));
        newUser = userRepository.save(newUser);

        String token = jwtUtil.generateToken(newUser.getId(), correo, newUser.getRol());
        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponce(token, newUser.getRol(), "Te has registrado exitosamente, Bienvenido!."));
    }

}
