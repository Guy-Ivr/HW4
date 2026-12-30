package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {
    private String name;
    private int age;
    private int yearsInService;

    public myAbstractCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CrewMember) {
            CrewMember other = (CrewMember) obj;
            return this.name.equals(other.getName());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}