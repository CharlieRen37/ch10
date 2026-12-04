public class Elevator{
	int floor, topFloor,floorsTravelled;
	
	
	
	
	
	
	public Elevator(int a){
		setTopFloor(a);
		setFloor(1);
		setFloorTravelled(0);
	}
	public boolean goTo(int a){
		if(a>=1&&a<=topFloor&&a!=floor){
			setFloorTravelled(Math.abs(getCurrentFloor()-a)+getFloorsTravelled());
			setFloor(a);
			return true;
		}else{
			return false;
		}
	}
	public void setFloor(int f){
		if(f>=1&&f<=topFloor){
			floor=f;
		}else if(f<1){
			floor=1;
			System.out.println("Elevator hit the bottom");
		}else{
			floor=topFloor;
			System.out.println("Elevator hit the ceiling");
		}
	}
	public void setTopFloor(int t){
		if(t>=1){
			topFloor=t;
		}else{
			topFloor=1;
		}
	}
	public void setFloorTravelled(int ft){
		if(ft>=0){
			floorsTravelled=ft;
		}else{
		}
	}
	public int getCurrentFloor(){
		return floor;
	}
	public int getFloorsTravelled(){
		return floorsTravelled;
	}
	public String toString(){
		return ("Floor " + floor + " of " + topFloor);
	}
	
	
}
