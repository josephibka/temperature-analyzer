import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;
import java.lang.Math;
import java.io.PrintWriter;// used to print data to file or consol

public class TemperatureReader {
   private File  temperatureFile;
   private String[]  temperatureValues;
   private double[]  selectedMonthValues;
   
   
   
   public TemperatureReader(File tempFile)
   {
       temperatureFile = tempFile;
   }

   
   public void readFile(int month)
   {
    //get month record value
      try 
      {
          int recordCount = getNoofRecordsInFile();
          selectedMonthValues = new double[recordCount];
          Scanner myReader = new Scanner(temperatureFile);
          int count = 0;
          while (myReader.hasNextLine()) {
            String data = myReader.nextLine();
            //System.out.println("data => " + data);
            temperatureValues = data.split(",");
            //skip the header or first line in the file
            if (count > 0) {
            
              if ( isNumeric(temperatureValues[month]))
              {
                selectedMonthValues[count] = Double.parseDouble(temperatureValues[month]);
              }
            }
            count++;
                       
          }
          
          
          
          myReader.close();
        } catch (FileNotFoundException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
        
   }
   
   public static boolean isNumeric(String str) {
    if (str == null) {
        return false;
    }
    try {
        double d = Double.parseDouble(str); // converts string double
    } catch (NumberFormatException nfe) {
        return false;
    }
    return true;
}
   
   public int getNoofRecordsInFile()
   {
      int recordCount = 0;
      try 
      {
          Scanner myReader = new Scanner(temperatureFile);
          while (myReader.hasNextLine()) {
            String data = myReader.nextLine();
            recordCount++;
                       
          }
          myReader.close();
        } catch (FileNotFoundException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
        
        return recordCount;
        
   } 
   
   
   public void getGreatestChange(){
       //printing greatest change to console
       double a, b, c;
       //double first, second, third = 0.0;
       double first = 0.0;
       double second = 0.0;
       double third = 0.0;
       
       double maxDifference = 0.0;
       
       for (int i=1; i < selectedMonthValues.length-2; i++) {
           
           a= selectedMonthValues[i];
           b= selectedMonthValues[i+1];
           c= selectedMonthValues[i+2];
          
           double difference = Math.round(Math.abs(c - b) + Math.abs(b - a));
           
           if (Double.compare(difference,maxDifference) > 0){
               first = a;
               second = b;
               third = c;
               //System.out.println( difference +  ", " +  maxDifference +  "  Greater");
               maxDifference = difference;
           }
         
       }
       
       System.out.println( "(" + first +  "," +  second + "," + third  +  ") Change: " + maxDifference + " degrees" );
       
   }
   
   
   public double[] sortTemperature(){
       // sort tempture using math.min/max only
       double maxTemp = selectedMonthValues[1];
       double minTemp = selectedMonthValues[1];
     
       for (int i=1; i < selectedMonthValues.length; i++) {
           
            for (int j=i+1; j < selectedMonthValues.length; j++) {
                    maxTemp = Math.max(selectedMonthValues[i], selectedMonthValues[j]);
                    minTemp = Math.min(selectedMonthValues[i], selectedMonthValues[j]);
                    selectedMonthValues[i] = minTemp;
                    selectedMonthValues[j] = maxTemp;
            }
         
       }
       
       return selectedMonthValues;
   }
   
   
   // get sorted temperature
   public double getMean(double[] sortedTemperature){
       double total = 0.0D;
       int count = 1;
        for (count=1; count < sortedTemperature.length; count++) 
        {
            
            total = Double.sum(total,sortedTemperature[count]);
            
        }
        
        double average = Math.round(total/count);
       
       return average;
   }
   
   
   public double getMode(double[] sortedTemperature){
       //get mode value
       int maxCount = 0;
       int count = 0;
       double mode = 0.0D;
      
       
        for (int i=1; i < sortedTemperature.length; i++) 
        {
            
           count = 0;
           for (int j=1; j < sortedTemperature.length; j++){

               if (Double.compare(sortedTemperature[i],sortedTemperature[j]) == 0){
                   count++;
               }
               
               if(count > maxCount){
                   mode = sortedTemperature[i];
                   maxCount = count;
               }
           }
            
        }
        
       return mode;
   }
   
     // get median value
   public double getMedian(double[] sortedTemperature){
        double median;
        int count = sortedTemperature.length;  //array element count
    
        
        //check if the count is odd
        if(count%2 != 0) {
            median = sortedTemperature[count/2];
        }else{
            median = (sortedTemperature[(count - 1)/ 2] + sortedTemperature[count/ 2])/2;
        }
            
         return median;
   }
   
   
   public void writeToFile(double[] tempData,File sortedTempFile )  {
            
             try{

                 PrintWriter pw = new PrintWriter(sortedTempFile);
    
                 for (int i = 1; i < tempData.length; i++) {
                    pw.print(tempData[i]);
                    if (i < tempData.length - 1){
                         pw.print(",");
                    }
    
                 }
    
                 pw.close();
             
             }catch (FileNotFoundException e) {
                  e.printStackTrace();
             }
   }
   
   //read temp file
  public double[] readTempFile(File sortedTempFile)
   {
     //System.out.println("reading temp file");   
     double[] selectedTempValues = null;
     String[]  tempValues = null;
      try 
      {
         
          Scanner myReader = new Scanner(sortedTempFile);
          int count = 0;
          if (myReader.hasNextLine()) {
             String data = myReader.nextLine();
             tempValues = data.split(",");
          }
          myReader.close();
        } catch (FileNotFoundException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
        selectedTempValues = new double[tempValues.length];
        if (tempValues != null){
            for (int i = 0; i < tempValues.length; i++) {
                selectedTempValues[i] = Double.parseDouble(tempValues[i]);
            }
        }
        
        
        return selectedTempValues;
   }
 
   
   public void displaySelectedMonthValues(){
       //display month values
       if (selectedMonthValues != null){
           
       
            for (int i=1; i < selectedMonthValues.length; i++)
           {
               
              System.out.println(selectedMonthValues[i]);
               
             
           }
       
       }
   }
   
}