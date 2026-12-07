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
	public Duration add(Duration o){
		Duration a=new Duration(0,0,0);
		a.setSecond(getSecond()+o.getSecond());
		a.setMinute(getMinute()+o.getMinute()+a.getMinute());
		a.setHour(getHour()+o.getHour()+a.getHour());
		return (a);
	}
	public void increment(int secs){
		int t=getTotalSeconds()+secs;
		setMinute(0);
		setHour(0);
		setSecond(t);
	}
	public boolean equals(Duration other){
		if(getTotalSeconds()==other.getTotalSeconds()){
			return true;
		}else{
			return false;
		}
	}
	public String toString(){
		if(getMinute()<10&&getSecond()<10){
			return (getHour()+":"+"0"+getMinute()+":"+"0"+getSecond());
		}else if(getMinute()>=10&&getSecond()>=10){
			return (getHour()+":"+getMinute()+":"+getSecond());
		}else if(getMinute()>=10&&getSecond()<10){
			return (getHour()+":"+getMinute()+":"+"0"+getSecond());
		}else{
			return (getHour()+":"+"0"+getMinute()+":"+getSecond());
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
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
