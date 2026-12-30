package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> copy = new ArrayList<>(fleet);
		List<String> result = new ArrayList<>();

		/*comparator according to the instructions */
		Comparator<Spaceship> comparator = new Comparator<Spaceship>() {
			@Override
			public int compare(Spaceship a, Spaceship b){
				if(a.getFirePower() != b.getFirePower()){
					return Integer.compare(b.getFirePower(), a.getFirePower());
				}

				if(a.getCommissionYear() != b.getCommissionYear()){
					return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
				}
				
				return a.getName().compareTo(b.getName());
				
			}
		};

		Collections.sort(copy, comparator);
		for (Spaceship ship : copy){
			result.add(ship.toString());
		}

		return result;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> result = new HashMap<>();
		for (Spaceship ship: fleet){
			String className = ship.getClass().getSimpleName();
			if(result.containsKey(className)){
				result.put(className,result.get(className)+1);
			} else{
				result.put(className,1);
			}
		}
		return result;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int sum = 0;
		for(Spaceship ship: fleet){
			sum+=ship.getAnnualMaintenanceCost();
		}
		return sum;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> result = new HashSet<>();
			for (Spaceship ship: fleet){
				if (ship instanceof myAbstractBattleship){
					myAbstractBattleship battleship = (myAbstractBattleship) ship;
					for(Weapon weapon: battleship.getWeapon()){
						result.add(weapon.getName());
					}
				}
			}
		return result;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer,Spaceship> result = new HashMap<>();
		for (Spaceship ship: fleet){
			Officer best = null;
			for(CrewMember member: ship.getCrewMembers()){
				if (member instanceof Officer){
					Officer officer = (Officer)member;
					if (best == null || officer.getRank().compareTo(best.getRank()) > 0) {
    					best = officer;
					}
				}
			}
			if(best!=null){
				result.put(best, ship);
			}
		}
		return result;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> countMap = new HashMap<>();
		for (Spaceship ship: fleet){
			for(CrewMember member: ship.getCrewMembers()){
				if (member instanceof Officer){
					Officer officer = (Officer)member;
					if (countMap.containsKey(officer.getRank())){
						countMap.put(officer.getRank(), countMap.get(officer.getRank())+1);
					} else{
						countMap.put(officer.getRank(), 1);
					}
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> list = new ArrayList<>(countMap.entrySet());
		/*creating new comparator according to the instructions */
		Comparator<Map.Entry<OfficerRank, Integer>> comparator = new Comparator<Map.Entry<OfficerRank,Integer>>() {
			@Override
			public int compare(Map.Entry<OfficerRank, Integer> a, Map.Entry<OfficerRank, Integer> b){
				if (!a.getValue().equals(b.getValue())){
					return Integer.compare(a.getValue(), b.getValue());
				} 
				return a.getKey().compareTo(b.getKey());
			}
		};

		Collections.sort(list, comparator);
		return list;
	}

}
