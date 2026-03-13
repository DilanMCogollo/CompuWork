//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public static void main(String[] args) {

    List<Empleado> empleados = new ArrayList<>();
    try {
        EmpleadoPermanente empleado1 = new EmpleadoPermanente(1, "Xavi", "Alonso", "90049823", 5000000, Cargo.MID, LocalDate.now());
        EmpleadoPermanente empleado2 = new EmpleadoPermanente(2, "Yulieth", "Galeano", "100234909", 2500000, Cargo.JUNIOR, LocalDate.of(2025, 2, 1));
        EmpleadoPermanente empleado3 = new EmpleadoPermanente(3, "Gustave", "Maelle", "33333333", 333333, Cargo.SENIOR, LocalDate.of(2025, 4, 24));

        EmpleadoTemporal empleado4 = new EmpleadoTemporal(4, "Lucian", "Ramirez", "1103311289", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 7, 7), 20000, 25);
        EmpleadoTemporal empleado5 = new EmpleadoTemporal(5, "Alison", "Martinez", "93801293", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 3), 10000, 12);
        EmpleadoTemporal empleado6 = new EmpleadoTemporal(6, "Isabel", "Cogollo", "213874982", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 12), 90000, 25);

        empleados.add(empleado1);
        empleados.add(empleado2);
        empleados.add(empleado3);
        empleados.add(empleado4);
        empleados.add(empleado5);
        empleados.add(empleado6);

    } catch (Exception e) {
        System.out.println("Ocurrio un error creando el empleado, el error relacionado es el siguiente: " + e);
    }


    for (Empleado empl : empleados) {
        System.out.println("El empleado: " + empl.getNombre() + " devenga un salario de: " + empl.calcularSalario());
    }
    Departamento departamentoAdministrativo = null;
    Departamento departamentoVentas=null;
    Departamento departamentoIngenieria=null;
    try {
        departamentoIngenieria = new Departamento(1, "Ingenieria", "Departamento encargado de la gestión del software de la empresa");
        departamentoVentas = new Departamento(2, "Ventas", "Departamento de todo el equipo de ventas");
        departamentoAdministrativo = new Departamento(3, "Administrativo", "Departamento encargado de la administración de la empresa");

        departamentoIngenieria.asociarEmpleado(empleados.get(0));
        departamentoIngenieria.asociarEmpleado(empleados.get(1));
        departamentoVentas.asociarEmpleado(empleados.get(2));
        departamentoVentas.asociarEmpleado(empleados.get(3));
        departamentoVentas.asociarEmpleado(empleados.get(4));
        departamentoAdministrativo.asociarEmpleado(empleados.get(5));

    } catch (Exception e) {
        System.out.println("Ha ocurrido un error creando los departamentos: " + e);
    }

    try{
        System.out.println("Los empleados del departamento de "+departamentoAdministrativo.getNombre()+": son los siguientes: ");
        for(Empleado empl:departamentoAdministrativo.ListarEmpleados()){
            System.out.println(empl.getNombre());
        }
        System.out.println("Los empleados del departamento de "+departamentoVentas.getNombre()+": son los siguientes: ");
        for(Empleado empl:departamentoVentas.ListarEmpleados()){
            System.out.println(empl.getNombre());
        }
        System.out.println("Los empleados del departamento de "+departamentoIngenieria.getNombre()+": son los siguientes: ");
        for(Empleado empl:departamentoIngenieria.ListarEmpleados()){
            System.out.println(empl.getNombre());
        }

    }catch (Exception e){
        System.out.println("Ocurrio un error al listar los empleados");
    }

    ReporteDesempeno reporteEmpleado1=new ReporteDesempeno(1,empleados.get(0),LocalDate.now(),"Primer reporte",80,90,80);
    reporteEmpleado1.exportarReporte(1);

}


