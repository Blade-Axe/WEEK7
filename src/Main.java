public class Main {
    public static void main(String[] args) {
        Date date = new Date(1,2,4);
        System.out.println(date);
        System.out.println(date.toLocalDate());

        System.out.println(date.getYear());
        System.out.println(date.getMonth());
        System.out.println(date.getDay());

        System.out.println(date.getUnformattedYear());
        System.out.println(date.getUnformattedMonth());
        System.out.println(date.getUnformattedDay());

        System.out.println(date.isLeapYear(date.getUnformattedYear()));
    }
}