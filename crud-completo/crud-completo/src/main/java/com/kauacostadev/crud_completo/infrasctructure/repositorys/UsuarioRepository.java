package com.kauacostadev.crud_completo.infrasctructure.repositorys;

import com.kauacostadev.crud_completo.infrasctructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    Optional<Usuario> findById(Long id);

    @Transactional
    void deleteById(Long id);
}
