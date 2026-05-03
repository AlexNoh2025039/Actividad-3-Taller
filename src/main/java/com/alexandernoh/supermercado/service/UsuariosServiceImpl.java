package com.alexandernoh.supermercado.service;

import com.alexandernoh.supermercado.entity.Usuarios;
import com.alexandernoh.supermercado.repository.UsuariosRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuariosServiceImpl implements UsuariosService {

    private final UsuariosRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuariosServiceImpl(UsuariosRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Usuarios registrar(Usuarios usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        usuario.setRol("USER");
        usuario.setEstado(true);

        return repository.save(usuario);
    }

    @Override
    public List<Usuarios> listar() {
        return repository.findAll();
    }

    @Override
    public Usuarios crear(Usuarios usuarios) {
        usuarios.setPassword(passwordEncoder.encode(usuarios.getPassword()));
        return repository.save(usuarios);
    }

    @Override
    public Usuarios actualizar(Usuarios usuarios, Integer codigoUsuario) {
        Usuarios userDb = buscarPorId(codigoUsuario);
        userDb.setUsername(usuarios.getUsername());
        userDb.setEmail(usuarios.getEmail());
        if(usuarios.getPassword() != null && !usuarios.getPassword().isEmpty()){
            userDb.setPassword(passwordEncoder.encode(usuarios.getPassword()));
        }
        return repository.save(userDb);
    }

    @Override
    public Usuarios buscarPorId(Integer codigoUsuario) {
        return repository.findById(codigoUsuario).orElseThrow(() -> new RuntimeException("No existe"));
    }

    @Override
    public void eliminar(Integer codigoUsuario) {
        repository.deleteById(codigoUsuario);
    }
}