import java.io.File;
import java.util.Scanner;
public class TempReaderRunner{
    
    
    /*
      Read the file into String array
      
   
   
   */
    
    public static void main (String []agrs)
        {
            
            //read file into string array
            File myFile = new File("temps.csv");
           
            
            
            try {
                //prompt user to enter month as integer (1 -12 )
               
                 boolean loop = true;
                 while(loop)
                 {
                     
                    System.out.println("Enter a given month as an integer (1-12) or type 0 to exit");
                    Scanner month = new Scanner(System.in);
                    int input = month.nextInt();
                    
                 
                     if (input == 0 )
                     {
                         System.out.println("Good bye...");
                         loop = false;
                         break;
                         
                     }
                     else if((input>= 1 ) && (input <= 12))
                     {
                          //good input
                          System.out.println("you have entered " + input);
                          TemperatureReader temperatureReader = new TemperatureReader(myFile);
                          temperatureReader.readFile(input);
                          temperatureReader.getGreatestChange();
                          double[] sortedTempData = temperatureReader.sortTemperature();
                          
                           
                          File sortedTempFile = new File("sortedTemperature.csv");
                          temperatureReader.writeToFile(sortedTempData,sortedTempFile);
                          
                          double[] sortedTempDataFromFile = temperatureReader.readTempFile(sortedTempFile);
                          
                          System.out.println("Mean: " + temperatureReader.getMean(sortedTempDataFromFile));
                          System.out.println("Median: " + temperatureReader.getMedian(sortedTempDataFromFile));
                          System.out.println("Mode: " + temperatureReader.getMode(sortedTempDataFromFile));
                          
                     }
                     else
                     {
                          System.out.print("you have entered wrong input "); 
                     }
            // bad input
                 }
                
            }catch(Exception e){
                System.out.println("An error has occured: " + e);
            }        
        
            
        }
}