public class Main {
    public static void main(String[] args) {
        Graf g = new Graf();

        Vrchol podmokly = g.pridejVrchol("Podmokly");
        Vrchol plzen = g.pridejVrchol("Plzeň");
        Vrchol hradek = g.pridejVrchol("Hrádek");
        Vrchol brasy = g.pridejVrchol("Břasy");
        Vrchol rokycany = g.pridejVrchol("Rokycany");
        Vrchol myto = g.pridejVrchol("Mýto");

        g.pridejHranu(podmokly,plzen);
        g.pridejHranu(plzen,hradek);
        g.pridejHranu(hradek,brasy);
        g.pridejHranu(podmokly,brasy);
        g.pridejHranu(rokycany,myto);

        if (g.jeSouvisly()){
            System.out.println("Je souvisly");
        }else {
            System.out.println("neni souvisly");
        }
        g.vypisStupneAMaximum();

    }
}