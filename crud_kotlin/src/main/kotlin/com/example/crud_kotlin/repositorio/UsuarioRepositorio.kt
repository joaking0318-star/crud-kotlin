package com.example.crud_kotlin.repositorio

import com.example.crud_kotlin.entidad.Usuario
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UsuarioRepositorio : JpaRepository<Usuario, Long>