package autoEx;

import java.util.Random;

public class Data {

	String TheWebSite = "https://automationteststore.com/";

	String[] FirstName = { "Sara", "Asmaa", "Sabeen", "Mohammed" };

	String[] LastName = { "Majdy", "Maha" };

	Random rand = new Random();
	int FNRandom = rand.nextInt(4);
	int LNRandom = rand.nextInt(2);
	int EmailRandom = rand.nextInt(48765);

	String Email = FirstName[FNRandom] + LastName[LNRandom] + EmailRandom + "@gmail.com";
	
	String Address1="Home";

	int CountryRand=rand.nextInt(1,239);
	int StateRand=rand.nextInt(1,4);
	
	String LoginName= FirstName[FNRandom] +LastName[LNRandom]+EmailRandom;
	String Password="PA$$W0RD";

	String ZIP="00000";
	
	String SignUpExpected="YOUR ACCOUNT HAS BEEN CREATED!";
	String Expected=" Your Account Has Been Created!";

}
