package New_7;

public class new_7 {

	public static void main(String[] args) {
		/*
		 Bir kuruyemisci toptancidan;
		 
		 12 kilo leblebi, kilosu 3.5
		 25 kilo findik, kilosu 15.7
		 40 kilo badem, kilosu 22 TL' den almistir.
		 
		 Bu urunleri satarken;
		 
		 leblebinin kilosunun %50 fazlasi
		 findikin kilosunun %40 fazlasi
		 bademin kilosunun %60 fazlasindan satmistir.
		 
		 Kuruyemisci o gunku kazandigi para ile kirasini odemek istiyor.
		 kira: 500 TL
		 Kazandigi para 500 TL' den az ise odeyemesin oteki turlu odesin.
		 
		 leblebi 6 kilo, findik 10 kilo, badem 24 kilo satmistir.
		 */
		
		float leblebi = 3.5f, findik = 15.7f, badem = 22f, maliyet;
		maliyet = leblebi*12 + findik*25 + badem*40;
		
		double gelir = ((leblebi + leblebi*0.5)*6) + ((findik + findik*0.4)*10) + ((badem + badem*0.6)*24);
		double kar = gelir - maliyet;
		
		System.out.println("It cost you " + maliyet + " TL.");
		System.out.println("Your income is " + gelir + " TL. And your total earnings is " + kar + " TL.");
		
		if (kar == 500)
		{
			System.out.println("You barely payed the rent.");
		}
		else if (kar > 500)
		{
			double netkar = kar - 500;
			System.out.println("You payed the rent easily also you have " + netkar + " TL more.");
		}
		else if (kar < 500)
		{
			System.out.println("You couldn't payed the rent. You should work harder.");
		}
		
		
	}

}
