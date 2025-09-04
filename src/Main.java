import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        List<Deskovka> deskovky = new ArrayList<>();
        int cislo = 0;
        System.out.println("Vitej v menu.");
        System.out.println("Vyber si akci kterou chces provast?");
        while(cislo == 0) {
            System.out.println("1) Vypis seznamu deskovych her.");
            System.out.println("2) Vyhledavani deskovych her podle jmena.");
            System.out.println("3) Vyhledavani deskovych her podle ceny.");
            System.out.println("4) Vypsani a serazeni seznamu deskovek podle ceny.");
            System.out.println("5) Pridani deskove hry.");
            System.out.println("6) Odstraneni deskove hry.");
            System.out.println("7) Ukonceni programu.");
            int vyber = sc.nextInt();
            switch(vyber) {
                case 1:
                    for(int i = 0; i <= deskovky.size(); i++) {
                        System.out.println((i+1)+")"+deskovky.get(i));
                    }
                    break;
                case 2:
                    System.out.println("Jakou deskovku, podle jmena, chcete najit?");
                    String name = sc.nextLine();
                    for(int i = 0; i <= deskovky.size(); i++) {
                        if (deskovky.get(i).getJmeno().equals(name)) {
                            System.out.println((i+1)+")"+deskovky.get(i));
                        }else{
                            System.out.println("Deskovka se nenasla.");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Jakou deskovku, podle ceny, chcete najit?");
                    int price = sc.nextInt();
                    sc.nextLine();
                    for(int i = 0; i <= deskovky.size(); i++) {
                        if (deskovky.get(i).getCena() == price) {
                            System.out.println((i+1)+")"+deskovky.get(i).toString());
                        }else{
                            System.out.println("Deskovka se nenasla.");
                        }
                    }
                    break;
                case 4:
                    deskovky.sort(Comparator.comparingInt(d -> d.getCena()));
                    for(int i = 0; i <= deskovky.size(); i++) {
                        System.out.println((i+1)+")"+deskovky.get(i).toString());
                    }
                    break;
                case 5:
                    Deskovka deskovka = new Deskovka();
                    deskovky.add(deskovka);
                    break;
                case 6:
                    System.out.println("Napis index deskovky kterou chcete odstranit. (0-nekonecno)");
                    int i = sc.nextInt();
                    sc.nextLine();
                    deskovky.remove(i);
                    break;
                case 7:
                    cislo = 1;
                    break;
            }
        }
    }
}