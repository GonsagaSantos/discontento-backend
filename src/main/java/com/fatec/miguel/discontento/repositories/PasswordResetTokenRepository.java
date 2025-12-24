package com.fatec.miguel.discontento.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatec.miguel.discontento.entities.PasswordResetToken;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long>{

    public Optional<PasswordResetToken> findByToken(String token);
}
