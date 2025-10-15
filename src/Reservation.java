class Reservation {
    private Hotel hotel;
    private Room room;

    public Reservation(Hotel hotel, Room room) {
        this.hotel = hotel;
        this.room = room;
    }

    public String getInfo() {
        return "Забронирован номер #" + room.getNumber() + " в отеле " + hotel.getName();
    }
}

