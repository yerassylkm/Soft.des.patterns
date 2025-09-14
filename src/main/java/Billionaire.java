public class Billionaire {
    private String name;
    private String sureName;
    private int age;
    private double netWorth;
    private String country;
    private String industry;
    private int rank;

    public Billionaire(String name, String sureName, int age, double netWorth,
                       String country, String industry, int rank) {
        this.name = name;
        this.sureName = sureName;
        this.age = age;
        this.netWorth = netWorth;
        this.country = country;
        this.industry = industry;
        this.rank = rank;
    }

    public void printInfo() {
        System.out.println("Billionaire: " + name + " " + sureName + ", Age: " + age +
                ", NetWorth: " + netWorth + ", Country: " + country + ", Industry: " + industry + ", Rank: " + rank);
    }
}
