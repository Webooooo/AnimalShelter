package animalPackage;

public class Dog extends Animal implements Adoptable {
	boolean adopt;
	
	public Dog(String name,int age,int animalID){
		super( name, age,animalID);
	}
	
	public void makeSound() {
		System.out.println("Dog can bark");
	}
	public void getCareInstructions() {
		System.out.println("Give Dog its treats");
	}
	@Override
	public void eat() {
		System.out.println("Dog can eat its Bone .");
	}
	
	@Override
	public void adopt() {
	    adopt = true;
	    System.out.println("Animal is adopted.");
	}

	@Override
	public boolean isAvailableForAdoption() {
		return !adopt;
	}
}
