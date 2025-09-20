import java.util.*;
class BillPrint{
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);

        System.out.println("====================================================================================");
        System.out.println("  __          __  _                              _          _ __  __            _");
        System.out.println("  \\ \\        / / | |                            | |        (_)  \\/  |          | |");
        System.out.println("   \\ \\  /\\  / /__| | ____ ____  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
        System.out.println("    \\ \\/  \\/ / _ \\ |/  __/  _ \\| '_ ` _ \\ / _ \\ | __/ _ \\  | | |\\/| |/ _' | '__| __|");
        System.out.println("     \\  /\\  /   _/ |  (_|  (_) | | | | | |  __/ | || (_) | | | |  | | (_| | |  | |_");
        System.out.println("      \\/  \\/ \\___|_|\\____\\____/|_| |_|_|_|\\___|  \\__\\___/  |_|_|  |_|\\__,_|_|   \\__|");
        System.out.println("\n=====================================================================================");

        System.out.print("\nEnter Customer Phone Number - ");
        String phoneNumber = input.nextLine();
        System.out.print("\nEnter Customer Name         - ");
        String customerName = input.nextLine();
        System.out.println("\n=====================================================================================");
        
        double BasmathiUnitPrice = 250.00;
        double DhalUnitPrice     = 180.00;
        double SugarUnitPrice    = 150.00;
        double HighlandUnitPrice = 1200.00;
        double YogurtUnitPrice   = 50.00;
        double FlourUnitPrice    = 120.00;
        double SoapUnitPrice     = 160.00; 

        System.out.print("\nEnter Basmathi Qty(Kg) - ");
        int Basmathi_Qty = input.nextInt();
        System.out.print("\nEnter Dhal Qty(Kg)     - ");
        int Dhal_Qty = input.nextInt();
        System.out.print("\nEnter Sugar Qty(Kg)    - ");
        int Sugar_Qty = input.nextInt();
        System.out.print("\nEnter Highland Qty     - ");
        int Highland_Qty = input.nextInt();
        System.out.print("\nEnter Yogurt Qty       - ");
        int Yogurt_Qty = input.nextInt();
        System.out.print("\nEnter Flour Qty(Kg)    - ");
        int Flour_Qty = input.nextInt();
        System.out.print("\nEnter Soap Qty         - ");
        int Soap_Qty = input.nextInt();
        System.out.println("\n");
        System.out.println("\n");
        
        double BasmathiPrice = Basmathi_Qty * BasmathiUnitPrice;
        double DhalPrice     = Dhal_Qty * DhalUnitPrice;
        double SugarPrice    = Sugar_Qty * SugarUnitPrice;
        double HighlandPrice = Highland_Qty * HighlandUnitPrice;
        double YogurtPrice   = Yogurt_Qty * YogurtUnitPrice;
        double FlourPrice    = Flour_Qty * FlourUnitPrice;
        double SoapPrice     = Soap_Qty * SoapUnitPrice;

        double Total = BasmathiPrice + DhalPrice + SugarPrice + HighlandPrice + YogurtPrice + FlourPrice + SoapPrice;
        double discount = Total * 0.10;
        double Price = Total - discount;

        System.out.println("+----------------------------------------------------------------------+");
        System.out.println("|               _    __  __          _____  _______                    |");
        System.out.println("|              (_)  |  \\/  |   /\\   |  __  \\__   __|                   |");
        System.out.println("|               _   | \\  / |  /  \\  | |__)  | | |                      |");
        System.out.println("|              | |  | |\\/| | / /\\ \\ |  _   /  | |                      |");
        System.out.println("|              | |  | |  | |/ ____ \\| | \\ \\   | |                      |");
        System.out.println("|              |_|  |_|  |_/_/    \\_\\_|  \\_\\  |_|                      |");
        System.out.println("|                    225,Galle Road,Panadura.                          |");
        System.out.println("|                                                                      |");
        System.out.println("+----------------------------------------------------------------------+");
        System.out.println("|                       # Tel   : 0766315988                           |");
        System.out.println("|                       # Name  : Oshadha                              |");
        System.out.println("+-----------------+-------------+------------------+-------------------+");
        System.out.printf("| %14s  | %-8s | %-16s | %-15s |\n", "", "\tQty", "unit price", "\tPrice");
        System.out.println("+-----------------+-------------+------------------+-------------------+");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Basmathi", Basmathi_Qty, BasmathiUnitPrice, BasmathiPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Dhal", Dhal_Qty, DhalUnitPrice, DhalPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Sugar", Sugar_Qty, SugarUnitPrice, SugarPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Highland", Highland_Qty, HighlandUnitPrice, HighlandPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Yogurt", Yogurt_Qty, YogurtUnitPrice, YogurtPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Flour", Flour_Qty, FlourUnitPrice, FlourPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.printf("| %-14s  | \t%-7d | \t%-9.1f  | \t%-13.1f  |\n", "#Soap", Soap_Qty, SoapUnitPrice, SoapPrice);
        System.out.println("|                 |             |                  |                   |");
        System.out.println("+-----------------+-------------+------------------+-------------------+");
        System.out.printf("| %-29s | %-16s | \t%-15.1f|\n", " ", "Total", Total);
        System.out.println("|                               +------------------+-------------------+");
        System.out.printf("| %-29s | %-16s | \t%-15.1f|\n", " ", "discount(10%)", discount);
        System.out.println("|                               +------------------+-------------------+");
        System.out.printf("| %-29s | %-16s | \t%-15.1f|\n", " ", "Price", Price);
        System.out.println("+-----------------+-------------+------------------+-------------------+");
        
        System.out.print("\n\nEnter Customer Given Amount - ");
        double Cash=input.nextDouble();
        
        double Change=Cash-Price;

        System.out.println("\n+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15.1f|\n", "Net_Amount", Price);        
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15.1f|\n", "Cash", Cash);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15.0f|\n", "Change", Change);
        System.out.println("+--------------------+-----------------+");

        int Change_r =(int)Change;
        
        int r5000=Change_r/5000;
        Change_r%=5000;
        int r2000=Change_r/2000;
        Change_r%=2000;
        int r1000=Change_r/1000;
        Change_r%=1000;
        int r500=Change_r/500;
        Change_r%=500;
        int r100=Change_r/100;
        Change_r%=100;
        int r50=Change_r/50;
        Change_r%=50;
        int r20=Change_r/20;
        Change_r%=20;
        int r10=Change_r/10;
        Change_r%=10;
        int r5=Change_r/5;
        Change_r%=5;
        int r2=Change_r/2;
        Change_r%=2;
        int r1=Change_r/1;
        Change_r%=1;
        
        int no_of_notes=r5000+r2000+r1000+r500+r100+r50+r20;
        int no_of_coins=r10+r5+r2+r1;


        System.out.println("\n+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15s|\n", "Value", "No");        
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.5000", r5000 );
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.2000", r2000);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.1000", r1000);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.500", r500);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.100", r100);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.50", r50);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.20", r20);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.10", r10);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.5", r5);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.2", r2);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "Rs.1", r1);
        System.out.println("+--------------------+-----------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n", "No of Notes", no_of_notes);
        System.out.println("+--------------------------------------+");
        System.out.printf("|\t%-12s |\t%-15d|\n","No of Coins", no_of_coins);
        System.out.println("+--------------------------------------+");
        
        System.out.println("\n\n------------------------------------------------------");
        System.out.println("\tTHANK YOU FOR SHOPPING WITH US");
        System.out.println("------------------------------------------------------");
        
        input.close();
   }
}
