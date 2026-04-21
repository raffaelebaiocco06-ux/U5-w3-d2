package raffaele.U5_w2_d5.controller;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import raffaele.U5_w2_d5.entities.Dipendente;
import raffaele.U5_w2_d5.exeptionn.ValidationException;
import raffaele.U5_w2_d5.payload.DipendenteDTO;
import raffaele.U5_w2_d5.payload.LoginDTO;
import raffaele.U5_w2_d5.payload.LoginRespDTO;
import raffaele.U5_w2_d5.payload.NewDipendenteDTO;
import raffaele.U5_w2_d5.service.AuthService;
import raffaele.U5_w2_d5.service.DipendenteService;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final DipendenteService dipendenteService;

    public AuthController(AuthService authService, DipendenteService dipendenteService) {
        this.authService = authService;
        this.dipendenteService = dipendenteService;
    }

    @PostMapping("/login")
    public LoginRespDTO login(@RequestBody LoginDTO body){
        return new LoginRespDTO(this.authService.checkcredenziali(body));
    }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)//201
    public NewDipendenteDTO salvanuovo(@RequestBody @Validated DipendenteDTO body , BindingResult validationResult){
        if (validationResult.hasErrors()) {
            List<String> errors = validationResult.getFieldErrors().stream().map(error -> error.getDefaultMessage()).toList();
            throw new ValidationException(errors);
        }
        Dipendente dipendente=this.dipendenteService.salva(body);
        return new NewDipendenteDTO(dipendente.getId());
    }

}
