package raffaele.U5_w2_d5.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name="dipendenti")
@Getter
@Setter
@NoArgsConstructor
@ToString
@JsonIgnoreProperties({"accountNonExpired", "accountNonLocked", "authorities", "credentialsNonExpired", "enabled"})
public class Dipendente {
    @Id
    @GeneratedValue
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String cognome;
    @Column(nullable = false, unique = true)
    private String email;
    @JsonIgnore
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String img;


    public Dipendente(String username, String email, String cognome, String nome,String password) {
        this.username = username;
        this.img = "https://picsum.photos/200/300";
        this.email = email;
        this.cognome = cognome;
        this.nome = nome;
        this.password=password;
    }
}

