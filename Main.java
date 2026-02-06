import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;

class Data {
    static Scanner sc= new Scanner(System.in);
    private static String username = "MiniPay";
    private static String password = "MiniPay@123";
    private static long phoneNo = 9876543210L;
    private static int upipin=1234;
    private static double balance=50000;
    static String bold = "\u001B[1m";
    static String green = "\u001B[32m";
    static String red = "\u001B[31m";
    static String yellow="\u001B[33m";
    static String reset = "\u001B[0m";
    
    void setbalance(double balance){
        this.balance=balance;
    }
    
    double getbalance(){
        return balance;
    }
    
    void setupipin(int upipin){
        this.upipin=upipin;
    }
    
    int getupipin(){
       return upipin; 
    }
    
    void setUserName(String username) {
        this.username = username;
    }

    String getUserName() {
        return username;
    }

    void setPassword(String password) {
        this.password = password;
    }

    String getPassword() {
        return password;
    }

    void setPhoneNo(long phoneNo) {
        this.phoneNo = phoneNo;
    }

    long getPhoneNo() {
        return phoneNo;
    }

    Data(String username, String password) {
        this.username = username;
        this.password = password;
    }

    Data() {
    }
    
    void upireset(){
        System.out.print("\t\t\tPlease Enter your Mobile Number: ");
        long num=sc.nextLong();
        System.out.println();
        
        if(num==getPhoneNo()){
            int OTP = 1000 + (int)(Math.random() * 9000);
            System.out.println();
            System.out.println("\t\t\tYour 4-digit OTP has been sent to your mobile number " + getPhoneNo() + ": " + OTP);
            System.out.println();
            
            System.out.print("\t\t\tEnter OTP: ");
            int enteredOTP = sc.nextInt();
            sc.nextLine();
        
            while(enteredOTP!=OTP){
                System.out.print("\t\t\tIncorrect OTP.\n\t\t\tDo you want to resend OTP? yes/no  ");
                String s=sc.next();
                if(s.equals("yes")){
                    OTP = 1000 + (int)(Math.random() * 9000);
                    System.out.println("\t\t\tYour 4-digit OTP has been sent to your mobile number " + getPhoneNo() + ": " + OTP);
                    System.out.println();
                    System.out.print("\t\t\tEnter OTP: ");
                    enteredOTP = sc.nextInt();
                    sc.nextLine();
                }
                else{
                    Main.main(null);
                    return;
                }
            }
            
            System.out.print("\t\t\tEnter your new Upi Pin: ");
            int upi=sc.nextInt();
            System.out.println();
            setupipin(upi);
            System.out.println("\t\t\tUpi Pin has been Updated.");
            System.out.println();
        }
        else{
            System.out.println("\t\t\tIncorrect Mobile Number.Do you want to try again? yes/no");
            System.out.print("\t\t\t");
            String ss=sc.next();
            if(ss.equals("yes")){
                upireset();
            }
            else{
                return;
            }
            System.out.println();
            
        }
    }
}

class LoginUser {
    Data data = new Data();
    static Scanner sc = new Scanner(System.in);

    void login() {
        System.out.print("\t\t\tEnter your username: ");
        String username = sc.next();
        System.out.println();
        
        System.out.print("\t\t\tEnter your password: ");
        String password = sc.next();
        System.out.println();

        if (username.equals(data.getUserName()) && password.equals(data.getPassword())) {
            System.out.println("\t\t\tLogin successful!");
            System.out.println();
        } else if(!username.equals(data.getUserName()) && !password.equals(data.getPassword())){
            System.out.print("\t\t\tYour username and password is incorrect Press 1 to re-enter your username and password");
            System.out.print("\n\t\t\tPress 2 to reset your username and password or Any key to Exit  ");
            char s=sc.next().charAt(0);
            sc.nextLine();
            if(s=='1')
            {
                login();
                return;
            }
            else if(s=='2')
            {
                System.out.println("\t\t\tTo reset username");
                System.out.println();
                
                System.out.print("\t\t\tAnswer this: 2 + 8 = ?  -> ");
                int a = sc.nextInt();
                sc.nextLine();
                if (a == 10) {
                    System.out.print("\t\t\tEnter your new username: ");
                    String newUser = sc.nextLine();
                    data.setUserName(newUser);
                } else {
                    System.out.println("\t\t\tIncorrect answer. Exiting...");
                    System.out.println();
                }
                
                System.out.println("\t\t\tTo reset password.");
                System.out.println();
                resetPass();
            }
            else
            {
                System.out.println("\t\t\tThank You");
                System.out.println();
            }
        }
        else if (!username.equals(data.getUserName())) {
            System.out.println("\t\t\tYour username is incorrect. Press 1 to re-enter your username.");
            System.out.println();
            System.out.print("\n\t\t\tPress 2 to reset your username.  ");
            char ch = sc.next().charAt(0);
            sc.nextLine();
            if (ch == '1') {
                login();
                return;
            } else if (ch == '2') {
                System.out.print("\t\t\tAnswer this: 2 + 8 = ?  -> ");
                int a = sc.nextInt();
                sc.nextLine();
                if (a == 10) {
                    resetUsername();
                } else {
                    System.out.println("\t\t\tIncorrect answer. Exiting...");
                    System.out.println();
                }
            } else {
                System.out.println("\t\t\tThank you for visiting.");
                System.out.println();
                System.exit(0);
            }
        } else {
            System.out.print("\t\t\tInvalid password. Press 1 to reset your password.  ");
            char ch2 = sc.next().charAt(0);
            sc.nextLine();
            if (ch2 == '1') {
                resetPass();
            } else {
                System.out.println("\t\t\tThank you for visiting.");
                System.out.println();
                System.exit(0);
            }
        }
    }

    void signUp() {
        System.out.println("\t\t\t------------ Sign Up ------------");
        System.out.println();
        
        System.out.print("\t\t\tEnter new username: ");
        String a = sc.next();
        System.out.println();
        
        System.out.print("\t\t\tEnter new password (Must contain Capitals,LowerCases,Numericals): ");
        String b = sc.next();
        System.out.println();
        
        int countA=0;
        int counta=0;
        int countN=0;
        while(true){
            for(int i=0;i<b.length();i++){
                if(b.charAt(i)>='A' && b.charAt(i)<='Z'){
                    countA++;
                }
                else if(b.charAt(i)>='a' && b.charAt(i)<='z'){
                    counta++;
                }
                else if(b.charAt(i)>='0' && b.charAt(i)<='9'){
                    countN++;
                }
            }
            if(countA==0 && counta==0){
                System.out.print("\n\t\t\tPassword must contain Capital and LowerCase Letters.  ");
                System.out.println();
            }
            else if(counta==0 && countN==0){
                System.out.print("\n\t\t\tPassword must contain LowerCase Letters and Numericals.  ");
                System.out.println();
            }
            else if(countN==0 && countA==0){
                System.out.print("\n\t\t\tPassword must contain Capital Letters and Numericals.  ");
                System.out.println();
            }
            else if(countA==0){
                System.out.print("\n\t\t\tPassword must contain Capital Letters.  ");
                System.out.println();
            }
            else if(counta==0){
                System.out.print("\n\t\t\tPassword must contain LowerCase Letters.  ");
                System.out.println();
            }
            else if(countN==0){
                System.out.print("\n\t\t\tPassword must contain Numericals.  ");
                System.out.println();
            }
            else{
                break;
            }
            System.out.print("\n\t\t\tPlease Enter Valid Password.  ");
            //System.out.println();
            b=sc.next();
            countN=0;
            counta=0;
            countA=0;
        }
        
        long ph;
        while (true) {
        System.out.println();
        System.out.print("\t\t\tEnter mobile number : ");
        String phoneStr = sc.next();
        if (phoneStr.length() == 10){
            if(phoneStr.charAt(0) == '6' || phoneStr.charAt(0) == '7' || 
                phoneStr.charAt(0) == '8' || phoneStr.charAt(0) == '9') {
                ph = Long.parseLong(phoneStr);
                break;
            }
            else{
                System.out.println("\t\t\tInvalid mobile number.Number should start with 9,8,7,6 digits.");
            }   
        } else {
        System.out.println("\t\t\tInvalid mobile number. Please enter a 10-digit number.");
        System.out.println();
    }
}


        data = new Data(a, b);
        data.setPhoneNo(ph);
        int OTP = 1000 + (int)(Math.random() * 9000);
        System.out.println("\t\t\tYour 4-digit OTP has been sent to your mobile number " + ph + ": " + OTP);
        System.out.println();
        
        System.out.print("\t\t\tEnter OTP: ");
        int enteredOTP = sc.nextInt();
        sc.nextLine();
        System.out.println();
        
        while(enteredOTP!=OTP){
            System.out.print("\t\t\tIncorrect OTP.\n\t\t\tDo you want to resend OTP? yes/no  ");
            String s=sc.next();
            if(s.equals("yes")){
                OTP = 1000 + (int)(Math.random() * 9000);
                System.out.println("\t\t\tYour 4-digit OTP has been sent to your mobile number " + ph + ": " + OTP);
                System.out.println();
                System.out.print("\t\t\tEnter OTP: ");
                enteredOTP = sc.nextInt();
                sc.nextLine();
                System.out.println();
            }
            else{
                login();
                return;
            }
        }
        
        while (true) {
            System.out.print("\t\t\tEnter new 4-digit upipin: ");
            int pin= sc.nextInt();
            String s2=String.valueOf(pin);
            if (s2.length()==4) { 
                data.setupipin(pin);
                break;
            } else {
                System.out.println("\t\t\tInvalid UPIPIN. Please enter exactly 4 digits.");
                System.out.println();
            }
        }
        
        double amount=10000+(int)(Math.random()*100000);
        data.setbalance(amount);
        
        System.out.println("\t\t\tAccount created successfully.");
        System.out.println();
        
        System.out.println("\t\t\tLogin Successful.");
        System.out.println();
    }

