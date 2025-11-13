package com.JwtprojectSpB.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.JwtprojectSpB.model.RefreshToken;
@Repository
public interface RefreshTokenRepo  extends JpaRepository<RefreshToken, String>{

}
