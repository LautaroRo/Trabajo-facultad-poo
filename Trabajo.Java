import java.time.LocalDateTime;

class Persona {
    private String nombre;
    private String apellido;
    private String email;
    private int telefono;
    private String sexo;
    private int dni;
    private byte edad;

    public Persona(String nombre, String apellido, String email,int telefono, String sexo, int dni, byte edad ){
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.sexo = sexo;
        this.dni = dni;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmail() { return email; }
    public int getTelefono() { return telefono; }
    public String getSexo() { return sexo; }
    public int getDni() { return dni; }
    public byte getEdad() { return edad; }
}

class Medico {
    private String nombre;
    private String apellido;
    private String especialidad;
    private String disponibilidad;

    public Medico(String nombre, String apellido, String especialidad, String disponibilidad){
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.disponibilidad = disponibilidad;
    }

    public String getNombreMedico() { return nombre; }
    public String getApellidoMedico() { return apellido; }
    public String getEspecialidadMedico() { return especialidad; }
    public String getDisponibilidadMedico() { return disponibilidad; }
}

class Turno {
    private String paciente;
    private String medico;
    private LocalDateTime horarioDeInicio;

    public Turno(String paciente, String medico, LocalDateTime horarioDeInicio){
        this.paciente = paciente;
        this.medico = medico;
        this.horarioDeInicio = horarioDeInicio;
    }

    public String getPaciente() { return paciente; }
    public String getMedico() { return medico; }
    public LocalDateTime getHorarioDeInicio() { return horarioDeInicio; }
}

public class Trabajo {
    public static void main(String[] args) {
        Persona paciente1 = new Persona("Lautaro", "Rodriguez", "lautaro@mail.com", 351234567, "Masculino", 12345678, (byte) 30);
        System.out.println("Nombre: " + paciente1.getNombre());
        System.out.println("Apellido: " + paciente1.getApellido());
        System.out.println("Email: " + paciente1.getEmail());
        System.out.println("Teléfono: " + paciente1.getTelefono());
        System.out.println("Sexo: " + paciente1.getSexo());
        System.out.println("DNI: " + paciente1.getDni());
        System.out.println("Edad: " + paciente1.getEdad());

        Medico medico1 = new Medico("Julian", "Lopez", "Cardiologo", "Lunes Miercoles Viernes");
        System.out.println("Nombre: " + medico1.getNombreMedico());
        System.out.println("Apellido: " + medico1.getApellidoMedico());
        System.out.println("Especialidad: " + medico1.getEspecialidadMedico());
        System.out.println("Disponibilidad: " + medico1.getDisponibilidadMedico());

        LocalDateTime turnoPaciente = LocalDateTime.of(2025, 8, 12, 9, 30);

        Turno turno1 = new Turno(paciente1.getNombre(), medico1.getNombreMedico(), turnoPaciente);
        System.out.println("Paciente: " + turno1.getPaciente());
        System.out.println("Medico: " + turno1.getMedico());
        System.out.println("Horario: " + turno1.getHorarioDeInicio());
    }
}