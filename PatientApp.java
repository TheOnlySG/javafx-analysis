/*
main class --> PatientApp
1) Implement the Patient class outside PatientApp --------DONE
-static patient list
-add patients from csv to the list
2) Methode for Descriptive Analysis using apache math3
-get median mean and deviation from the patients list
3) use javafx for Graphing
-patients vs BP
*/
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


//for statistics
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;

//for stage

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import jdk.jfr.Category;




class Patient{
    String name;
    int age;
    int bloodPressure;
    int heartRate;

    Patient(String name,int age ,int heartRate,int bloodPressure){
        this.name = name;
        this.age = age;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
    }
}

public class PatientApp extends Application{
    
    static List<Patient> patients = new ArrayList<>();

    static void statistics(){
        
        DescriptiveStatistics age = new DescriptiveStatistics();
        DescriptiveStatistics bp = new DescriptiveStatistics();
        DescriptiveStatistics hr = new DescriptiveStatistics();

        for(Patient p:patients){
            age.addValue(p.age);
            bp.addValue(p.bloodPressure);
            hr.addValue(p.heartRate);
        }

        System.out.println("mean Age : " + age.getMean());
        System.out.println("median bp : " + bp.getPercentile(50));
        System.out.println("std dev heartRate : " + hr.getStandardDeviation());
    }
    public static void main(String args[]){
        try(BufferedReader br = new BufferedReader(new FileReader("patients.csv"))) {
            
            String line ; 
            br.readLine();


            while((line = br.readLine()) != null){
                
                String[] d = line.split(",");

                Patient p = new Patient(d[0] , Integer.parseInt(d[1]) , Integer.parseInt(d[2])
                , Integer.parseInt(d[3]));

                patients.add(p);
            }

        } catch (Exception e) {
            System.out.println(e);
        }       


        //statistics

        statistics();


        //charts

        launch(args);
    }

    @Override
    public void start(Stage stage){
        
        CategoryAxis x = new  CategoryAxis();
        NumberAxis y = new NumberAxis();

        BarChart<String,Number> chart = new BarChart<>(x,y);

        XYChart.Series<String,Number> series = new XYChart.Series<>();

        for(Patient p:patients){
        series.getData().add(
                new XYChart.Data<>(p.name, p.bloodPressure)
            );
        }

        chart.getData().add(series);

        Scene scene = new Scene(chart , 500 ,  500);

        stage.setScene(scene);
        stage.setTitle("Name vs BloodPressure");

        stage.show();
    }
}