    void resetUsername() {
        System.out.print("\t\t\tEnter your new username: ");
        String newUser = sc.nextLine();
        
        data.setUserName(newUser);
        System.out.println("\t\t\tYour username has been successfully reset.");
        System.out.println();
        
        System.out.print("\t\t\tPress 1 to log in or any other key to exit.  ");
        char ch1 = sc.next().charAt(0);
        sc.nextLine();
        if (ch1 == '1') {
            login();
        } else {
            System.out.println("\t\t\tThank you.");
            System.out.println();
            System.exit(0);
        }
    }

    void resetPass() {
        long ph;
        while (true) {
            System.out.print("\t\t\tEnter your mobile number : ");
            String phoneStr = sc.nextLine();
            if (phoneStr.length()==10) {
                ph = Long.parseLong(phoneStr);
                break;
            } else {
                System.out.println("\t\t\tInvalid mobile number. Please enter exactly 10 digits.");
                System.out.println();
            }
        }

        if (ph == data.getPhoneNo()) {
            int OTP = 1000 + (int)(Math.random() * 9000);
            System.out.println("\t\t\tYour 4-digit OTP has been sent to your mobile number " + ph + ": " + OTP);
            System.out.println();
            
            System.out.print("\t\t\tEnter OTP: ");
            int enteredOTP = sc.nextInt();
            sc.nextLine();
            System.out.println();
            
            if (enteredOTP == OTP) {
                System.out.print("\t\t\tEnter your new password: ");
                String pass = sc.nextLine();
                data.setPassword(pass);
                
                System.out.println("\t\t\tYour password has been successfully updated.");
                System.out.println();
                
                System.out.print("\t\t\tPress 1 to log in. ");
                char b = sc.next().charAt(0);
                if (b == '1') {
                    login();
                } else {
                    System.out.println("\t\t\tThank you.");
                    System.out.println();
                    System.exit(0);
                }
            } else {
                System.out.println("\t\t\tInvalid OTP.Please try again.");
                System.out.println();
                resetPass();
                return;
            }
        } else {
            System.out.println("\t\t\tInvalid phone number.Please try again");
            System.out.println();
            resetPass();
            return;
        }
    }

    public static void main(String[] args) {
        LoginUser obj = new LoginUser();
        System.out.println();
        System.out.println();
        
        System.out.println("\t\t\t+------------+");
        System.out.println("\t\t\t| 1. Sign Up |");
        System.out.println("\t\t\t+------------+");
        System.out.println();
        
        System.out.println("\t\t\t+------------+");
        System.out.println("\t\t\t| 2. Log in  |");
        System.out.println("\t\t\t+------------+");
	    System.out.println();
	    System.out.println("\t\t\t+------------+");
        System.out.println("\t\t\t| 3. To exit |");
        System.out.println("\t\t\t+------------+");
        System.out.println();
        System.out.print("\t\t\t");
        
        int A = sc.nextInt();

        if (A == 1) {
            obj.signUp();
        } else if (A == 2) {
            obj.login();
        } else {
            System.out.println("\t\t\tThank You.");
            System.exit(0);
            System.out.println();
        }
    }
}


///////////////////LoginUser///////////////////////////////

class Checkbalance extends Data {
    public static void main(String []args){
        Checkbalance x=new Checkbalance();
        System.out.print("\t\t\tEnter upi pin: ");
        int upi=sc.nextInt();
        System.out.println();

        if(upi==x.getupipin()){
            for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

            System.out.println("\t\t\tRs."+x.getbalance());
            System.out.println();
            
            System.out.print("\t\t\tPress any key to exit  ");
            char a=sc.next().charAt(0);
            System.out.println();
            Main.display();
        }
        else{
            System.out.println("\t\t\tIncorrect Upi Pin.");
            System.out.println();
            
            System.out.print("\t\t\tDo you want to reset your Upi Pin? yes/no  ");
            String s=sc.next();
            System.out.println();
            
            if(s.equals("yes")){
                x.upireset();
                Checkbalance.main(null);
            }
            else{
                Checkbalance.main(null);
            }
        }
    }
}

/////////////////////////CheckBalance/////////////////////////////////

class Moneytransfer extends Data {
    static Scanner sc = new Scanner(System.in);

    void trans() {
        System.out.print("\t\t\tEnter the amount:  ");
        double n = sc.nextDouble();
        System.out.println();
        
        
        if(n>getbalance()){
            System.out.println(red+bold+"\t\t\tInsufficient Balance"+reset);
            System.out.print("\t\t\tPress any key to exit.");
            char c=sc.next().charAt(0);
            Main.display();
            return;
        }

        if (n<= 0 || n>100000) {
            System.out.println("\t\t\tInvalid amount!");
            System.out.println();
        }
        else {
            System.out.print("\t\t\tEnter upi pin: ");
            int upi=sc.nextInt();
            System.out.println();

            if(upi==getupipin()) {   
                double balance=getbalance();
                balance-=n;
                setbalance(balance);
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);
                System.out.println("\t\t\tTransfer successful.");
                System.out.println();

                System.out.print("\t\t\tDo you want to do another Transaction? yes/no  ");
                String c=sc.next();
                System.out.println();

                if(c.equals("yes")) {
                    Moneytransfer.main(null);
                }
                else {
                    System.out.println("\t\t\tThank you");
                    System.out.println();
                }
                Main.display();
            }
            else{
                System.out.println("\t\t\tIncorrect UPI PIN.");
                System.out.println();

                System.out.print("\t\t\tDo you want to reset Upi Pin? yes/no  ");
                String s=sc.next();
                System.out.println();

                if(s.equals("yes")){
                    upireset();
                    trans();
                }
                else{
                    trans();
                }
            }
        }
    }   

    long getValidPhoneNumber() {
        long ph;
        while (true) {
            System.out.println();
            System.out.print("\t\t\tEnter Receiver Mobile Number: ");
            String phoneStr = sc.next();
            if (phoneStr.length() == 10){
                if(phoneStr.charAt(0) == '6' || phoneStr.charAt(0) == '7' || 
                    phoneStr.charAt(0) == '8' || phoneStr.charAt(0) == '9') {
                    ph = Long.parseLong(phoneStr);
                    return ph;
                }
                else{
                    System.out.println("\t\t\tInvalid mobile number.Number should start with 9,8,7,6 digits.");
                }
            }
            else {
                System.out.println("\t\t\tInvalid mobile number. Please enter a 10-digit number.");
                System.out.println();
            }
        }
        
    }

    public static void main(String[] args) {
        Moneytransfer x=new Moneytransfer();

        
        long receiverNumber = x.getValidPhoneNumber();
        System.out.println();

        if(x.getPhoneNo() == receiverNumber) {
            System.out.println("\t\t\tSorry! You cannot send money within your account.");
            System.out.println();
            System.out.println("\t\t\tPlease try again.");
            System.out.println();
            Moneytransfer.main(null);
        }
        else {
            x.trans();
            System.out.print("\t\t\tPress any key to exit.  ");
            char c=sc.next().charAt(0);
            System.out.println();
            Main.display();
        }
    }
}

////////////////////////////////Money Tranfer/////////////////////////////////


class Movie extends Data
{
    // private int upipin=1234;
    // int getpin(){
    //     return upipin;
    // }
    //double balance =500;
    int totalseats=500;
    int availableseats=((int)(Math.random()*300))+1;
    LocalDate date=LocalDate.now();
    LocalTime start=LocalTime.of(11,15);
    LocalTime end=LocalTime.of(21,0);
    int count=1;
    int gap=195;
    int coupon=1;
    
    void hyd(String a){
        
        System.out.println("			Theatres\n			1.Sudarshan 35MM, RTC Cross Roads\n			2.Devi 70MM, RTC Cross Roads\n			3.Sandhya 70MM, Chikkadpalli\n			4.Viswanath 70MM, Kukatpally\n			5.AMB, Gachibowli");
        System.out.print("\n			Select your Theatre: ");
        int n=sc.nextInt();
        while(n>5){
            System.out.println("			Theatre not found.");
            System.out.print("			Select Available Theatre.");
            n=sc.nextInt();
        }
        if(n==1){
            date(a,"Sudarshan 35MM, RTC Cross Roads");
        }
        else if(n==2){
            date(a,"Devi 70MM, RTC Cross Roads");
        }
        else if(n==3){
            date(a,"Sandhya 70MM, Chikkadpalli");
        }
        else if(n==4){
            date(a,"Viswanath 70MM, Kukatpally");
        }
        else if(n==5){
            date(a,"AMB, Gachibowli");
        }
    }
    
    void mum(String a){
        
        System.out.println("			Theatres\n			1.Regal Cinema, Colaba\n			2.Eros Cinema, Churchgate\n			3.Maratha Mandir,Mumbai Central\n			4.Liberty Cinema, Marine Lines\n			5.INOX,Nariman Point");
        System.out.print("\n			Select your Theatre: ");
        int n=sc.nextInt();
        while(n>5){
            System.out.println("			Theatre not found.");
            System.out.print("			Select Available Theatre.");
            n=sc.nextInt();
        }
        if(n==1){
            date(a,"Regal Cinema, Colaba");
        }
        else if(n==2){
            date(a,"Eros Cinema, Churchgate");
        }
        else if(n==3){
            date(a,"Maratha Mandir,Mumbai Central");
        }
        else if(n==4){
            date(a,"Liberty Cinema, Marine Lines");
        }
        else if(n==5){
            date(a,"INOX,Nariman Point");
        }
    }
    
