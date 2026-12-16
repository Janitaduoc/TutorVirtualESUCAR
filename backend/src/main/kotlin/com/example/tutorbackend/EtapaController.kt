package com.example.tutorbackend

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/etapas")
class EtapaController(private val repo: EtapaRepository) {

    @GetMapping
    fun listar(): List<EtapaEntidad> = repo.findAll()

    @GetMapping("/{id}")
    fun obtener(@PathVariable id: Long): ResponseEntity<EtapaEntidad> =
        repo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun crear(@RequestBody etapa: EtapaEntidad): EtapaEntidad = repo.save(etapa)

    @PutMapping("/{id}")
    fun actualizar(@PathVariable id: Long, @RequestBody etapa: EtapaEntidad): ResponseEntity<EtapaEntidad> =
        if (repo.existsById(id)) ResponseEntity.ok(repo.save(etapa.copy(id = id)))
        else ResponseEntity.notFound().build()

    @DeleteMapping("/{id}")
    fun borrar(@PathVariable id: Long): ResponseEntity<Void> =
        if (repo.existsById(id)) {
            repo.deleteById(id)
            ResponseEntity.noContent().build()
        } else ResponseEntity.notFound().build()
}