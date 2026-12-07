public class osnove_jave {
    public static void main(String[] args) {
        //cijeli
        byte a = 45;
        int b = 124;
        long c = 15412L;
        //decimalni
        float d = 3.14f;
        double e = 3.14;
        //znakovni
        char f = 'a';
        char g = '\u0042';
        //boolean
        boolean h = true;
        boolean i = false;
//        System.out.println(g);

        int baze = 5;
        int algoritmi = 4;
        int praktikum = 3;
        int osnove = 3;

//        int prosjek = (baze + algoritmi + praktikum + osnove)/4;  //3,75 - rezultat: 3
//        double prosjek = (baze + algoritmi + praktikum + osnove)/4;  //3,75 - rezultat: 3.0
        double prosjek = (double) (baze + algoritmi + praktikum + osnove) / 4;  //3,75 - rezultat: 3.75
        System.out.println("Prosjek: " + prosjek);

        System.out.println("Broj PI: " + Math.PI);

        System.out.println("Kvadriranje brojem 2: " + Math.pow(baze, 2));

        System.out.println("Kvadriranje brojem 4: " + Math.pow(baze, 4));

        System.out.println("Korijen : " + Math.sqrt(500));

        System.out.println("Korijen : " + Math.sqrt(b));

        System.out.println("zaokruzivanje "+ Math.round(d) );

    }}