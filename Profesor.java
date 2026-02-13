public class Profesor {
    private String nombre;
    private String numeroNomina;
    private double sueldoPorHora;
    private Materia materia;

    public Profesor() {
        this.nombre = "";
        this.numeroNomina = "";
        this.sueldoPorHora = 0.0;
        this.materia = null;
    }

    public Profesor(String nombre, String numeroNomina, double sueldoPorHora) {
        this.nombre = nombre;
        this.numeroNomina = numeroNomina;
        this.sueldoPorHora = sueldoPorHora;
        this.materia = null;
    }

    public Profesor(String nombre, String numeroNomina, double sueldoPorHora, Materia materia) {
        this.nombre = nombre;
        this.numeroNomina = numeroNomina;
        this.sueldoPorHora = sueldoPorHora;
        this.materia = materia;
    }

    public Profesor(Profesor otro) {
        this.nombre = otro.nombre;
        this.numeroNomina = otro.numeroNomina;
        this.sueldoPorHora = otro.sueldoPorHora;
        this.materia = otro.materia != null ? new Materia(otro.materia) : null;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumeroNomina() {
        return numeroNomina;
    }

    public double getSueldoPorHora() {
        return sueldoPorHora;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumeroNomina(String numeroNomina) {
        this.numeroNomina = numeroNomina;
    }

    public void setSueldoPorHora(double sueldoPorHora) {
        this.sueldoPorHora = sueldoPorHora;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public double calcularSueldoSemana() {
        if (materia == null) {
            return 0.0;
        }
        return sueldoPorHora * materia.getHorasSemana();
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "nombre='" + nombre + '\'' +
                ", numeroNomina='" + numeroNomina + '\'' +
                ", sueldoPorHora=" + sueldoPorHora +
                ", materia=" + (materia != null ? materia.getNombre() : "Sin asignar") +
                ", sueldoSemana=" + calcularSueldoSemana() +
                '}';
    }
}