package com.orlando.apirest.repository;

import com.orlando.apirest.entity.Iva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IvaRepository extends JpaRepository<Iva, String> {
}