    void che(String a){
        
        System.out.println("			Theatres\n			1.Sathyam Cinemas, Royapettah\n			2.Devi Theatre, Anna Salai\n			3.Albert Theatre, Egmore\n			4.Udayam Theatre, Ashok Nagar\n			5.Escape Cinemas, Express Avenue Mall");
        System.out.print("\n			Select your Theatre: ");
        int n=sc.nextInt();
        while(n>5){
            System.out.println("			Theatre not found.");
            System.out.print("			Select Available Theatre.");
            n=sc.nextInt();
        }
        if(n==1){
            date(a,"Sathyam Cinemas, Royapettah");
        }
        else if(n==2){
            date(a,"Devi Theatre, Anna Salai");
        }
        else if(n==3){
            date(a,"Albert Theatre, Egmore");
        }
        else if(n==4){
            date(a,"Udayam Theatre, Ashok Nagar");
        }
        else if(n==5){
            date(a,"Escape Cinemas, Express Avenue Mall");
        }
    }
    void koc(String a){
        
        System.out.println("			Theatres\n			1.Cinepolis, Centre Square Mall\n			2.PVR Cinemas, Lulu Mall\n			3.Padma Theatre, MG Road\n			4.Shenoys Theatre, MG Road\n			5.Q Cinemas, Gold Souk Grande Mall");
        System.out.println();
        System.out.print("\n			Select your Theatre: ");
        int n=sc.nextInt();
        while(n>5){
            System.out.println("			Theatre not found.");
            System.out.print("			Select Available Theatre.");
            n=sc.nextInt();
        }
        if(n==1){
            date(a,"Cinepolis, Centre Square Mall");
        }
        else if(n==2){
            date(a,"PVR Cinemas, Lulu Mall");
        }
        else if(n==3){
            date(a,"Padma Theatre, MG Road");
        }
        else if(n==4){
            date(a,"Shenoys Theatre, MG Road");
        }
        else if(n==5){
            date(a,"Q Cinemas, Gold Souk Grande Mall");
        }
    }
    
    void ben(String a){
        System.out.println("			Theatres");
        System.out.println("			1.Urvashi Theatre, Lalbagh Road");
        System.out.println("			2.Rex Theatre, Brigade Road");
        System.out.println("			3.Nartaki Theatre, Majestic");
        System.out.println("			4.Santosh Theatre, Gandhinagar");
        System.out.println("			5.PVR Cinemas, Koramangala");
    
        System.out.print("\n			Select your Theatre: ");
        int n = sc.nextInt();
        while(n > 5){
            System.out.println("			Theatre not found.");
            System.out.print("			Select Available Theatre.");
            n = sc.nextInt();
        }
        if(n==1){
            date(a,"Urvashi Theatre, Lalbagh Road");
        }
        else if(n==2){
            date(a,"Rex Theatre, Brigade Road");
        }
        else if(n==3){
            date(a,"Nartaki Theatre, Majestic");
        }
        else if(n==4){
            date(a,"Santosh Theatre, Gandhinagar");
        }
        else if(n==5){
            date(a,"PVR Cinemas, Koramangala");
        }
    }

    String cinema(){
        System.out.println();
        System.out.println("			Movies\n			1.TheParadise\n			2.Ramayanam\n			3.Toxic\n			4.Avengers:The Doom's Day\n			5.Jana Nayagan\n			Press any other to exit.");
        System.out.println();
        System.out.print("			Select your Movie: ");

        char n=sc.next().charAt(0);
        System.out.println();
        if(n=='1'){
            return "TheParadise";
        }
        else if(n=='2'){
            return "Ramayanam";
        }
        else if(n=='3'){
            return"Toxic";
        }
        else if(n=='4'){
            return"Avengers:The Doom's Day";
        }
        else if(n=='5'){
            return"Jana Nayagan";
        }
        else{
            Main.display();
            return null;
        }
    }

    void date(String a,String b){
        String movie=cinema();
        System.out.print("\n			Select your Date: ");
        LocalDate today = LocalDate.now();
         for (int i = 1; i <= 3; i++) {
            LocalDate d = today.plusDays(i);
            System.out.print("\n			"+i+"."+d+"\n");
        }
	System.out.println();
        System.out.print("\t\t\t");
        int n=sc.nextInt();
        while(n>3){
            System.out.print("			Please select valid date : ");
            n=sc.nextInt();
        }
         for (int i = 1; i <= 3; i++) {
             date = today.plusDays(i);
             if(n==i){
                break;
             }
        }
        System.out.print("\n			Select your Timmings: \n");
        LocalTime time=start;
        while(!time.isAfter(end) && count<=4){
            System.out.println("			"+count+". "+time+"\n");
            time=time.plusMinutes(gap);
            count++;
        }
        
        System.out.println();
        System.out.print("\t\t\t");
        int n2=sc.nextInt();
    while(n2>4){
            System.out.print("			Please select valid timmings: ");
            n2=sc.nextInt();
        }
        time=start;
        count=1;
        while(!time.isAfter(end) && count<n2){
            time=time.plusMinutes(gap);
            count++;
        }
        
            ticketbooking(a,date,time,b,movie);
        
    }
    
    void ticketbooking(String a,LocalDate b,LocalTime c,String d,String e){
        System.out.println("			Total Seats: "+totalseats);
        System.out.println("			Available Seats: "+availableseats);
         String s="yes";
        while(s.equals("yes")){
            System.out.print("			Enter Total Tickets: ");
            int n=Math.abs(sc.nextInt());
            if(n>availableseats){
                System.out.println("			Seats not available.");
                date(a,d);
                return;
            }
            if(n<=6){
                System.out.print("			Do you want to continue to billing: yes/no  ");
                String s2=sc.next();
                if(s2.equals("yes")){
                    billing(n,a,b,c,d,e);
                    return ;
                }
                else{
                    Movie.main(null);
                }
            }
            else{
                System.out.println("			Sorry! A user can book upto 6 tickets only.");
                System.out.print("			Do you want to enter again? yes/no  ");
                s=sc.next();
            }
        }
        Movie.main(null);
    }
    
    void billing(int a,String b,LocalDate c,LocalTime d,String e,String movie){
	System.out.println();
        System.out.println("			"+movie);                                      //movie name
        System.out.println("			"+c+" | "+d);                              //date and time
        System.out.println("			"+e+", "+b);                                      //theatre
        System.out.println("			Total Ticket(s) : "+a);                 //total tickets
        System.out.println("			Ticket(s) price : "+"Rs."+(a*110));       //total bill
        float gst=(a*110)*0.18f;
        System.out.printf("			GST @ 18%%       : Rs.%.2f\n",gst);
        float bill=(a*110)+gst;
        // if(coupon!=0){
        //     System.out.print("Apply Coupon    : ");{
        //         String ss=sc.next();
        //         if(ss.equals("yes")){
        //             float discount=bill*0.10f; 
        //             System.out.printf("Discount Amount : -₹%.2f\n",discount);
        //             bill-=discount;
        //         }
        //     }
        // }
        System.out.printf("			Total Order     : Rs.%.2f\n",bill);
	System.out.println();
        System.out.print("			Do you want to continue to payment? yes/no  ");
        String s3=sc.next();
        if(s3.equals("yes")){
            System.out.print("			Enter UPI PIN : ");
            int pin=sc.nextInt();
		System.out.println();
            if(pin==getupipin()){
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception ee) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

                if(bill<=getbalance()){
                    System.out.println("			Payment Successful.");
                    double balance=getbalance();
                    balance-=bill;
                    setbalance(balance);
                    //System.out.printf("Available balance : ₹%.2f\n",balance);
                    System.out.println(green+bold+"			Booking Confirmed."+reset);
			System.out.println();
			System.out.println(yellow+bold+"			==================== TICKET(S) ==================");
			System.out.println();
                    System.out.println(yellow+bold+"				"+movie);                                  //movie name
                    System.out.println(yellow+bold+"				"+c+" | "+d);                          //date and time
                    System.out.println(yellow+bold+"				"+e+", "+b);                                  //theatre
			        System.out.println(yellow+bold+"				"+a+" Ticket(s)");
			System.out.println();
			System.out.println(yellow+bold+"			================================================"+reset);
		System.out.println();
                    availableseats-=a;
                    System.out.print("			Do you want to book again : yes/no  ");
                    String s4=sc.next();
                    if(s4.equals("yes")){
                        ticketbooking(b,c,d,e,movie);
                    }
                    else{
                        Main.display();
                    }
                    System.out.println();
                    
                }
                else{
                    System.out.println(red+bold+"			Insufficient funds."+reset);
                    System.out.print("\t\t\tPress any key to exit.");
                    char cc=sc.next().charAt(0);
                    Main.display();
                }
            }
            else{
    		    System.out.println("			Incorrect Upi Pin.");
    		    System.out.print("			Do you want to reset your Upi Pin? yes/no  ");
    		    String s=sc.next();
    		    if(s.equals("yes")){
    		        upireset();
    		         billing(a,b,c,d,e,movie);
    		    }
    		    else{
    		        Movie.main(null);
    		    }
            }
        }
        else{
            Movie.main(null);
        }
    }
        
    
    //static Scanner sc=new Scanner(System.in); 
    public static void main(String []args)
    {
        Movie x=new Movie();
        System.out.println("\t\t\tSelect your Location : ");
        System.out.println("\t\t\t1.Hyderabad\n			2.Mumbai\n			3.Chennai\n			4.Kochi\n			5.Bengaluru\n			Press any other key to exit.");
	System.out.println();
	System.out.print("\t\t\t");
        char n=sc.next().charAt(0);
        if(n=='1'){
            x.hyd("Hyderabad");
        }
        else if(n=='2'){
            x.mum("Mumbai");
        }
        else if(n=='3'){
            x.che("Chennai");
        }
        else if(n=='4'){
            x.koc("Kochi");
        }
        else if(n=='5'){
            x.ben("Bengaluru");
        }
        else{
            Main.display();
        }
        
        
        
        
        
        
    }
}

//////////////////////////////////////Movie Bookings/////////////////////////////////////////

