package raffaele.U5_w2_d5.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import raffaele.U5_w2_d5.entities.Dipendente;
import raffaele.U5_w2_d5.exeptionn.NotFoundException;
import raffaele.U5_w2_d5.exeptionn.UnauthorizedExeption;
import raffaele.U5_w2_d5.payload.LoginDTO;
import raffaele.U5_w2_d5.security.TokenTools;

@Service
public class AuthService {
    private final DipendenteService dipendenteService;
    private final TokenTools tokenTools;
    private final PasswordEncoder bcrypt;

    public AuthService(DipendenteService dipendenteService, TokenTools tokenTools, PasswordEncoder bcrypt) {
        this.dipendenteService = dipendenteService;
        this.tokenTools = tokenTools;
        this.bcrypt = bcrypt;
    }

    public String checkcredenziali(LoginDTO body){
        try{
            Dipendente trovato = this.dipendenteService.findByEmail(body.email());

            if(this.bcrypt.matches(body.password(), trovato.getPassword())){ //con il metodo matches vedo se sono uguali visto che equal non puo funzionare in questo...si deve ricorrere alla funzione hash
                return this.tokenTools.generateToken(trovato);
            }else{
                throw new UnauthorizedExeption("Credenziali errate");
            }


        } catch (NotFoundException e) {
            throw new UnauthorizedExeption("Credenziali errate");
        }
    }
}
