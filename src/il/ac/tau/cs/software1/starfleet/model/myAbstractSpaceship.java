package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private static final int BASE_FIRE_POWER = 10;
    private Set<? extends CrewMember> crewMembers;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    public String getName() {
        return name;
    }

    public int getCommissionYear() {
        return commissionYear;
    }

    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    public int getFirePower() {
        return BASE_FIRE_POWER;
    }

    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public abstract int getAnnualMaintenanceCost();
}