class Bus extends Data
{
    static Scanner sc = new Scanner(System.in);
    static int availableseats=((int)(Math.random()*50))+1;
    void bill(String a, String b, int c, LocalDate d, int e) {
        Random x=new Random();
		int hour=x.nextInt(24);
		int minutes=x.nextInt(60);
		LocalTime time=LocalTime.of(hour,minutes);
		System.out.println();
		System.out.println("			Date: " + d);
        System.out.println("			Pickup point: " + a);
        System.out.println("			Drop point: " + b);
        System.out.println("			Arrival Time: "+time);
        System.out.println("			Total tickets: " + c);
        double fare=e*c*900;
        System.out.println("			Total fare: Rs." + fare);
        double gst=fare*0.18;
        System.out.printf("			GST @ 18:Rs.%.2f\n",gst);
        double bill=fare+gst;
        System.out.printf("			Total fare   : Rs.%.2f\n",bill);
        System.out.print("\n			Do you want to continue to the payment? yes/no  ");
        String s=sc.next();
        if(s.equals("yes")){
            System.out.print("			Enter UPI PIN : ");
            int pin=sc.nextInt();
		System.out.println();
            if(pin==getupipin()){
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception ee) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

                if(bill<=getbalance()){
                    System.out.println("			Payment Successful.");
                    double balance=getbalance();
                    balance-=bill;
                    setbalance(balance);
                    //System.out.printf("Available balance : ₹%.2f\n",balance);
                    System.out.println(green+bold+"			Booking Confirmed."+reset);
			System.out.println();
			System.out.println();
		    System.out.println(yellow+bold+"			==================== TICKET ====================");
			System.out.println();
                    System.out.println(yellow+bold+"				Date         : " + d);
                    System.out.println(yellow+bold+"				Pickup point : " + a);
                    System.out.println(yellow+bold+"				Drop point   : " + b);
                    System.out.println(yellow+bold+"				Arrival Time : "+time);
                    System.out.println(yellow+bold+"				Total tickets: " + c);
			System.out.println();
		    System.out.println(yellow+bold+"			================================================="+reset);	
		System.out.println();
                    System.out.print("			Press any key to exit.  ");
                    char cc=sc.next().charAt(0);
                    Main.display();
                    
                }
                else{
                    System.out.println(red+bold+"			Insufficient funds."+reset);
                    System.out.print("\t\t\tPress any key to exit.");
                    char cc=sc.next().charAt(0);
                    Main.display();
                }
            }
            else{
    		    System.out.println("			Incorrect Upi Pin.");
    		    System.out.print("			Do you want to reset your Upi Pin? yes/no  ");
    		    String s1=sc.next();
    		    if(s1.equals("yes")){
    		        upireset();
    		         bill(a,b,c,d,e);
    		    }
    		    else{
    		        bill(a,b,c,d,e);
    		    }
            }
        }
        else{
            Travel.main(null);
        }
        
    }

    String city(int a) {
        switch (a) {
            case 1: return "Hyderabad";
            case 2: return "Bengaluru";
            case 3: return "Chennai";
            case 4: return "Gujarat";
            case 5: return "Delhi";
            default: return "";
        }
    }

    public static void main(String[] args) {
        Bus bus = new Bus();

        System.out.println("			Select starting point:");
	System.out.println();
        System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");
        int n = sc.nextInt();
        while (n > 5 || n < 1) {
            System.out.println("			Invalid option");
            System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

            n = sc.nextInt();
        }

        System.out.println("			Select Destination:");
	System.out.println();
        System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

        int nn = sc.nextInt();
        while (nn == n || nn > 5 || nn < 1) {
            System.out.println("			Invalid option Select valid option ");
		System.out.println();
            System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

            nn = sc.nextInt();
        }

        String s = bus.city(n);
        String d = bus.city(nn);
        int m = Math.abs(n - nn);

        LocalDate today = LocalDate.now();
        System.out.println("			Select your Date: ");
        for (int i = 1; i <= 3; i++) {
            LocalDate date = today.plusDays(i);
            System.out.print("			"+i + "." + date + "\n");
        }
	System.out.println();
	System.out.print("\t\t\t");


        int n2 = sc.nextInt();
        while (n2 > 3 || n2 < 1) {
            System.out.print("			Please select valid date: ");
            n2 = sc.nextInt();
        }

        LocalDate selectedDate = today.plusDays(n2);

        System.out.println("			Total seats    : 50");
        System.out.println("			Available seats: "+availableseats);
        System.out.print("			Enter total tickets:");
        int t = sc.nextInt();
        while (t > 6) {
            System.out.println("			User can only book up to 6 tickets.");
            System.out.print("			Again enter total tickets: ");
            t = sc.nextInt();
        }
        while(t>availableseats){
            System.out.println("\t\t\tLimited seats available.Please try again.");
            System.out.println("\t\t\tAvailable seats  : "+availableseats);
            System.out.print("\t\t\tEnter total tickets: ");
            t=sc.nextInt();
            System.out.println();
        }

        bus.bill(s, d, t, selectedDate, m);
    }
}

class Train extends Data
{ 
    static Scanner sc = new Scanner(System.in);
    static int availableseats=((int)(Math.random()*50))+1;
    void bill(String a, String b, int c, LocalDate d, int e) {
        Random x=new Random();
		int hour=x.nextInt(24);
		int minutes=x.nextInt(60);
		LocalTime time=LocalTime.of(hour,minutes);
		System.out.println();
		System.out.println("			Date         : " + d);
        System.out.println("			Pickup point : " + a);
        System.out.println("			Drop point   : " + b);
        System.out.println("			Arrival Time : "+time);
        System.out.println("			Total tickets: " + c);
        double fare=e*c*600;
        System.out.println("			Total fare   : Rs." + fare);
        double gst=fare*0.18;
        System.out.printf("			GST @ 18         : Rs.%.2f\n",gst);
        double bill=fare+gst;
        System.out.printf("			Total fare       : Rs.%.2f\n",bill);
        System.out.print("			Do you want to continue to the payment? yes/no  ");
        String s=sc.next();
        if(s.equals("yes")){
            System.out.print("			Enter UPI PIN : ");
            int pin=sc.nextInt();
		System.out.println();
            if(pin==getupipin()){
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception ee) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

                if(bill<=getbalance()){
                    System.out.println("			Payment Successful.");
                    double balance=getbalance();
                    balance-=bill;
                    setbalance(balance);
                    //System.out.printf("Available balance : ₹%.2f\n",balance);
                    System.out.println(green+bold+"			Booking Confirmed."+reset);
			System.out.println();
			System.out.println();
		    System.out.println(yellow+bold+"			==================== TICKET ====================");
			System.out.println();
                    System.out.println(yellow+bold+"				Date         : " + d);
                    System.out.println(yellow+bold+"				Pickup point : " + a);
                    System.out.println(yellow+bold+"				Drop point   : " + b);
                    System.out.println(yellow+bold+"				Arrival Time : "+time);
                    System.out.println(yellow+bold+"				Total tickets: " + c);
			System.out.println();
		    System.out.println(yellow+bold+"			================================================="+reset);	
		System.out.println();
                    System.out.print("			Press any key to exit.  ");
                    char cc=sc.next().charAt(0);
                    Main.display();
                    
                }
                else{
                    System.out.println(red+bold+"			Insufficient funds."+reset);
                    System.out.print("\t\t\tPress any key to exit.");
                    char cc=sc.next().charAt(0);
                    Main.display();
                }
            }
            else{
    		    System.out.println("			Incorrect Upi Pin.");
    		    System.out.print("\n			Do you want to reset your Upi Pin? yes/no  ");
    		    String s1=sc.next();
    		    if(s1.equals("yes")){
    		        upireset();
    		         bill(a,b,c,d,e);
    		    }
    		    else{
    		        bill(a,b,c,d,e);
    		    }
            }
        }
        else{
            Travel.main(null);
        }
    }

    String city(int a) {
        switch (a) {
            case 1: return "Hyderabad";
            case 2: return "Bengaluru";
            case 3: return "Chennai";
            case 4: return "Gujarat";
            case 5: return "Delhi";
            default: return "";
        }
    }

    public static void main(String[] args) {
        Train train = new Train();

        System.out.println("			Select starting point:");
	System.out.println();
        System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

        int n = sc.nextInt();
        while (n > 5 || n < 1) {
            System.out.println("			Invalid option Select valid option");
            System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

            n = sc.nextInt();
        }

        System.out.println("			Select Destination:");
	System.out.println();
        System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

        int nn = sc.nextInt();
        while (nn == n || nn > 5 || nn < 1) {
            System.out.println("			Invalid option Select valid option");
            System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

            nn = sc.nextInt();
        }

        String s = train.city(n);
        String d = train.city(nn);
        int m = Math.abs(n - nn);

        LocalDate today = LocalDate.now();
        System.out.println("			Select your Date: ");
        for (int i = 1; i <= 3; i++) {
            LocalDate date = today.plusDays(i);
            System.out.print("			"+i + "." + date + "\t");
        }
	System.out.println();
	System.out.print("\t\t\t");


        int n2 = sc.nextInt();
        while (n2 > 3 || n2 < 1) {
            System.out.print("			Please select valid date: ");
            n2 = sc.nextInt();
        }

        LocalDate selectedDate = today.plusDays(n2);

        System.out.println("			Total seats    : 50");
        System.out.println("			Available seats: "+availableseats);
        System.out.print("			Enter total tickets:");
        int t = sc.nextInt();
        while (t > 6) {
            System.out.println("			User can only book up to 6 tickets.");
            System.out.print("			Again enter total tickets:");
            t = sc.nextInt();
        }
        while(t>availableseats){
            System.out.println("\t\t\tLimited seats available.Please try again.");
            System.out.println("\t\t\tAvailable seats  : "+availableseats);
            System.out.print("\t\t\tEnter total tickets: ");
            t=sc.nextInt();
            System.out.println();
        }

        train.bill(s, d, t, selectedDate, m);
    }
}

