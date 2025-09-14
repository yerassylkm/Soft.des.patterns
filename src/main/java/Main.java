public class Main {
    public static void main(String[] args) {
        Billionaire elonMusk = new BillionaireBuilder()
                .setName("Elon")
                .setSureName("Musk")
                .setAge(52)
                .setNetWorth(219_000_000_000.0)
                .setCountry("USA")
                .setIndustry("Technology")
                .setRank(1)
                .build();

        Billionaire jeffBezos = new BillionaireBuilder()
                .setName("Jefff")
                .setSureName("Bezos")
                .setAge(59)
                .setNetWorth(171_000_000_000.0)
                .setCountry("USA")
                .setIndustry("E-commerce")
                .setRank(2)
                .build();

        elonMusk.printInfo();
        jeffBezos.printInfo();
    }
}
