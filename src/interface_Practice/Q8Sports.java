package interface_Practice;
//8. Write a Java program to create an interface Playable with a method play() that takes no arguments 
//and returns void. Create three classes Football, Volleyball, and Basketball that implement 
//the Playable interface and override the play() method to play the respective sports.

interface Playable{
	void play();
}

class Football implements Playable{

	@Override
	public void play() {
		System.out.println("Football is Amazing");
		
	}
	
}

class Volleyball implements Playable{

	@Override
	public void play() {

		System.out.println("VolleyBall is Amazing");
		
	}
	
}

class Basketball implements Playable{

	@Override
	public void play() {
		System.out.println("Basketball is Amazing");

		
	}
	 
}

public class Q8Sports {
	public static void main(String[] args) {
		Playable[] sports = { 
				new Football(),
				new Volleyball(),
				new Basketball()
				
		};
		
		for(Playable s: sports) {
			s.play();
		}
		
		
	}
}
