public class Curso {
    private String nombre;
    private Materia materia1;
    private Materia materia2;
    private Materia materia3;

    public Curso() {
        this.nombre = "";
        this.materia1 = null;
        this.materia2 = null;
        this.materia3 = null;
    }

    public Curso(String nombre, Materia materia1, Materia materia2, Materia materia3) {
        this.nombre = nombre;
        this.materia1 = materia1;
        this.materia2 = materia2;
        this.materia3 = materia3;
    }

    public Curso(Curso otro) {
        this.nombre = otro.nombre;
        this.materia1 = otro.materia1 != null ? new Materia(otro.materia1) : null;
        this.materia2 = otro.materia2 != null ? new Materia(otro.materia2) : null;
        this.materia3 = otro.materia3 != null ? new Materia(otro.materia3) : null;
    }

    public String getNombre() {
        return nombre;
    }

    public Materia getMateria1() {
        return materia1;
    }

    public Materia getMateria2() {
        return materia2;
    }

    public Materia getMateria3() {
        return materia3;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMateria1(Materia materia1) {
        this.materia1 = materia1;
    }

    public void setMateria2(Materia materia2) {
        this.materia2 = materia2;
    }

    public void setMateria3(Materia materia3) {
        this.materia3 = materia3;
    }

    public int obtenerTotalCreditos() {
        int total = 0;
        if (materia1 != null) total += materia1.getCreditos();
        if (materia2 != null) total += materia2.getCreditos();
        if (materia3 != null) total += materia3.getCreditos();
        return total;
    }

    public void listarMaterias() {
        System.out.println("Materias del curso " + nombre + ":");
        if (materia1 != null) System.out.println("  - " + materia1.getNombre());
        if (materia2 != null) System.out.println("  - " + materia2.getNombre());
        if (materia3 != null) System.out.println("  - " + materia3.getNombre());
    }

    @Override
    public String toString() {
        return "Curso{" +
                "nombre='" + nombre + '\'' +
                ", totalCreditos=" + obtenerTotalCreditos() +
                '}';
    }
}