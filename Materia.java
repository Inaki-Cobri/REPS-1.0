public class Materia {
    private String nombre;
    private String clave;
    private int creditos;
    private int horasSemana;

    public Materia() {
        this.nombre="";
        this.clave="";
        this.creditos=0;
        this.horasSemana=0;
    }

    public Materia(String nombre, String clave, int creditos, int horasSemana) {
        this.nombre=nombre;
        this.clave=clave;
        this.creditos=creditos;
        this.horasSemana=horasSemana;
    }

    public Materia(Materia otro) {
        this.nombre= otro.nombre;
        this.clave= otro.clave;
        this.creditos= otro.creditos;
        this.horasSemana= otro.horasSemana;
    }

    public String getNombre() {
        return nombre;
    }

    public String getClave() {
        return clave;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getHorasSemana() {
        return horasSemana;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public void setHorasSemana(int horasSemana) {
        this.horasSemana = horasSemana;
    }

    @Override
    public String toString() {
        return "Materia{" + "nombre='" + '\'' + nombre + ", clave='" + clave + '\'' + ", creditos=" + creditos + ", horasSemana=" + horasSemana + '}';
    }
}
