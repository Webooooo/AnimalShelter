package animalPackage;

public class Cat extends Animal implements Adoptable {
	boolean adopt;
	public Cat(String name,int age,int animalID){
		super( name, age,animalID);
	}
	public void makeSound() {
		System.out.println("Cat can meow");
	}
	public void getCareInstructions() {
		System.out.println("Give Cat its treats");
	}
	@Override
	public void eat() {
		System.out.println("The cat can eat.");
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
