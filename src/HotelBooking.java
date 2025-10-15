import java.util.Scanner;

public class HotelBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите название отеля: ");
        String hotel_name= sc.nextLine();
        Hotel hotel = new Hotel(hotel_name, 100);

        System.out.print("Введите номер комнаты: ");
        int room_number= sc.nextInt();
        Room room = new Room(room_number, 2);

        Reservation reservation = new Reservation(hotel, room);

        System.out.println(reservation.getInfo());
    }
}

