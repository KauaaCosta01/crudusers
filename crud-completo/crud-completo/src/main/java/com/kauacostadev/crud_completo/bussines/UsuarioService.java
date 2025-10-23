package com.kauacostadev.crud_completo.bussines;


import com.kauacostadev.crud_completo.infrasctructure.entitys.Usuario;
import com.kauacostadev.crud_completo.infrasctructure.repositorys.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void salvarUsuario(Usuario usuario){
        usuarioRepository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorId(Long id){
        return usuarioRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Id não encontrado")
        );
    }

    public void deletarPorId(Long id){
        usuarioRepository.deleteById(id);
    }

    public void atualizarUsuarioPorId(Long id, Usuario usuario){
        Usuario usuarioEntity = buscarUsuarioPorId(id);
        Usuario usuarioAtualizado = Usuario.builder()
                .id(usuario.getId() != null ? usuario.getId() : usuarioEntity.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .pass(usuario.getPass())
                .build();

        usuarioRepository.saveAndFlush(usuarioAtualizado);
    }
}
