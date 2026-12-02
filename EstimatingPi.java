public class EstimatingPi {
    public static void main(String[] args) {
		Fraction MILU = new Fraction(355,113);
		final double EPSILON = Math.abs(Math.PI-MILU.toDouble());
		Fraction guess = new Fraction(355,113);
        while (Math.abs(Math.PI-guess.toDouble())>=EPSILON)  {
			if(guess.toDouble()>Math.PI){
				guess.denominator++;
			}else{
				guess.numerator++;
			}
		}
		System.out.println(guess);
		System.out.println(guess.toDouble());
    }
}
