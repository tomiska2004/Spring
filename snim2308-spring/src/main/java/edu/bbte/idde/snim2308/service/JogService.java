package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.model.Jog;
import edu.bbte.idde.snim2308.repository.JogJpaRepository;

import java.util.Optional;

public class JogService {
    private final JogJpaRepository jogRepository;

    public JogService(JogJpaRepository jogRepository) {
        this.jogRepository = jogRepository;
    }
    public Optional<Jog> getJogByToken(String token) {
        return jogRepository.findByToken(token);
    }

    public Jog findByTokenAndActionType(String token, String read) {
        return jogRepository.findByTokenAndActionType(token,read);
    }
}
