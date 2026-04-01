package com.compuwork.controller;

import com.compuwork.models.Cargo;
import com.compuwork.models.EmpleadoPermanente;
import com.compuwork.models.EmpleadoTemporal;
import com.compuwork.service.EmpleadoServicio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {
    private final EmpleadoServicio empleadoServicio;

    public EmpleadoController(EmpleadoServicio empleadoServicio) {
        this.empleadoServicio = empleadoServicio;
    }

    @GetMapping
    public String listarEmpleados(Model model){
        var empleados=empleadoServicio.listarEmpleados();
        
        var permanentes=empleados.stream().filter(e->e instanceof EmpleadoPermanente).toList();
        var temporales=empleados.stream().filter(e->e instanceof EmpleadoTemporal).toList();
        
        model.addAttribute("permanentes",permanentes);
        model.addAttribute("temporales",temporales);
        model.addAttribute("vista","empleados/lista");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @GetMapping("/nuevo-permanente")
    public String formularioPermanente(Model model) {
        model.addAttribute("cargos",Cargo.values());
        model.addAttribute("vista","empleados/formulario-permanente");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/nuevo-permanente")
    public String guardarPermanente(
        @RequestParam String nombre,
        @RequestParam String apellido,
        @RequestParam String documento,
        @RequestParam double salario,
        @RequestParam LocalDate fechaInicio,
        @RequestParam Cargo cargo
    ){
        EmpleadoPermanente empleadoPermanente = new EmpleadoPermanente(0,nombre,apellido,documento,salario,cargo, fechaInicio);
        empleadoServicio.agregar(empleadoPermanente);
        return "redirect:/empleados";
    }

    @GetMapping("/nuevo-temporal")
    public String formularioTemporal(Model model){
        model.addAttribute("vista","empleados/formulario-temporal");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/nuevo-temporal")
    public String guardarTemporal(
            @RequestParam String nombre,
            @RequestParam String apellido,
            @RequestParam String documento,
            @RequestParam double valorHora,
            @RequestParam double horaTrabajada,
            @RequestParam LocalDate fechaInicio,
            @RequestParam LocalDate fechaFin
    ){
        EmpleadoTemporal empleadoTemporal=new EmpleadoTemporal(0,nombre,apellido,documento,fechaInicio,fechaFin,valorHora,horaTrabajada);
        empleadoServicio.agregar(empleadoTemporal);
        return "redirect:/empleados";
    }

    @GetMapping("/editar/{id}")
    public String editarEmpleado(@PathVariable int id, Model model){
        var empleado=empleadoServicio.buscarPorId(id).orElseThrow();
        model.addAttribute("empleado",empleado);

        if(empleado instanceof EmpleadoPermanente){
            model.addAttribute("cargos",Cargo.values());
            model.addAttribute("vista","empleados/formulario-editar-permanente");
        }else{
            model.addAttribute("vista","empleados/formulario-editar-temporal");
        }
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/editar/{id}")
    public String actualizarEmpleado(
        @PathVariable int id,
        @RequestParam String nombre,
        @RequestParam String apellido,
        @RequestParam String documento,
        @RequestParam(required = false) Double salario,
        @RequestParam(required = false) Cargo cargo,
        @RequestParam(required = false) Double valorHora,
        @RequestParam(required = false) Double horaTrabajada,
        @RequestParam(required = false) LocalDate fechaInicio,
        @RequestParam(required = false) LocalDate fechaFin
    ){
        var empleadoAEditar=empleadoServicio.buscarPorId(id);

        if(empleadoAEditar.isPresent()){
            var empleado=empleadoAEditar.get();

            empleado.actualizarDatos(nombre,apellido,documento);

            if(empleado instanceof EmpleadoPermanente perma){
                perma.actualizarPermanente(salario,cargo,fechaInicio);
            }

            if(empleado instanceof EmpleadoTemporal temporal){
                temporal.actualizarTemporal(valorHora,horaTrabajada, fechaInicio, fechaFin);
            }
        }
        return "redirect:/empleados";

    }

    @PostMapping("/eliminar/{id}")
    public String elminar(@PathVariable int id){
        empleadoServicio.eliminar(id);
        return "redirect:/empleados";
    }
}
