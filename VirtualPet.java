public class VirtualPet{
	int hunger,happiness;
	String name;
	public VirtualPet(String a){
		setHunger(5);
		setHappiness(5);
		setName(a);
	}
	public VirtualPet(String a, int h, int ha){
		setName(a);
		setHunger(h);
		setHappiness(ha);
	}
	
	
	
	
	
	public void setHunger(int h){
		if(h<=10&&h>=0){
			hunger=h;
		}else if(h<0){
			hunger=0;
			System.out.println("Pet is full");
		}else{
			hunger=10;
			System.out.println("Pet is starving");
		}
	}
	public void setHappiness(int ha){
		if(ha<=10){
			happiness=ha;
		}else{
			happiness=10;
		}
	}
	public void setName(String n){
		name=n;
	}
	public int getHunger(){
		return hunger;
	}
	public int getHappiness(){
		return happiness;
	}
	public String getName(){
		return name;
	}
	
	public void feed(){
		setHunger(getHunger()-3);
	}
	public void play(){
		setHappiness(getHappiness()+2);
		setHunger(getHunger()+1);
	}
	public boolean isHappy(){
		if(getHappiness()>=7&&getHunger()<=4){
			return true;
		}else{
			return false;
		}
	}
	public String toString(){
		return(getName() + " (hunger " + getHunger() + ", happiness " + getHappiness() + ")");
	}
		
}





