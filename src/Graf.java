import java.util.ArrayList;
import java.util.List;

public class Graf {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();


    public Vrchol pridejVrchol(String nazev) {
        Vrchol v = new Vrchol(nazev);
        vrcholy.add(v);
        return v;
    }
    public void pridejHranu(Vrchol a, Vrchol b) {
        hrany.add(new Hrana(a, b));
    }

    private boolean existujeHrana(Vrchol a, Vrchol b) {
        for (Hrana h : hrany) {
            if ((h.getU() == a && h.getV() == b) || (h.getU() == b && h.getV() == a)) {
                return true;
            }
        }
        return false;
    }


    private List<Vrchol> getSousede(Vrchol v) {
        List<Vrchol> sousede = new ArrayList<>();
        for (Hrana h : hrany) {
            if (h.getU() == v) {
                sousede.add(h.getV());
            } else if (h.getV() == v) {
                sousede.add(h.getU());
            }
        }
        return sousede;
    }

    public boolean jeSouvisly() {
        if (vrcholy.isEmpty()) {
            System.out.println("prazdno debile");
            return false;
        };

        List<Vrchol> musimNavstivitnNvstivit = new ArrayList<>();
        musimNavstivitnNvstivit.add(vrcholy.get(0));

        for (int i = 0; i < musimNavstivitnNvstivit.size(); i++) {
            Vrchol aktualni = musimNavstivitnNvstivit.get(i);

            for (Vrchol soused : getSousede(aktualni)) {
                if (!musimNavstivitnNvstivit.contains(soused)) {
                    musimNavstivitnNvstivit.add(soused);
                }
            }
        }
        return musimNavstivitnNvstivit.size() == vrcholy.size();
    }


    private int getStupen(Vrchol v) {
        return getSousede(v).size();
    }

    public void vypisStupneAMaximum() {
        if (vrcholy.isEmpty()) {
            return;
        }
        Vrchol maxVrchol = vrcholy.get(0);

        System.out.println("stupne:");
        for (Vrchol v : vrcholy) {
            int stupen = getStupen(v);
            System.out.println(v + ": " + stupen);
            if (stupen > getStupen(maxVrchol)) {
                maxVrchol = v;
            }
        }
        System.out.println("nejvic má: " + maxVrchol + " (" + getStupen(maxVrchol) + ")");
    }






















    public void vypisSousedy(Vrchol v) {
        List<Vrchol> sousede = new ArrayList<>();

        for (Hrana i : hrany) {
            if(i.getU() == v ){
                sousede.add(i.getV());
            }else if(i.getV() == v){
                sousede.add(i.getU());
            }
        }
        System.out.println("Sousede: " + sousede);
    }
}