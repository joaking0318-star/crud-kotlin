package com.example.crud_kotlin.controlador

import com.example.crud_kotlin.entidad.Usuario
import com.example.crud_kotlin.repositorio.UsuarioRepositorio
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
@RequestMapping("/usuarios")
class UsuarioControlador(private val repo: UsuarioRepositorio) {

    @GetMapping
    fun listar(model: Model): String {
        model.addAttribute("usuarios", repo.findAll())
        return "crudusuarios"
    }

    @PostMapping("/guardar")
    fun guardar(@ModelAttribute usuario: Usuario): String {
        repo.save(usuario)
        return "redirect:/usuarios"
    }

    @GetMapping("/eliminar/{id}")
    fun eliminar(@PathVariable id: Long): String {
        repo.deleteById(id)
        return "redirect:/usuarios"
    }
}