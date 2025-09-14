public class BillionaireBuilder {
    private String name;
    private String sureName;
    private int age;
    private double netWorth;
    private String country;
    private String industry;
    private int rank;

    public BillionaireBuilder setName(String name) {this.name = name;return this;}
    public BillionaireBuilder setSureName(String sureName) {this.sureName = sureName;return this;}
    public BillionaireBuilder setAge(int age) {this.age = age;return this;}
    public BillionaireBuilder setNetWorth(double netWorth) {this.netWorth = netWorth;return this;}
    public BillionaireBuilder setCountry(String country) {this.country = country;return this;}
    public BillionaireBuilder setIndustry(String industry) {this.industry = industry;return this;}
    public BillionaireBuilder setRank(int rank) {this.rank = rank;return this;}

    public Billionaire build() {
        if (name == null || sureName == null) {
            throw new IllegalStateException("Name and SureName must be provided");
        }
        return new Billionaire(name, sureName, age, netWorth, country, industry, rank);
    }
}
