public class Duration{
	int hours,minutes,seconds,totalSeconds;
	
	
	public Duration(int h, int m, int s){
		setSecond(s);
		setMinute(m+minutes);
		setHour(h+hours);
	}
	public Duration(int t){
		setTotalSeconds(t);
		setSecond(t);
		setMinute(minutes);
		setHour(hours);
	}
	//public Duration add(Duration o){
		//get
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void setHour(int h){
		if(h>=0){
			hours=h;
		}else{
			hours=0;
		}
	}
	public void setMinute(int m){
		if(m<=59&&m>=0){
			minutes=m;
		}else if(m>59){
			minutes=m%60;
			setHour(hours+m/60);
		}else{
			minutes=0;
		}
	}
	public void setSecond(int s){
		if(s<=59&&s>=0){
			seconds=s;
		}else if(s>59){
			seconds=s%60;
			setMinute(minutes+s/60);
		}else{
			seconds=0;
		}
	}		
	public void setTotalSeconds(int ts){
		totalSeconds=ts;
	}
	public int getHour(){
		return hours;
	}
	public int getMinute(){
		return minutes;
	}
	public int getSecond(){
		return seconds;
	}	
	public int getTotalSeconds(){
		return (hours*3600+minutes*60+seconds);
	}
	
	
	
	
	
	
	
}
