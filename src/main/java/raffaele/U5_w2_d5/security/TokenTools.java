package raffaele.U5_w2_d5.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import raffaele.U5_w2_d5.entities.Dipendente;
import raffaele.U5_w2_d5.exeptionn.UnauthorizedExeption;

import java.util.Date;

@Component
public class TokenTools {
    private final String secreet;

    public TokenTools(@Value("${jwt.secret}")String secreet) {
        this.secreet = secreet;
    }


//questo lo faccio per costruire il token con una data di avvio e una di fine...passandogli l'id interessato e con un segreto preso da application
    public String generateToken(Dipendente dipendente){
        return Jwts.builder()
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+ 1000*60*60*24*7))
                .subject(String.valueOf(dipendente.getId()))
                .signWith(Keys.hmacShaKeyFor(secreet.getBytes()))
                .compact();
    }



    public void verifyToken(String token) {
        //qui faccio il parse ovvero leggo e verifico la correttezza del token creato

        try{
            Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secreet.getBytes())).build().parse(token);
        } catch (Exception e) {
            throw new UnauthorizedExeption("Problemi col token! Effettua di nuovo il login!");
        }
    }


}
