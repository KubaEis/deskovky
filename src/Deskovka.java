import java.util.Scanner;

public class Deskovka {
    static Scanner sc = new Scanner(System.in);
    private String jmeno;
    private int cena;
    public Deskovka() {
        System.out.println("Jak se deskova hra jmenuje?");
        jmeno = sc.nextLine();
        System.out.println("Jakou ma deskova hra cenu?");
        cena = sc.nextInt();
        sc.nextLine();
    }
    public String getJmeno() {
        return jmeno;
    }
    public int getCena() {
        return cena;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return "Jmeno deskovky je "+getJmeno()+" a stoji "+getCena()+"kc.";
    }
}
