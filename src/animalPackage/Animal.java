package animalPackage;

public abstract class Animal {
	private String name;
	private int age;
	private int animalID;
	
	
	public Animal(String name,int age,int animalID){
		this.name = name;
		this.age = age;
		this.animalID = animalID;
	}
	public void eat() {
		System.out.println("Animal can eat.");
	}
	public abstract void makeSound();
	public abstract void getCareInstructions();
	
	public String getName() {
		return name;
	}
	
	public  int getAge() {
		return age;
	}
	public int getAnimalID() {
		
		return animalID;
	}
	public void setName(String name) {
		this.name = name ;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
}
