public class Main {
    public static void main(String[] args){
        System.out.println(
                "---- GAMING COMPUTER ----"
        );
        ComputerBuilder gamingBuilder =
                new GamingComputerBuilder();

        ComputerDirector gamingDirector =
                new ComputerDirector(gamingBuilder);

        gamingDirector.constructComputer();

        Computer gamingPC = gamingDirector.getComputer();

        System.out.println(gamingPC);

        System.out.println("\n---- OFFICE COMPUTER ----");

        ComputerBuilder officeBuilder = new OfficeComputerBuilder();

        ComputerDirector officeDirector = new ComputerDirector(officeBuilder);

        officeDirector.constructComputer();

        Computer officePC = officeDirector.getComputer();

        System.out.println(officePC);
    }
}
