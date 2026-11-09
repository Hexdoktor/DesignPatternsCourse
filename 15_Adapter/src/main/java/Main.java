public class Main {
    public static void main(String[] args){

        NewDateInterface date = new CalendarToNewDateAdapter();

        date.setDay(10);
        date.setMonth(11);
        date.setYear(2026);

        System.out.println(
                "Original Date: "
                    + date.getDay()
                    + "."
                    + date.getMonth()
                    + "."
                    + date.getYear()
        );

        date.advanceDays(25);

        System.out.println(
                "After advancing 25 days: "
                    + date.getDay()
                    + "."
                    + date.getMonth()
                    + "."
                    + date.getYear()
        );

        date.advanceDays(60);

        System.out.println(
                "After advancing 60 more days: "
                    + date.getDay()
                    + "."
                    + date.getMonth()
                    + "."
                    + date.getYear()
        );
    }
}
