/*Car dealership by Contributor 2020/09/05
Dear user welcome to my virtual dealership where we will take you through
our avalable cars to purchase. I hope you enjoy this program as much as i did.
Have fun on purchasing your brand new car/s and finding diffrent cars and 
parts for sale on selected cars. I have split the program in diffrent parts for 
making it easy to read. Please note that some parts of the code is a comment because
i was not happy with the code but I did not want to take it out as it may
be useful later on. Happy shopping.

 */
package carContributor;
import javax.swing.*;

/**
 *
 * @author Contributor
 */
public class CarContributor {

    /**
     * @param args the command line arguments
     */
   
    public static void main(String[] args) {
        // Welcome to the first part of the program here is the firt user experience.
         String parts = "";
         String cars = "";
         String bmw = "";
         String cars2 = "";
         String parts2 = ""; 
         String link = "";
         String link2 ="";
         String how = "";
         double where = 0.0;
         String name;
        
        link2 = "From which you have selected please enter your brand";
          link = "From which you have selected from please enter your part";
       cars2 = "We have a variety of Brands such as Bmw and Nissan";
        parts2 = "We have a wide variety of parts such as body kits and rims";
               
        JOptionPane.showMessageDialog(null, "Error program not found continue to reboot it.");
        JOptionPane.showMessageDialog(null, "Hello and welcome to the virtual car dealership.");
        JOptionPane.showMessageDialog(null, "I am Athena your virtual assistant.");
        JOptionPane.showMessageDialog(null, "How may we help you today?");
        JOptionPane.showMessageDialog(null, "We have a wide variety of parts and cars to choose from in our dealership.");
                                                                                  // JOptionPane.showMessageDialog(null, "Please enter your details on the form given to you. Make sure you use a capital letter user.");
          name = JOptionPane.showInputDialog("Please enter your name user");     
          JOptionPane.showMessageDialog(null, "Welcome " + name);
         JOptionPane.showMessageDialog(null, "Please select 1 for car purchases or 2 for parts purchases.");
                                                                                   //  JOptionPane.showMessageDialog(null,link2);  
      
         
        how = JOptionPane.showInputDialog("1=cars      2=parts");
        where = Double.parseDouble(how);
        if(where == 1.0)
        {
       JOptionPane.showMessageDialog(null,"We are only selling Bmw and Nissan at the moment please select between the 2.");                                                              //JOptionPane.showInputDialog(null, link2);
    } else {
        JOptionPane.showMessageDialog(null,"We have a wide variety of Body kits and rims and other items to choose from.");
        JOptionPane.showMessageDialog(null,"Oh dear " + name + " it seems as if you don't own any cars according to my database, I will take you to the brand selection. Please note we only offer customisation on some models.");
    }
    
      // welcome to part 2 of the program this is where there is multiple nested if's hope you enjoy this part     
        how = JOptionPane.showInputDialog("1=Bmw 2=Nissan");
        where = Double.parseDouble(how);
        if(where == 1.0)
        {
       JOptionPane.showMessageDialog(null,"We have a selcted amount of models such as the M3 ,M8 and X5 M");   
       how = JOptionPane.showInputDialog("1=M3 2=M8 3=X5 M");
        where = Double.parseDouble(how);
       
     if(where == 1.0 )
        {
         JOptionPane.showMessageDialog(null,"This is a 4 door family sports car with a mighty twin-turbo 3.0-litre I6 with 425 hp engine capable of speeds up to 250 KM/H as well as having an impressive 0-100 time of just 4.3 seconds.");
         JOptionPane.showInputDialog("Congratulations you have won a free advanced driving lesson. Please tell us how you would like to improve on your driving skills.");
JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
         System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("R 1 200 000");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 5 year warranty for this vehicle.");
        }else{
        if(where == 2.0)
        {
            JOptionPane.showMessageDialog(null,"This is an fantastic gt set for the open roads and the track (this car has some additional parts for free please choose one  This car has a 4.4 liter twin turbo V8 with a top speed of 250 KM/H with a 0 to 100 time of just 3.3 seconds"); how = JOptionPane.showInputDialog("1=performance package 2=Rims 3=Body kit (wide body)");
        where = Double.parseDouble(how);
       
     if(where == 1.0 )
        {
         JOptionPane.showMessageDialog(null,"This increases the cars overall power resulting in a faster top speed we increasing the engines horsepower from 600 to 650");
       JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
         System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("R 2 900 361");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
        }else{
        if(where == 2.0)
        {
            JOptionPane.showMessageDialog(null,"These rims are mainly for the aesthetics of the car , improves traction as well.");
           JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
            System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("R 2 900 361");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
        }else{
           JOptionPane.showMessageDialog(null,"The body kit is used for better aerodynamics as well as aesthetics may increase weight.");
          JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
           System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
        System.out.println("R 2 900 361");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
        }
        }
        }else{
           JOptionPane.showMessageDialog(null,"The Bmw X5 M is a powerful family 4x4. This car has a high-revving 4.4-litre twin-turbo V8 with generates 600 hp in the X5 M with 617 hp in the Competition models. It has a 0-100 time of just 3.9 seconds for a full sized 4X4. ");
           JOptionPane.showMessageDialog(null,name + " We would like to offer you an upgrade to the Competition model wich will include free service plan for 3 years for an extra R 10"); 
           JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
           System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("R 2 000 000 + 10");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 4 year warranty for this vehicle.");
        }
        }
    } else {
        JOptionPane.showMessageDialog(null,"We have limited models such as the Gtr, 370Z and X-Trail");
        how = JOptionPane.showInputDialog("1=Gtr       2=370Z      3=X-Trail");
        where = Double.parseDouble(how);
       
     if(where == 1.0 )
        {
         JOptionPane.showMessageDialog(null,"This is a 2 door sports car fitted with the 3.8 L twin-turbocharged VR38DETT V6 developed by Nissan as well as having a fantastic Bose audio system with Active Noise Cancellation & Active Sound Control" +
" while having the highest top speed @ 315 km/h in our showroom currently.");
 JOptionPane.showMessageDialog(null,"Congratulations you have won a free part of your choise. Please select between our available options.");
       
       how = JOptionPane.showInputDialog("1=Performance package 2=New rims 3=Wide body kit");
        where = Double.parseDouble(how);
       
     if(where == 1.0 )
     
        {
         JOptionPane.showMessageDialog(null,"This increases the cars overall power resulting in a faster top speed from 315 km/h to 340 km/h"); 
JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
         System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("Total : R 2 500 500.50");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
        }else{
         
        if(where == 2.0)  
        {
        JOptionPane.showMessageDialog(null,"These rims are mainly for the aesthetics of the car , improves traction as well.");
        JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
            System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("Total : R 2 500 500.50");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
        }else{
           JOptionPane.showMessageDialog(null,"The body kit is used for better aerodynamics as well as aesthetics, will add extra weight.");
           JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly."); 
           System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println(" Total : R 2 500 500.50");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
        }
        }
        }else{
        if(where == 2.0)
        {
            JOptionPane.showMessageDialog(null,"This is a small but powerful 2 seater sports car that is fun to drive this has a 3.7 litre Nissan VQ V6 " +
"with a 6-speed close ratio manual gearbox " +
"resulting in a 0 – 100km/h in 5.3 seconds and a top speed of 253 km/h");
           
            JOptionPane.showMessageDialog(null,"We will give you an ecu at the value of R10 512. This will give you major performance upgrades such as a faster accleration 0 to 100 km/h in 3.3 seconds.");
       JOptionPane.showMessageDialog(null,"Thank you for upgrading your ecu hope to see you again."); 
       JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
       System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("Total: R760 512");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 5 year warranty for this vehicle.");
        }else{
           JOptionPane.showMessageDialog(null,"The Nissan X-Trail is a family 4x4 with smart features such as Intelligent Auto Headlights" +
"and Intelligent Lane Intervention " +
" and Intelligent 4x4 detection systems " +
"with an included Panoramic sunroof which is fun for the whole family including 7 seats.");
           JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your invoice shortly.");
         System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("Total : R 435 000");
         System.out.println("Thank you for your purchase " + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************");
         JOptionPane.showMessageDialog(null,"You will get a 7 year warranty for this vehicle.");
        }
        }
    }
        
        
        
        
        
        //part 3 of the program the end 
        
         JOptionPane.showMessageDialog(null,"Congratulations on purchasing your brand new car " + name + " hope you enjoy it.");
        JOptionPane.showMessageDialog(null,"Please rate your experience with us as we would love to recieve your feed back");
        JOptionPane.showInputDialog("Rate your experience with us " + name + ". On a scale of 1 to 10.");
         JOptionPane.showMessageDialog(null, name + " before you go we would like to thank you for choosing us as your dealership. We hope to see you soon good bye " + name + "." );
        
        
        
        
        
        
        
        
        
     
         






























//EXTRAS FOR THE PROGRAM. This is used for if i am lost and need help
        
        
        /* System.out.println("******************************************");
         System.out.println("Reciept");
         System.out.println("Generic car dealership ");
         System.out.println("26 safe avenue,1526");
         System.out.println("R 1000.50");
         System.out.println("Thank you for your purchase" + name);
         System.out.println("Enjoy your day");
         System.out.println("******************************************"); */
        
     /*how = JOptionPane.showInputDialog("1=M3 2=M8 3=X5");
        where = Double.parseDouble(how);
       
     if(where == 1.0 )
        {
         JOptionPane.showMessageDialog(null,"qwuwe");
        }else{
        if(where == 2.0)
        {
            JOptionPane.showMessageDialog(null,"fffffffffff");
        }else{
           JOptionPane.showMessageDialog(null,"zzzzzzzzzzzzz");
        }
        }*/
    
     
     
       //JOptionPane.showMessageDialog(null,"Thank you for your purchase We will send you your bill shortly.");
    
    
    //JOptionPane.showMessageDialog(null,"You will get a 3 year warranty for this vehicle.");
    
    
     
            
        
        
 
}
}
