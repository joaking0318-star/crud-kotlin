package com.example.crud_kotlin.entidad

import jakarta.persistence.*

@Entity
@Table(name = "usuarios")
data class Usuario(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var nombre: String = "",

    @Column(nullable = false)
    var apellido: String = ""
)