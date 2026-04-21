package raffaele.U5_w2_d5.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import raffaele.U5_w2_d5.exeptionn.UnauthorizedExeption;

import java.io.IOException;

@Component
public class TokenFilter extends OncePerRequestFilter {
    private final TokenTools tokenTools;

    public TokenFilter(TokenTools tokenTools) {
        this.tokenTools = tokenTools;
    }
    @Override
    protected void doFilterInternal (HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException , IOException{
        //questo fa il controllo del token a ogni richiesta...verifica la validita


        String authHeader= request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) throw new UnauthorizedExeption("Inserire il token nell'authorization header nel formato corretto");
        //questo estrae il token dall'header
        String accessToken = authHeader.replace("Bearer ", "");
        // questo lo verifica con il metodo creato in tokenTools
        tokenTools.verifyToken(accessToken);

        // 4. Se tutto è OK -> Andiamo avanti con la catena (o un prossimo filtro o direttamente il controller)
        filterChain.doFilter(request, response);

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException{
     return new AntPathMatcher().match("/auth/**",request.getServletPath());
    }
}
