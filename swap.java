package capg;

public class swap{
	public static void main(String [] args) {
	int slices = 12;
	int people = 4;
	
	slices= people+slices;
	people = slices - people;
	slices = slices - people;
	System.out.println(slices +""+ people);
	}
	}
