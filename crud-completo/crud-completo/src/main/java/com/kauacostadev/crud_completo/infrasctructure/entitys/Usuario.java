package com.kauacostadev.crud_completo.infrasctructure.entitys;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.aspectj.bridge.IMessage;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "O nome não pode estar vazio")
    @Column(name = "nome", nullable = false)
    private String nome;

    @Email(message = "O email deve ser válido")
    @NotBlank(message = "O E-mail é obrigatorio")
    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @NotBlank(message = "A senha é obrogatória")
    @Column(name = "senha", nullable = false)
    private String pass;
}
