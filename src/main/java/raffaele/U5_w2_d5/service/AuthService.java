package raffaele.U5_w2_d5.service;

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

    public AuthService(DipendenteService dipendenteService, TokenTools tokenTools) {
        this.dipendenteService = dipendenteService;
        this.tokenTools = tokenTools;
    }

    public String checkcredenziali(LoginDTO body){
        try{
            Dipendente trovato = this.dipendenteService.findByEmail(body.email());
            if(trovato.getPassword().equals(body.password())){
                return this.tokenTools.generateToken(trovato);
            }else{
                throw new UnauthorizedExeption("Credenziali errate");
            }


        } catch (NotFoundException e) {
            throw new UnauthorizedExeption("Credenziali errate");
        }
    }
}