class Flight extends Data
{
    static Scanner sc = new Scanner(System.in);
    static int availableseats=((int)(Math.random()*50))+1;
    void bill(String a, String b, int c, LocalDate d, int e) {
        Random x=new Random();
		int hour=x.nextInt(24);
		int minutes=x.nextInt(60);
		LocalTime time=LocalTime.of(hour,minutes);
		System.out.println();
		System.out.println("			Date         : " + d);
        System.out.println("			Pickup point : " + a);
        System.out.println("			Drop point   : " + b);
        System.out.println("			Arrival Time : "+time);
        System.out.println("			Total tickets: " + c);
        double fare=e*c*2500;
        System.out.println("			Total fare   : Rs." + fare);
        double gst=fare*0.18;
        System.out.printf("\t\t\tGST @ 18     : Rs.%.2f\n",gst);
        double bill=fare+gst;
        System.out.printf("\t\t\tTotal fare   : Rs.%.2f\n",bill);
        System.out.print("			Do you want to continue to the payment? yes/no  ");
        String s=sc.next();
        if(s.equals("yes")){
            System.out.print("			Enter UPI PIN : ");

            int pin=sc.nextInt();
            if(pin==getupipin()){
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception ee) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

                if(bill<=getbalance()){
                    System.out.println("			Payment Successful.");
                    double balance=getbalance();
                    balance-=bill;
                    setbalance(balance);
                    //System.out.printf("Available balance : ₹%.2f\n",balance);
                    System.out.println(green+bold+"			Booking Confirmed."+reset);
			System.out.println();
			System.out.println();
		    System.out.println(yellow+bold+"			==================== TICKET ====================");
			System.out.println();
                    System.out.println(yellow+bold+"				Date          : " + d);
                    System.out.println(yellow+bold+"				Pickup point  : " + a);
                    System.out.println(yellow+bold+"				Drop point    : " + b);
                    System.out.println(yellow+bold+"				Arrival Time  : " +time);
                    System.out.println(yellow+bold+"				Total tickets : " + c);
			System.out.println();
		    System.out.println(yellow+bold+"			================================================="+reset);	
		System.out.println();

                    System.out.print("			Press any key to exit.");
                    char cc=sc.next().charAt(0);
                    Main.display();
                    
                }
                else{
                    System.out.println(red+bold+"			Insufficient funds."+reset);
                    System.out.print("\t\t\tPress any key to exit.");
                    char cc=sc.next().charAt(0);
                    Main.display();
                }
            }
            else{
    		    System.out.println("			Incorrect Upi Pin.");
    		    System.out.print("			Do you want to reset your Upi Pin? yes/no  ");
    		    String s1=sc.next();
    		    if(s1.equals("yes")){
    		        upireset();
    		         bill(a,b,c,d,e);
    		    }
    		    else{
    		        bill(a,b,c,d,e);
    		    }
            }
        }
        else{
            Travel.main(null);
        }
    }

    String city(int a) {
        switch (a) {
            case 1: return "Hyderabad";
            case 2: return "Bengaluru";
            case 3: return "Chennai";
            case 4: return "Gujarat";
            case 5: return "Delhi";
            default: return "";
        }
    }

    public static void main(String[] args) {
        Flight flight = new Flight();

        System.out.println("			Select starting point:");
        System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");
        int n = sc.nextInt();
        while (n > 5 || n < 1) {
            System.out.println("			Invalid option Select valid option");
            System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
		System.out.println();
		System.out.print("\t\t\t");
            n = sc.nextInt();
        }

        System.out.println("			Select Destination:");
        System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");
        int nn = sc.nextInt();
        while (nn == n || nn > 5 || nn < 1) {
            System.out.println("			Invalid option Select valid option");
            System.out.println("			1.Hyderabad\n			2.Bengaluru\n			3.Chennai\n			4.Gujarat\n			5.Delhi");
	System.out.println();
	System.out.print("\t\t\t");

            nn = sc.nextInt();
        }

        String s = flight.city(n);
        String d = flight.city(nn);
        int m = Math.abs(n - nn);

        LocalDate today = LocalDate.now();
        System.out.println("			Select your Date: ");
        for (int i = 1; i <= 3; i++) {
            LocalDate date = today.plusDays(i);
            System.out.print("			"+i + "." + date + "\t");
        }
        System.out.println();
	System.out.print("\t\t\t");


        int n2 = sc.nextInt();
        while (n2 > 3 || n2 < 1) {
            System.out.print("			Please select valid date: ");
            n2 = sc.nextInt();
        }

        LocalDate selectedDate = today.plusDays(n2);

        System.out.println("			Total seats    : 50");
        System.out.println("			Available seats: "+availableseats);
        System.out.print("\t\t\tEnter total tickets:");
        int t = sc.nextInt();
        
        while (t > 6) {
            System.out.println("			User can only book up to 6 tickets.");
            System.out.print("			Please enter total tickets again:");
            t = sc.nextInt();
        }
        while(t>availableseats){
            System.out.println("\t\t\tLimited seats available.Please try again.");
            System.out.println("\t\t\tAvailable seats  : "+availableseats);
            System.out.print("\t\t\tEnter total tickets: ");
            t=sc.nextInt();
            System.out.println();
        }

        flight.bill(s, d, t, selectedDate, m);
    }
    }

class Travel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //System.out.println("			1.Bus\n			2.Train\n			3.Flight");
	System.out.println("			+-----------+");
	System.out.println("			| 1. Bus    |");
	System.out.println("			+-----------+");
	System.out.println();

	System.out.println("			+-----------+");
	System.out.println("			| 2. Train  |");
	System.out.println("			+-----------+");
	System.out.println();

	System.out.println("			+-----------+");
	System.out.println("			| 3. Flight |");
	System.out.println("			+-----------+");
	System.out.println();
	
	System.out.println("			+-----------+");
    System.out.println("			| 4. Exit   |");
    System.out.println("			+-----------+");
    System.out.println();
	System.out.print("\t\t\t");

        char n = sc.next().charAt(0);
        if (n == '1') 
        {
            Bus.main(null);
        }
        else if(n=='2')
        {
            Train.main(null);
        }
        else if(n=='3')
        {
            Flight.main(null);
        }
        else if(n=='4'){
            Main.display();
        }
        else{
            System.out.println("			Invalid Option.\n			Select Valid Option.");
            main(null);
        }
    }
}

/////////////////////////////////Travel Booking//////////////////////////////


abstract class Metrobill extends Data {
    static Scanner sc = new Scanner(System.in);
    static int availableseats = ((int)(Math.random() * 50)) + 1;

    void bill(String start, String end, int tickets, LocalDate date, int distance, int farePerStation) {
        Random x = new Random();
        int hour = x.nextInt(21);
        int minutes = x.nextInt(60);
        LocalTime time = LocalTime.of(hour, minutes);

        System.out.println("			Date                 : " + date);
        System.out.println("			From                 : " + start);
        System.out.println("			To                   : " + end);
        System.out.println("			Arrival Time         : " + time);
        System.out.println("			Total tickets        : " + tickets);
        System.out.println();

        double fare = distance * tickets * farePerStation;
        System.out.printf("			Ticket(s) price      : Rs.%.2f\n", fare);
        double gst = fare * 0.18;
        System.out.printf("			GST @ 18%%            : Rs.%.2f\n", gst);
        double bill=fare+gst;
        System.out.printf("			Total Fare           : Rs.%.2f\n", bill);
        System.out.print("			Do you want to continue to the payment? yes/no  ");
        String s=sc.next();
        if(s.equals("yes")){
            System.out.print("			Enter UPI PIN : ");
            int pin=sc.nextInt();
		System.out.println();
            if(pin==getupipin()){
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

                if(bill<=getbalance()){
                    System.out.println("			Payment Successful.");
                    double balance=getbalance();
                    balance-=bill;
                    setbalance(balance);
                    //System.out.printf("Available balance : ₹%.2f\n",balance);
                    System.out.println(green+bold+"			Booking Confirmed."+reset);
			System.out.println();
			System.out.println();
		    System.out.println(yellow+bold+"			==================== TICKET ====================");
			System.out.println();

                    System.out.println(yellow+bold+"			Date         : " + date);
                    System.out.println(yellow+bold+"			Pickup point : " + start);
                    System.out.println(yellow+bold+"			Drop point   : " + end);
                    System.out.println(yellow+bold+"			Arrival Time : "+time);
                    System.out.println(yellow+bold+"			Total ticket: " + tickets);
			System.out.println();
		    System.out.println(yellow+bold+"			================================================="+reset);	
		System.out.println();

                    System.out.print("			Press any key to exit. ");
                    char cc=sc.next().charAt(0);
                    Main.display();
                    
                }
                else{
                    System.out.println(red+bold+"			Insufficient funds."+reset);
                    System.out.print("\t\t\tPress any key to exit.");
                    char cc=sc.next().charAt(0);
                    Main.display();
                }
            }
            else{
    		    System.out.println("			Incorrect Upi Pin.");
    		    System.out.print("			Do you want to reset your Upi Pin? yes/no  ");
    		    String s1=sc.next();
    		    if(s1.equals("yes")){
    		        upireset();
    		         bill(start,end,tickets,date,distance,farePerStation);
    		    }
    		    else{
    		        bill(start,end,tickets,date,distance,farePerStation);
    		    }
            }
        }
        else{
            Metro.main(null);
        }
    }

    String stationName(int choice) {
        switch (choice) {
            case 1: return firstStation();
            case 2: return secondStation();
            case 3: return thirdStation();
            case 4: return fourthStation();
            case 5: return fifthStation();
            case 6: return sixthStation();
            default: return "";
        }
    }

    abstract String firstStation();
    abstract String secondStation();
    abstract String thirdStation();
    abstract String fourthStation();
    abstract String fifthStation();
    abstract String sixthStation();

