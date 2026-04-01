package com.compuwork.controller;

import com.compuwork.models.Empleado;
import com.compuwork.service.DepartamentoServicio;
import com.compuwork.service.EmpleadoServicio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;

@Controller
@RequestMapping("/departamentos")
public class DepartamentoController {

    private final DepartamentoServicio departamentoServicio;
    private final EmpleadoServicio empleadoServicio;

    public DepartamentoController(DepartamentoServicio departamentoServicio, EmpleadoServicio empleadoServicio) {
        this.departamentoServicio = departamentoServicio;
        this.empleadoServicio = empleadoServicio;
    }

    @GetMapping
    public String listar(Model model){
        var departamentos=departamentoServicio.listarDepartamentos();

        model.addAttribute("departamentos",departamentos);
        model.addAttribute("vista","departamentos/lista");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @GetMapping("/nuevo")
    public String nuevoDepartamento(Model model){
        model.addAttribute("vista","departamentos/formulario-departamento");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/nuevo")
    public String guardar(
            @RequestParam String nombre,
            @RequestParam String descripcion
    ){
        departamentoServicio.agregar(nombre, descripcion);
        return "redirect:/departamentos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        var departamento=departamentoServicio.buscarPorId(id).orElseThrow();

        model.addAttribute("departamento",departamento);
        model.addAttribute("vista","departamentos/formulario-editar");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(
        @PathVariable int id,
        @RequestParam String nombre,
        @RequestParam String descripcion
    ){
        var dep=departamentoServicio.buscarPorId(id);
        if(dep.isPresent()){
            var d=dep.get();
            d.actualizar(nombre, descripcion);
        }
        return "redirect:/departamentos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        departamentoServicio.eliminar(id);
        return "redirect:/departamentos";
    }

    @GetMapping("/{id}")
    public String verDepartamento(@PathVariable int id, Model model){
        var departamento=departamentoServicio.buscarPorId(id).orElseThrow();
        var empleadosDisponibles=empleadoServicio.listarEmpleados().stream().filter(emp->!departamentoServicio.empleadoYaAsignado(emp)).toList();

        model.addAttribute("departamento",departamento);
        model.addAttribute("empleadosDisponibles",empleadosDisponibles);
        model.addAttribute("vista","departamentos/detalle");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/{id}/asociar")
    public String asociarEmpleado(
            @PathVariable int id,
            @RequestParam int empleadoId
    ){
        Empleado empleado=empleadoServicio.buscarPorId(empleadoId).orElseThrow();
        departamentoServicio.asociarEmpleado(id, empleado);

        return "redirect:/departamentos/{id}";
    }

    @PostMapping("/{id}/desasociar")
    public String desasociarEmpleado(
            @PathVariable int id,
            @RequestParam int empleadoId
    ){
        Empleado empleado=empleadoServicio.buscarPorId(empleadoId).orElseThrow();
        departamentoServicio.desasociarEmpleado(id, empleado);
        return "redirect:/departamentos/{id}";
    }

}
