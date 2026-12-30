package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private List<Weapon> weapons;
    
    myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    @Override
    public int getFirePower() {
        return super.getFirePower() + weapons.stream().mapToInt(Weapon::getFirePower).sum();
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }
    
    protected int getWeaponsAnnualMaintenanceCost() {
        return weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
    }

    protected int calculateMaintenanceCost(int baseCost, int engineCostFactor, int costPerPerson){
        return baseCost + getWeaponsAnnualMaintenanceCost() + (int)(engineCostFactor * getMaximalSpeed()) + costPerPerson * getCrewMembers().size();
    }

    @Override
    public String toString(){
        return super.toString()
        + "\n\tWeaponArray=" + getWeapon().toString();
    }
}