    public void book(int farePerStation) {
        System.out.println("			Select Starting Station:");
        for (int i = 1; i <= 6; i++) {
            System.out.println("			"+i + ". " + stationName(i));
        }
        System.out.println();
	System.out.print("\t\t\t");
        int startIdx = sc.nextInt();
        while (startIdx < 1 || startIdx > 6) {
            System.out.println("			Invalid option. Try again:");
            System.out.println("			Select Starting Station:");
            for (int i = 1; i <= 6; i++) {
                System.out.println("			"+i + ". " + stationName(i));
            }
        System.out.println();
	System.out.print("\t\t\t");
            startIdx = sc.nextInt();
        }

        System.out.println("			Select Destination Station:");
        for (int i = 1; i <= 6; i++) {
            System.out.println("			"+i + ". " + stationName(i));
        }
        System.out.println();
	System.out.print("\t\t\t");
        int endIdx = sc.nextInt();
        while (endIdx == startIdx || endIdx < 1 || endIdx > 6) {
            System.out.println("			Invalid option. Try again:");
            System.out.println("			Select Destination Station:");
            for (int i = 1; i <= 6; i++) {
                System.out.println("			"+i + ". " + stationName(i));
            }
        System.out.println();
	System.out.print("\t\t\t");
            endIdx = sc.nextInt();
        }

        String start = stationName(startIdx);
        String end = stationName(endIdx);
        int distance = Math.abs(endIdx - startIdx);

        LocalDate today = LocalDate.now();
        // System.out.println("Select your Date:");
        // for (int i = 1; i <= 3; i++) {
        //     LocalDate date = today.plusDays(i);
        //     System.out.print(i + ". " + date + "\t");
        // }
        // System.out.println();
        // int dateChoice = sc.nextInt();
        // while (dateChoice < 1 || dateChoice > 3) {
        //     System.out.println("Invalid date option. Try again:");
        //     dateChoice = sc.nextInt();
        // }
        // LocalDate selectedDate = today.plusDays(dateChoice);

        System.out.println("			Total seats: 50");
        System.out.println("			Available seats: " + availableseats);
        System.out.print("			Enter total tickets: ");
        int t = sc.nextInt();
       
        while (t > 6) {
            System.out.print("			User can only book up to 6 tickets. Enter again: ");
            t = sc.nextInt();
        }
        if(t>availableseats){
            System.out.println("\t\t\tLimited seats available.Please try again.");
            System.out.println();
            Metro.main(null);
            return;
        }

        bill(start, end, t, today, distance, farePerStation);
    }
}

class HyderabadMetro extends Metrobill {
    String firstStation() { return "Miyapur"; }
    String secondStation() { return "JNTU College"; }
    String thirdStation() { return "Ameerpet"; }
    String fourthStation() { return "Parade Grounds"; }
    String fifthStation() { return "MG Bus Station"; }
    String sixthStation() { return "LB Nagar"; }

    public static void main(String[] args) {
        new HyderabadMetro().book(15); // ₹15 per station
    }
}

class ChennaiMetro extends Metrobill {
    String firstStation() { return "Airport"; }
    String secondStation() { return "Alandur"; }
    String thirdStation() { return "Guindy"; }
    String fourthStation() { return "Egmore"; }
    String fifthStation() { return "Central"; }
    String sixthStation() { return "Washermenpet"; }

    public static void main(String[] args) {
        new ChennaiMetro().book(20); // ₹20 per station
    }
}

class MumbaiMetro extends Metrobill {
    String firstStation() { return "Versova"; }
    String secondStation() { return "DN Nagar"; }
    String thirdStation() { return "Andheri"; }
    String fourthStation() { return "Western Express"; }
    String fifthStation() { return "Ghatkopar"; }
    String sixthStation() { return "Chembur"; }

    public static void main(String[] args) {
        new MumbaiMetro().book(18); // ₹18 per station
    }
}

class Metro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("			Select Metro:");
	System.out.println();
	System.out.println("			+--------------------+");
    System.out.println("			| 1. Hyderabad Metro |");
	System.out.println("			+--------------------+");
	System.out.println();
	System.out.println("			+--------------------+");
        System.out.println("			| 2. Chennai Metro   |");
	System.out.println("			+--------------------+");
	System.out.println();
	System.out.println("			+--------------------+");
        System.out.println("			| 3. Mumbai Metro    |");
	System.out.println("			+--------------------+");
	System.out.println();
        System.out.println();
        System.out.println("			Press any other key to exit.");
	System.out.print("\t\t\t");

        char n = sc.next().charAt(0);

        if (n == '1') HyderabadMetro.main(null);
        else if (n == '2') ChennaiMetro.main(null);
        else if (n == '3') MumbaiMetro.main(null);
        else {
            
            Main.display();
        }
    }
}


////////////////////////////////////Metro//////////////////////////////////////



class Car extends Data {
    //static Scanner sc = new Scanner(System.in);

    void displayTime() {
        System.out.println();
        System.out.println("			Select Package");
        System.out.println("			2hr/20km -> press 1");
        System.out.println("			4hr/40km -> press 2");
        System.out.println("			6hr/60km -> press 3");
        System.out.println("			8hr/80km -> press 4");
        System.out.println("			10hr/100km -> press 5");
        System.out.println("			12hr/120km -> press 6");
        System.out.println("			14hr/140km -> press 7");
    }

    void payment(double price,int b,String a) {
        //System.out.println("Payment is Rs." + price);
        // double balance=getbalance();
        // if (price <= balance) {
        //     balance -= price;
        //     setbalance(balance);
           
        System.out.print("			Enter UPI PIN : ");
        int pin=sc.nextInt();
	System.out.println();
        if(pin==getupipin()){
            for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

            if(price<=getbalance()){
                System.out.println("			Payment Successful.");
                double balance=getbalance();
                balance-=price;
                setbalance(balance);
                //System.out.printf("Available balance : ₹%.2f\n",balance);
                System.out.println(green+bold+"			Booking Confirmed."+reset);
		System.out.println();
                System.out.println("			"+a);
                System.out.printf("			Plan: %dhr/%dkm\n",b,b*10);
                System.out.println("			Note: Wear a seatbelt and enjoy your ride.");
                System.out.print("			Press any key to exit.  ");
                char cc=sc.next().charAt(0);
                Main.display();
            }
            else{
                System.out.println(red+bold+"			Insufficient funds."+reset);
                System.out.print("\t\t\tPress any key to exit.");
                char c=sc.next().charAt(0);
                Main.display();
            }
        }
        else{
            System.out.println("			Incorrect Upi Pin.");
    		System.out.print("			Do you want to reset your Upi Pin? yes/no  ");
            String s1=sc.next();
    		if(s1.equals("yes")){
                upireset();
		        payment(price,b,a);
    		}
    	    else{
    	        payment(price,b,a);
		    }
        }
        
    }

     void selectPlan(String a,double p1, double p2, double p3, double p4, double p5, double p6, double p7) {
        displayTime();
        System.out.println();
	System.out.print("\t\t\t");
        int b = sc.nextInt();
        double price = 0;

        if (b == 1) price = p1;
        else if (b == 2) price = p2;
        else if (b == 3) price = p3;
        else if (b == 4) price = p4;
        else if (b == 5) price = p5;
        else if (b == 6) price = p6;
        else if (b == 7) price = p7;
        else {
            System.out.println("			Invalid plan.Please try again.");
            car();
            return;
        }
        System.out.println("			"+a);
        System.out.printf("			Plan: %dhr/%dkm\n",b*2,b*2*10);
        System.out.println("			Total Fare: Rs."+price);
        System.out.print("			If you want to continue with this plan, press 1 to confirm.  ");
        if (sc.nextInt() == 1) {
            payment(price,b,a);
        } else {
            System.out.println("			Booking cancelled.");
            car();
        }
    }

     void car() {
        System.out.println("			Select car type");
        System.out.println("			1. AC Swift Dzire - 3 Seater");
        System.out.println("			2. AC Toyota Innova - 5 Seater");
        System.out.println("			3. Brezza - 4 Seater");
        System.out.println("			4. Mahindra XUV - 5 Seater");
        System.out.println("			5. AC Mini Van - 13 Seater\n			Press any other key to exit.");
        System.out.println();
	System.out.print("\t\t\t");
        char choice = sc.next().charAt(0);
        if (choice == '1') selectPlan("AC Swift Dzire - 3 Seater",306, 598, 965, 1173, 1737, 2312, 2890);
        else if (choice == '2') selectPlan("AC Toyota Innova - 5 Seater",609, 1009, 1600, 2100, 2500, 3000, 3600);
        else if (choice == '3') selectPlan("Brezza - 4 Seater",506, 909, 1500, 1800, 2000, 2500, 3000);
        else if (choice == '4') selectPlan("Mahindra XUV - 5 Seater",306, 598, 965, 1173, 1737, 2312, 2890);
        else if (choice == '5') selectPlan("AC Mini Van - 13 Seater",2000, 4000, 6000, 8000, 12000, 16000, 20000);
        else Main.display();
    }

    public static void main(String[] args) {
        new Car().car();
    }
}

//////////////////////////////////////////Car Rentals//////////////////////////////////////////////



