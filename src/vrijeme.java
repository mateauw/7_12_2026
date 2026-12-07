import java.time.LocalDate;
import java.time.LocalDateTime;

public class vrijeme {
        public static void main(String[] args) {
            //CTRL + SPACE  dovršavanje naziv naredbe koju započinjem pisati
            LocalDateTime  dt = LocalDateTime.now();
            System.out.println("Sat:" + dt.getHour());
            System.out.println("Minuta:" + dt.getMinute());
            System.out.println("Dan:"  + dt.getDayOfMonth () +"-mi" );
            System.out.println("Mjesec:" + dt.getMonth () );
            System.out.println("Trenutna godina:"+ dt.getYear());
            System.out.println("Trenutno vrijeme:"+ dt);
    }
}