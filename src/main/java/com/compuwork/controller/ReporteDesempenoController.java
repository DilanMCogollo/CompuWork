package com.compuwork.controller;

import com.compuwork.models.ReporteDesempeno;
import com.compuwork.service.EmpleadoServicio;
import com.compuwork.service.ReporteDesempenoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/reportes")
public class ReporteDesempenoController {

    private final ReporteDesempenoServicio reporteDesempenoServicio;
    private final EmpleadoServicio empleadoServicio;

    public ReporteDesempenoController(ReporteDesempenoServicio reporteDesempenoServicio, EmpleadoServicio empleadoServicio) {
        this.reporteDesempenoServicio = reporteDesempenoServicio;
        this.empleadoServicio = empleadoServicio;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("reportes", reporteDesempenoServicio.listar());
        model.addAttribute("vista","reportes/lista");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model){
        model.addAttribute("empleados", empleadoServicio.listarEmpleados());
        model.addAttribute("vista","reportes/formulario-reporteDesempeno");
        model.addAttribute("fragmento","contenido");
        return "layout";
    }

    @PostMapping("/nuevo")
    public String guardar(
            @RequestParam int empleadoId,
            @RequestParam String observaciones,
            @RequestParam double asistencia,
            @RequestParam double cumplimiento,
            @RequestParam double calidad

    ){
        var emp = empleadoServicio.buscarPorId(empleadoId).orElseThrow();

        ReporteDesempeno r = new ReporteDesempeno(
                0, emp, LocalDate.now(),
                observaciones, cumplimiento, calidad, asistencia
        );

        reporteDesempenoServicio.agregar(r);

        return "redirect:/reportes";
    }

    @GetMapping("/exportar/csv")
    public ResponseEntity<byte[]> csv(){
        return ResponseEntity.ok()
                .header("Content-Disposition","attachment; filename=reportes.csv")
                .body(reporteDesempenoServicio.exportarCSV());
    }

    @GetMapping("/exportar/excel")
    public ResponseEntity<byte[]> excel(){
        return ResponseEntity.ok()
                .header("Content-Disposition","attachment; filename=reportes.xlsx")
                .body(reporteDesempenoServicio.exportarExcel());
    }

    @GetMapping("/exportar/pdf")
    public ResponseEntity<byte[]> pdf(){
        return ResponseEntity.ok()
                .header("Content-Disposition","attachment; filename=reportes.pdf")
                .body(reporteDesempenoServicio.exportarPDF());
    }


}