interface LoanService {
    void applyLoan();
}
class SBI extends Data implements LoanService {
    Scanner sc = new Scanner(System.in);
    private boolean activeLoan = false;
    String accNumber="";
    public void applyLoan() {
        if (activeLoan) {
            System.out.println("\n			*** SBI Loan Application ***");
            System.out.println("			You already have an active loan with SBI. Please clear the loan before applying for another.");
            return;
       			 }
        System.out.println("\n			==============================");
        System.out.println("			       LOAN APPLICATION - SBI");
        System.out.println("			==============================");
        while (true) {
            System.out.print("			Enter your 8-digit bank account number: ");
            accNumber = sc.next();
            if (accNumber.matches("\\d{8}")) {
                break;
            } else {
                System.out.println("			Invalid Account Number. Please try again.");
            }
        }
        System.out.print("			Enter your CIBIL score: ");
        int cibil = sc.nextInt();
        
        if (cibil >= 600 && cibil <= 900) {
            double loanAmount = (cibil <= 700) ? 50000 : (cibil <= 800) ? 75000 : 90000;
            if (loanAmount > 100000) {
                System.out.println("			Loan limit reached. Cannot sanction more than Rs100000");
                return;
            }
            System.out.println("			Eligible Loan Amount : Rs." + loanAmount);
            System.out.println("			Choose Tenure:");
            System.out.println("			1 - 1 Year (8% Interest)");
            System.out.println("			2 - 2 Years (10% Interest)");
            System.out.println("			3 - 3 Years (12% Interest)");
            System.out.print("			Enter choice: ");
            int tenure = sc.nextInt();
            double interestRate = (tenure == 1) ? 8 : (tenure == 2) ? 10 : (tenure == 3) ? 12 : -1;
            if (interestRate == -1) {
                System.out.println("			Invalid tenure. Thank you.");
                return;
            }
            double interest = loanAmount * interestRate / 100;
            double totalPayable = loanAmount + interest;
            double emi = totalPayable / (tenure * 12);
            System.out.println("\n			--------- Loan Summary ---------");
            System.out.println("			Account Number       : "+accNumber);
            System.out.println("			CIBIL Score          : " + cibil);
            System.out.println("			Loan Amount          : Rs." + loanAmount);
            System.out.println("			Interest Rate        : " + interestRate + "%");
            System.out.println("			Total Payable Amount : Rs." + totalPayable);
            System.out.printf("			Monthly EMI          : Rs.%.2f\n",emi);
            System.out.println("			---------------------------------");
            System.out.print("			Do you want to Proceed with the Loan Process? yes/no  ");
            String s=sc.next();
            if(s.equals("yes")){
		for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);
                double balance=getbalance();
                balance+=loanAmount;
                setbalance(balance);
                activeLoan = true;
                System.out.println("			The loan has been approved and tranferred to your account successfully.");
                System.out.println("			Note: Kindly pay your EMI bills regularly on time to avoid penalty on your cibil score.");
                Main.loan1=false;
            }
            else{
                Main.display();
            }
            
        } else {
            System.out.println("			Invalid CIBIL score. You are not eligible for a loan.");
        }
    }
}
class HDFC extends Data implements LoanService  {
    Scanner sc = new Scanner(System.in);
    private boolean activeLoan = false;
    String accNumber="";
    public void applyLoan() {
        if (activeLoan) {
            System.out.println("\n			*** HDFC Loan Application ***");
            System.out.println("			You already have an active loan with HDFC. Please clear the loan before applying for another.");
            return;
        }
        System.out.println("\n			==============================");
        System.out.println("			       LOAN APPLICATION - HDFC");
        System.out.println("			==============================");
        while (true) {
            System.out.print("			Enter your 8-digit bank account number: ");
            accNumber = sc.next();
            if (accNumber.matches("\\d{8}")) {
                break;
            } else {
                System.out.println("			Invalid Account Number. Please try again.");
            }
        }
        System.out.print("			Enter your CIBIL score: ");
        int cibil = sc.nextInt();
        if (cibil >= 600 && cibil <= 900) {
            double loanAmount = (cibil <= 700) ? 55000 : (cibil <= 800) ? 80000 : 95000;
            if (loanAmount > 100000) {
                System.out.println("			Loan limit reached. Cannot sanction more than Rs100000");
                return;
            }
            System.out.println("			Eligible Loan Amount : Rs." + loanAmount);
            System.out.println("			Choose Tenure:");
            System.out.println("			1 - 1 Year (7% Interest)");
            System.out.println("			2 - 2 Years (9% Interest)");
            System.out.println("			3 - 3 Years (11% Interest)");
            System.out.print("			Enter choice: ");
            int tenure = sc.nextInt();
            double interestRate = (tenure == 1) ? 7 : (tenure == 2) ? 9 : (tenure == 3) ? 11 : -1;
            if (interestRate == -1) {
                System.out.println("			Invalid tenure. Thank you.");
                return;
            }
            double interest = loanAmount * interestRate / 100;
            double totalPayable = loanAmount + interest;
            double emi = totalPayable / (tenure * 12);
            System.out.println("\n			--------- Loan Summary ---------");
            System.out.println("			Account Number       : "+accNumber);
            System.out.println("			CIBIL Score          : " + cibil);
            System.out.println("			Loan Amount          : Rs." + loanAmount);
            System.out.println("			Interest Rate        : " + interestRate + "%");
            System.out.println("			Total Payable Amount : Rs." + totalPayable);
            System.out.printf("			Monthly EMI          : Rs.%.2f\n", emi);
            System.out.println("			---------------------------------");
            System.out.print("			Do you want to Proceed with the Loan Process? yes/no  ");
            String s=sc.next();
            if(s.equals("yes")){
		for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);
                double balance=getbalance();
                balance+=loanAmount;
                setbalance(balance);
                activeLoan = true;
                System.out.println("			The loan has been approved and tranferred to your account successfully.");
                System.out.println("			Note: Kindly pay your EMI bills regularly on time to avoid penalty on your cibil score.");
                Main.loan2=false;
            }
            else{
                Main.display();
            }
        } else {
            System.out.println("			Invalid CIBIL score. You are not eligible for a loan.");
        }
    }
}
class Loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	
        SBI sbiService = new SBI();
        HDFC hdfcService = new HDFC();
        System.out.println("			================================");
        System.out.println("			  WELCOME TO LOAN APPLICATION  ");
        System.out.println("			================================");
        
            System.out.println("\n			Loan Service Menu");
	    System.out.println();
	    System.out.println("			+--------------+");
            System.out.println("			| 1. SBI Loan  |");
	    System.out.println("			+--------------+");
	    System.out.println();
	    System.out.println("			+--------------+");
            System.out.println("			| 2. HDFC Loan |");
	    System.out.println("			+--------------+");
	    System.out.println();
            System.out.println("			3 - Exit");
	    System.out.println();

            System.out.print("			Enter your choice: ");
            char choice = sc.next().charAt(0);
            if (choice == '1') {
                if(Main.loan1==true){
                    sbiService.applyLoan();
                }
                else{
                    System.out.println("			You already have an active loan with SBI. Please clear the loan before applying for another.");
                }
            }
            else if (choice == '2'){
                if(Main.loan2==true){
                    hdfcService.applyLoan();
                }
                else{
                    System.out.println("			You already have an active loan with HDFC. Please clear the loan before applying for another.");
                }
            } 
            else {
                //System.out.println("			Thank you for using the Loan Service!");
                Main.display();
                return;
            }
            System.out.print("\n			Press 1 to apply again or any other key to exit: ");
            if (sc.next().charAt(0) != '1') {
                System.out.println("			Thank you for using the Loan Service!");
                Main.display();
            }
            else{
                Loan.main(null);
            }
    }
}


/////////////////////////////////////Loan////////////////////////////////////




abstract class Recharge extends Data
{
	//static Scanner sc=new Scanner(System.in);
	double bill=0;
	
	abstract double talktime_recharge(int plan);
	abstract double data_recharge(int plan);
	abstract double combo_recharge(int plan);

	abstract void showtalktime();
	abstract void showdata();
	abstract void showcombo();

	void plantype()
	{
		System.out.println("			1-TalkTime Plans");
		System.out.println("			2-Data Packs");
		System.out.println("			3-Combo Packs");
	}

	void selection()
	{
		
		System.out.println("			Choose Plan Type: ");
		plantype();
		System.out.println();
		System.out.print("\t\t\t");
		int t=sc.nextInt();
		if(t==1)
		{
			System.out.println("			Choose your talk time Plan: ");
			showtalktime();
			System.out.println();
			System.out.print("\t\t\t");

			int plan=sc.nextInt();
			
			while(plan<1||plan>3)
			{
			    System.out.println("			Invalid Plan");
			    System.out.println("			Choose your talk time Plan: ");
				showtalktime();
			System.out.println();
			System.out.print("\t\t\t");

			    plan=sc.nextInt();
			}
			bill=talktime_recharge(plan);
		}
		else if(t==2)
		{
			System.out.println("			Choose your data pack: ");
			showdata();
		System.out.println();
		System.out.print("\t\t\t");

			int plan=sc.nextInt();
			
			while(plan<1 || plan>5)
			{
			    System.out.println("			Invalid Plan");
			    System.out.println("			Choose your data pack: ");
				showdata();
			System.out.println();
			System.out.print("\t\t\t");

			    plan=sc.nextInt();
				
			}
			bill=data_recharge(plan);

		}
		else if(t==3)
		{
			System.out.println("			Choose your combo pack: ");
			showcombo();
		System.out.println();
		System.out.print("\t\t\t");

			int plan=sc.nextInt();
			
			while(plan<1 || plan>4)
			{
			    System.out.println("			Invalid Plan");
			 
			    System.out.println("			Choose your combo pack: ");
			showcombo();
		System.out.println();
		System.out.print("\t\t\t");

		    	plan=sc.nextInt();
				
			}
			bill=combo_recharge(plan);
	

		}
		else
		{
			System.out.println("			Invalid Type of Plan select correct option. ");
			selection();
			return;
		}

		System.out.println("			1-for alternative recharge plan.\n			2-billing\n			Any key to exit");
		System.out.println();
		System.out.print("\t\t\t");

		char c=sc.next().charAt(0);
		if(c=='1')
		{
			selection();
		}
		else if(c=='2')
		{
			if(bill>0)
			billing(bill);
		}
		else
		System.out.println("			Thank you");
	}
	void billing(double bill)
	{
		System.out.println("			Your recharge amount: Rs."+bill);
		//System.out.println("Tax -> 18%");
		System.out.println("			Total Bill: Rs."+bill);
		System.out.println();
		System.out.print("\n			Do you want to continue to the payment? yes/no  ");
		String s=sc.next();
		if(s.equals("yes")){
		    System.out.print("			Enter UPI PIN : ");
            int pin=sc.nextInt();
		System.out.println();
            if(pin==getupipin()){
                for (int i = 0; i < 20; i++) {
                    try {
                        Thread.sleep(200);
                    } catch (Exception e) {}

                    if (i % 4 == 0)
                        System.out.print("\r\t\t\t" +green+ bold + "-" + reset);
                    else if (i % 4 == 1)
                        System.out.print("\r\t\t\t" +green+ bold + "|" + reset);
                    else
                        System.out.print("\r\t\t\t" +green+ bold + "/" + reset);
                }
                System.out.print("\r\t\t\t"+" ");
                System.out.println("\t\t\t" + green + bold + "Done!" + reset);

                if(bill<=getbalance()){
                    System.out.println("			Payment Successful.");
                    double balance=getbalance();
                    balance-=bill;
                    setbalance(balance);
                    //System.out.printf("Available balance : ₹%.2f\n",balance);
                    System.out.println(green+bold+"			Recharge Successful."+reset);
                    System.out.print("			Press any key to exit. ");
                    char cc=sc.next().charAt(0);
                    Main.display();
                }
                else{
                    System.out.println(red+bold+"			Insufficient funds."+reset);
                    System.out.print("\t\t\tPress any key to exit.");
                    char c=sc.next().charAt(0);
                    Main.display();
                }
            }
            else{
                System.out.println("			Incorrect Upi Pin.");
        		System.out.print("			Do you want to reset your Upi Pin? yes/no  ");
                String s1=sc.next();
    	    	if(s1.equals("yes")){
                    upireset();
		            billing(bill);
    	       	}
    	        else{
    	            billing(bill);
		        }
            }
		}
		else{
		    UserRecharge.main(null);
		}
		
	}

}
class Jio extends Recharge
{
	double talktime_recharge(int plan)
	{
		if(plan==1)
		return 45;
		if(plan==2)
		return 100;
		
		return 500;
	}

