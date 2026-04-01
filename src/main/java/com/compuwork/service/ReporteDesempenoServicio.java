package com.compuwork.service;

import com.compuwork.models.ReporteDesempeno;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReporteDesempenoServicio {
    private final List<ReporteDesempeno> reportesDesempeno = new ArrayList<>();

    public List<ReporteDesempeno> listar(){
        return reportesDesempeno;
    }

    public void agregar(ReporteDesempeno reporte){
        reportesDesempeno.add(new ReporteDesempeno(
                reportesDesempeno.size()+1,
                reporte.getEmpleado(),
                reporte.getFechaReporte(),
                reporte.getObservaciones(),
                reporte.getPuntajeAsistencia(),
                reporte.getPuntajeCumplimiento(),
                reporte.getPuntajeCalidad()
        ));
    }

    public byte[] exportarCSV(){
        try(ByteArrayOutputStream out = new ByteArrayOutputStream()){

            String header="Empleado,Fecha,Puntaje,Nivel,Observaciones\n";
            out.write(header.getBytes());

            for(var rep:reportesDesempeno){
                String linea=
                        rep.getEmpleado().getNombre()+","+rep.getFechaReporte()+","+rep.calcularPorcentaje()+","
                        +rep.clasificarNivel()+","+rep.getObservaciones()+"\n";
                out.write(linea.getBytes());
            }
            return out.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] exportarExcel(){
        try(Workbook workbook = new XSSFWorkbook()){
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            Sheet sheet = workbook.createSheet("Reportes");

            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            CellStyle dateStyle = workbook.createCellStyle();
            CreationHelper createHelper = workbook.getCreationHelper();
            dateStyle.setDataFormat(
                    createHelper.createDataFormat().getFormat("dd/MM/yyyy")
            );

            Row header = sheet.createRow(0);

            String[] columnas = {
                    "Empleado",
                    "Fecha de Reporte",
                    "Puntaje",
                    "Nivel",
                    "Observaciones"
            };

            for(int i = 0; i < columnas.length; i++){
                Cell cell = header.createCell(i);
                cell.setCellValue(columnas[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIdx = 1;
            for(var rep : reportesDesempeno){
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(rep.getEmpleado().getNombre());
                Cell dateCell = row.createCell(1);
                dateCell.setCellValue(java.sql.Date.valueOf(rep.getFechaReporte()));
                dateCell.setCellStyle(dateStyle);

                row.createCell(2).setCellValue(rep.calcularPorcentaje());
                row.createCell(3).setCellValue(rep.clasificarNivel());
                row.createCell(4).setCellValue(rep.getObservaciones());
            }

            for(int i = 0; i < columnas.length; i++){
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public byte[] exportarPDF(){
        try(ByteArrayOutputStream out = new ByteArrayOutputStream()){

            PdfWriter writer =new PdfWriter(out);
            com.itextpdf.kernel.pdf.PdfDocument pdf=new com.itextpdf.kernel.pdf.PdfDocument(writer);

            Document document=new Document(pdf);

            document.add(new Paragraph("Reporte de Desempeño\n\n"));
            for(var rep:reportesDesempeno){
                String texto="Empleado: "+rep.getEmpleado().getNombre()+
                        " | Puntaje: "+rep.calcularPorcentaje()+
                        " | Nivel: "+rep.clasificarNivel();
                document.add(new Paragraph(texto));
            }
            document.close();
            return out.toByteArray();
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
