import model.entities.Reservation;

import java.sql.SQLOutput;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Room number: ");
        int roomNumber = sc.nextInt();
        System.out.print("Checkin date (dd/MM/yyyy): ");
        Date checkin = sdf.parse(sc.next());
        System.out.print("Checkin date (dd/MM/yyyy): ");
        Date checkout = sdf.parse(sc.next());
        System.out.println();

        if (!checkout.after(checkin)) {
            System.out.println("Error in reservation: Check-out data must be after Check-in data! "
                    );
        }
        else {
            Reservation reservation = new Reservation(roomNumber, checkin, checkout);
            System.out.println("Reservation: " + reservation);

            System.out.println();
            System.out.print("\n Checkin date (dd/MM/yyyy): ");
            checkin = sdf.parse(sc.next());
            System.out.print("Checkin date (dd/MM/yyyy): ");
            checkout = sdf.parse(sc.next());


            Date now = new Date();
            if (checkin.before(now) || checkout.before(now)) {
                System.out.println("Error in reservation: Reservation dates for update must be future dates. ");

            } else if (!checkout.after(checkin)) {
                System.out.println("Error in reservation: Reservation dates for after must be after dates. ");

            }else {
                reservation.updateDates(checkin, checkout);
                System.out.println("Reservation: " + reservation);
            }
        }
        sc.close();
    }
}