	double data_recharge(int plan)
	{
		if(plan==1)
		return 11;
		if(plan==2)
		return 19;
		if(plan==3)
		return 49;
		if(plan==4)
		return 139;
		
		return 289;
	}

	double combo_recharge(int plan)
	{
		if(plan==1)
		return 299;
		if(plan==2)
		return 599;
		if(plan==3)
		return 899;

		return 3599;
	}

	void showtalktime()
	{
		System.out.println("			1-Get 50 TalkTime--Rs.45");
		System.out.println("			2-Get 100 TalkTime--Rs.100");
		System.out.println("			3-Get 550 TalkTime--Rs.500");
	}
	void showdata()
	{
		System.out.println("			1-10GB data for 1hour--Rs.11");
		System.out.println("			2-1GB data for 1day--Rs.19");
		System.out.println("			3-25GB data for 1day--Rs.49");
		System.out.println("			4-12GB data for 7days--Rs.139");
		System.out.println("			5-40GB data for 30days--Rs.289");
	}
	void showcombo()
	{
		System.out.println("			1-Unlimited Call & 3GB data for 30days--Rs.299");
		System.out.println("			2-Unlimited Call & 1.5GB data per day for 60days--Rs.599");
		System.out.println("			3-Unlimited Call & 2GB data per day for 80days--Rs.899");
		System.out.println("			4-Unlimited Call & 2.5GB data per day for 365days--Rs.3599");
	}

}
class Airtel extends Recharge
{
	double talktime_recharge(int plan)
	{
		if(plan==1)
		return 45;
		if(plan==2)
		return 100;
		
		return 500;
	}

	double data_recharge(int plan)
	{
		if(plan==1)
		return 11;
		if(plan==2)
		return 22;
		if(plan==3)
		return 33;
		if(plan==4)
		return 77;
		
		return 161;
	}

	double combo_recharge(int plan)
	{
		if(plan==1)
		return 155;
		if(plan==2)
		return 179;
		if(plan==3)
		return 899;

		return 3599;
	}

	void showtalktime()
	{
		System.out.println("			1-Get 50 TalkTime--Rs.45");
		System.out.println("			2-Get 100 TalkTime--Rs.100");
		System.out.println("			3-Get 550 TalkTime--Rs.500");
	}
	void showdata()
	{
		System.out.println("			1-Unlimited data for 1hour--Rs.11");
		System.out.println("			2-1GB data for 1day--Rs.22");
		System.out.println("			3-2GB data for 1day--Rs.33");
		System.out.println("			4-5GB data for 7days--Rs.77");
		System.out.println("			5-12GB data for 30days--Rs.161");
	}
	void showcombo()
	{
		System.out.println("			1-Unlimited Call & 1GB data for 24days--Rs.155");
		System.out.println("			2-Unlimited Call & 2GB data for 28days--Rs.179");
		System.out.println("			3-Unlimited Call & 1.5GB data per day for 80days--Rs.899");
		System.out.println("			4-Unlimited Call & 2.5GB data per day for 365days--Rs.3599");
	}

}
class Vi extends Recharge
{
	double talktime_recharge(int plan)
	{
		if(plan==1)
		return 50;
		if(plan==2)
		return 100;
		
		return 500;
	}

	double data_recharge(int plan)
	{
		if(plan==1)
		return 11;
		if(plan==2)
		return 19;
		if(plan==3)
		return 49;
		if(plan==4)
		return 139;
		
		return 289;
	}

	double combo_recharge(int plan)
	{
		if(plan==1)
		return 249;
		if(plan==2)
		return 449;
		if(plan==3)
		return 979;

		return 3699;
	}

	void showtalktime()
	{
		System.out.println("			1-Get 39.37 TalkTime--Rs.50");
		System.out.println("			2-Get 81.75 TalkTime--Rs.100");
		System.out.println("			3-Get 423.73 TalkTime--Rs.500");
	}
	void showdata()
	{
		System.out.println("			1-10GB data for 1hour--Rs.11");
		System.out.println("			2-1GB data for 1day--Rs.19");
		System.out.println("			3-25GB data for 1day--Rs.49");
		System.out.println("			4-12GB data for 7days--Rs.139");
		System.out.println("			5-40GB data for 30days--Rs.289");
	}
	void showcombo()
	{
		System.out.println("			1-Unlimited Call & 1GB data for 24days--Rs.249");
		System.out.println("			2-Unlimited Call & 3GB data per day for 24days--Rs.449");
		System.out.println("			3-Unlimited Call & 2GB data per day for 84days--Rs.979");
		System.out.println("			4-Unlimited Call & 2GB data per day for 365days--Rs.3699");
	}

}
class UserRecharge
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("			Select Network");
		//System.out.println("			1-Jio\n			2-Airtel\n			3-Vi\n			Press any other key to exit.");
		System.out.println();
		System.out.println("			+-------------+");
		System.out.println("			| 1. Jio      |");
		System.out.println("			+-------------+");
		System.out.println();
		System.out.println("			+-------------+");
		System.out.println("			| 2. Airtel   |");
		System.out.println("			+-------------+");
		System.out.println();
		System.out.println("			+-------------+");
		System.out.println("			| 3. Vi       |");
		System.out.println("			+-------------+");
		System.out.println();
		System.out.println("			Press Any Key to Exit.");
		System.out.println();
		System.out.print("\t\t\t");

		char n=sc.next().charAt(0);
		if(n=='1')
		{
			Recharge x=new Jio();
			x.selection();
		}
		else if(n=='2')
		{
			Recharge y=new Airtel();
			y.selection();
		}
		else if(n=='3')
		{
			Recharge z=new Vi();
			z.selection();
		}
		else
		{
			//System.out.println("			Invalid Option please select correct option");
			Main.display();
		}

	}
}




class Main{
    static Scanner sc=new Scanner(System.in);
    static boolean loan1=true;
    static boolean loan2=true;
    static void display(){	
        //System.out.println("			1.Money Transfer\n			2.Check Balance\n			3.Movies\n			4.Travel Bookings\n			5.Metro\n			6.Car Rentals\n			7.Loans\n			8.Recharge\n			Press '0' to exit.");

	String cyan="\u001B[36m";
	String reset="\u001B[0m";
	String bold="\u001B[1m";

	System.out.println(bold+cyan+"					.......................................");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 1. Money Trasfer       |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 2. Check Balance       |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 3. Movies              |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 4. Travel Bookings     |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 5. Metro               |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 6. Car Rentals         |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 7. Loans               |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:  | 8. Recharge            |         :");
	System.out.println(bold+cyan+"					:  +------------------------+         :");
	System.out.println(bold+cyan+"					:                                     :");
	System.out.println(bold+cyan+"					:                           0->exit   :");
	System.out.println(bold+cyan+"					......................................."+reset);
	System.out.println();
	System.out.print("\t\t\t");


        int n=sc.nextInt();
        if(n==1){
            Moneytransfer.main(null);        /////////-------Sathwika------------------
        }
        else if(n==2){
            Checkbalance.main(null);         /////////-------Sathwika------------------
        }
        else if(n==3){                       //////////------------tridev---------------
            Movie.main(null);
        }
        else if(n==4){
            Travel.main(null);               //////////-----------Pranath--------------
        }
        else if(n==5){
            Metro.main(null);               //////////-----------manasa-----------------
        }
        else if(n==6){
            Car.main(null);                    //////////////---------manasa--------------
        }
        else if(n==7){
            Loan.main(null);
        }
        else if(n==8){
            UserRecharge.main(null);
        }
        else if(n==0){
            System.out.println("\t\t\tThank You:)");
        }
    }   

    public static void main(String []args){
        //System.out.println("---------------------Welcome To MiniUPI-------------------");
		String yellow="\u001B[33m";
	String reset="\u001B[0m";
        //System.out.println(yellow+"---------------------Welcome To MiniUPI-------------------");
	System.out.println();
	System.out.println();
	System.out.println();
	System.out.println(yellow + "					.-------------------------------------.");
	System.out.println(yellow + "					.-------------------------------------.");
	System.out.println(yellow + "					|                                     |");
	System.out.println(yellow + "					| __  __ _       _   ____             |");
	System.out.println(yellow + "					||  \\/  (_)_ __ (_) |  _ \\ __ _ _   _ |");
	System.out.println(yellow + "					|| |\\/| | | '_ \\| | | |_) / _` | | | ||");
	System.out.println(yellow + "					|| |  | | | | | | | |  __/ (_| | |_| ||");
	System.out.println(yellow + "					||_|  |_|_|_| |_|_| |_|   \\__,_|\\__, ||");
	System.out.println(yellow + "					|                               |___/ |");
	System.out.println(yellow + "					|                                     |");
	System.out.println(yellow + "					'-------------------------------------'   ");
	System.out.println(yellow + "					'-------------------------------------'   " + reset);


        LoginUser.main(null);        ////------------------DURGESH--------------
        //Main x=new Main();
        display();
    }
}