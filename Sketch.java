import processing.core.PApplet;
import java.util.Scanner; // java.util.*;

public class Sketch extends PApplet {

    Scanner scanner = new Scanner(System.in);
    String fullName = ""; // String name;
    String pronouns = "";
    String firstName = "";
    String lastName = "";

    public void settings() {
        size(600, 600);
    }

    public void setup() {
        background(220);
        System.out.println("Enter your full name(first and last, seperated by a space): ");
        fullName = scanner.nextLine();
        System.out.println("Enter your pronouns: (Ex: he/him)");
        pronouns = scanner.nextLine();
        
    }

    public void draw() {
        frameRate(2);
        alphaColor();
        rect(0,0,600,200,10);
        rect(0,450,600,150,10);
        //drawing rectanges done

        //System.out.println(mouseX+","+mouseY);
        //text stuff starts
        textSize(80);
        fill(0);
        text("Hello",199,75);
        textSize(40);
        text("my name is",190,120);
        indexer(fullName);//calls index method
        proColor();//calls proColor method
        textSize(50);
        capital();//calls capital method
        text(fullName,120,250);
    } 
    /*name is indexer
    *purpose is to find the first and last name through index
    *inputs are just a string
    *output is none
    */
    public void indexer(String n){
        int space2Index = n.indexOf(" ");
        firstName = n.substring(0,space2Index);
        lastName = n.substring(space2Index+1);
    }
    /*name is capital
    *purpose is to capitalize the first and last names first index
    *input none
    *output none
    */
    public void capital(){
        firstName = (firstName.substring(0,1)).toUpperCase()+firstName.substring(1);
        lastName = (lastName.substring(0,1)).toUpperCase()+lastName.substring(1);
        fullName = firstName + " "+ lastName;
    }
    /*name is alpha color(like alphabetical color)
    *purpose is to fill the rectangles color
    *input is none
    *output is none
    */
    public void alphaColor(){
        if ( firstName.compareTo(lastName) < 0){
            fill(173,216,230);
        }
        else{
            fill(144,238,144);
        }
    }

    /*name is pro color(like pronoun color)
    *purpose is to changle the text color based on the persons pro nouns
    *input none
    *output none
    */
    public void proColor(){
        pronouns = pronouns.toLowerCase();//make all pronouns lower case
        if (pronouns.equals("he/him")){
            fill(0,0,255);
        }
        else if(pronouns.equals("she/her")){
            fill(255,105,180);
        }
        else if(pronouns.equals("they/them")){
            fill(128,0,128);
        }
    }
}
