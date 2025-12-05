import models.Ciseaux;
import models.Crayon;
import models.Gomme;

public final class app {
    public static void main(String[] args) {

        Crayon bluePen = new Crayon.Builder()
            .colour("metalblue")
            .brand("Pencel")
            .yearManufacturing(2024)
            .hasAstopper(true)
            .build();

        Crayon redPen = new Crayon.Builder()
                .colour("indianred")
                .brand("Bic")
                .build();

        System.out.println(bluePen + "\n" + redPen);

        redPen.write();
        bluePen.write();

        Gomme gomme = new Gomme.Builder();
        System.out.println(gomme.toString());

        Ciseaux ciseaux = new Ciseaux();
        System.out.println(ciseaux);

        Object obj = new Object();
        System.out.println(obj.getClass());
    }
}
