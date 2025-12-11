package h1;

public class H1_main {

	public static void main(String[] args) {
		Bruch a = new Bruch(5,3); 
	    Bruch b = new Bruch(15,9);
	    a.shorten();
	    b.shorten();
	    boolean result = a.hasSameValueAs(b);
        System.out.println(result);


	}

}
  class Bruch
{
	int zaehler;
	int nenner;
	public Bruch(int zaehler, int nenner) {
		if (nenner == 0) {
	        System.out.println("Fehler: Nenner darf nicht 0 sein! Nenner wurde auf 1 gesetzt.");
	        this.zaehler = zaehler;
	        this.nenner = 1; }
	    this.zaehler = zaehler;
	    this.nenner = nenner;}
	
	private static int ggT (int x,int y)
	{
	    if(x > y)
	    {
	        for(; y != 0;)
	        {
	            int temp = y;
	            int c = x % y;
	            x = temp;
	            y = c;
	        }
	        return x;
	    }
	    else if (y > x)
	    {
	        for(; x != 0;)
	        {
	            int temp = x;
	            int c = y % x;
	            y = temp;
	            x = c;
	        }
	        return y;
	    }
	    else
	    {
	        
	        return x;  
	    }
	}
	public  void shorten()
	{
		int rest = ggT(zaehler,nenner);
		zaehler=zaehler/rest;
		nenner=nenner/rest;
	}
	public boolean  hasSameValueAs(Bruch b)
	{
		if(this.zaehler * b.nenner == this.nenner * b.zaehler)
		{return true;}
		else
		{return false;}
	}
}
