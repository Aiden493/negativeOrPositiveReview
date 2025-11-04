import java.util.Scanner;// import scanner class for reading files
import java.io.File;// import file class for reading files
import java.util.HashMap;// import hashmap class for storing key value pairs
import java.util.ArrayList;// import arraylist class for storing lists of items
import java.util.Random;// import random class for generating random number or words
import java.io.*;// import all classes in java.io package for file handling

/**
 * Class that contains helper methods for the Review Lab
 **/
public class Review {// the class is called review and is the main class of the program it is called review because the file is name reveiw 
  
  private static HashMap<String, Double> sentiment = new HashMap<String, Double>();// a new hashmap that maps words to their sentiment values and is private varuble only available in that scope
  private static ArrayList<String> posAdjectives = new ArrayList<String>();// a new arraylist that contains positive adjectives and is private varuble and is only available in that scope
  private static ArrayList<String> negAdjectives = new ArrayList<String>();// a new array list that cantains negative adjectives and is private varuble and is onlt available in that scope 
 
  
  private static final String SPACE = " ";// a constant string that contains a space character and is private varuble only available in that scope
  
  static{// static block that runs when the class is loaded and is used to initialize the static varubles above 
    try {// try command to read in the sentiment values from cleanSentiment.csv
      Scanner input = new Scanner(new File("cleanSentiment.csv"));// scanner that reads in the file cleanSentiment.csv
      while(input.hasNextLine()){// while loop that runs while there are more lines to read in the file 
        String[] temp = input.nextLine().split(",");// splits each line into an array of strings at the comma
        sentiment.put(temp[0],Double.parseDouble(temp[1]));// puts the word and its sentiment value into the hashmap
        //System.out.println("added "+ temp[0]+", "+temp[1]);
      }
      input.close();// closes the scanner
    }
    catch(Exception e){// catch command that catches any exceptions that occur while reading in the file 
      System.out.println("Error reading or parsing cleanSentiment.csv");// prints an error message if there is an exception
    }
  
  
  //read in the positive adjectives in postiveAdjectives.txt
     try {// try command to read in the positive adjectives from positiveAdjectives.txt
      Scanner input = new Scanner(new File("positiveAdjectives.txt"));// scanner that reads in the file positiveAdjectives.txt
      while(input.hasNextLine()){// while loop that runs while there are more lines to read in the file
        String temp = input.nextLine().trim();// reads in each line and trims any whitespace
        System.out.println(temp);// prints the positive adjective to the console
        posAdjectives.add(temp);// adds the positive adjective to the arraylist
      }
      input.close();// closses the scanner
    }
    catch(Exception e){// catch command that catches any exceptions that occur while reading in the file 
      System.out.println("Error reading or parsing postitiveAdjectives.txt\n" + e);// print an error message if there is an exception
    }   
 
  //read in the negative adjectives in negativeAdjectives.txt
     try {// try command to read in the negative adjectives from negativeAdjectives.txt
      Scanner input = new Scanner(new File("negativeAdjectives.txt"));// scanner that reads in the file negativeAdjectives.txt
      while(input.hasNextLine()){// while loop that runs while there are more lines to read in the file 
        negAdjectives.add(input.nextLine().trim());// reads in each line, trims any whitespace, and adds the negative adjective to the array list
      }
      input.close();// closes the scanner
    }
    catch(Exception e){// catch command that catches any exceptions that occur while reading in the file 
      System.out.println("Error reading or parsing negativeAdjectives.txt");// prints an error message if there is an exception
    }   
  }
  
  /** 
   * returns a string containing all of the text in fileName (including punctuation), 
   * with words separated by a single space 
   */
  public static String textToString( String fileName )// method that takes in a file name and returns a string ciontaining all of the text in the file with words seperated by a single space
  {  
    String temp = "";// initializes an empty string to store the text from the file 
    try {// try command to read in the file 
      Scanner input = new Scanner(new File(fileName));// scanner that reads in the file 
      
      //add 'words' in the file to the string, separated by a single space
      while(input.hasNext()){// while loop that runs while there are more words to read in the file 
        temp = temp + input.next() + " ";// adds each word to the string with a space in between
      }
      input.close();// closes the scanner
      
    }
    catch(Exception e){// catch command that catches any exceptions that occur while reading in the file 
      System.out.println("Unable to locate " + fileName);// print an error message if there is an exception
    }
    //make sure to remove any additional space that may have been added at the end of the string.
    return temp.trim();// returns the string with any leading or trailing whitespace removed 
  }
  
  /**
   * @returns the sentiment value of word as a number between -1 (very negative) to 1 (very positive sentiment) 
   */
  public static double sentimentVal( String word )// method that takes in a word and returns its sentiment value as a double between -1 and 1
  {
    try
    {
      return sentiment.get(word.toLowerCase());// returns the sentiment value of the word from the hashmap, converting the word to lowercase to ensure it matches the key in the hashmap
    }
    catch(Exception e)// catch command that catches any exceptions that occur while getting the sentiment value 
    {
      return 0;// returns 0 if there is an exception
    }
  }
  
  /**
   * Returns the ending punctuation of a string, or the empty string if there is none 
   */
  public static String getPunctuation( String word )// method that takes in a word and returns its ending punctuation as a string
  { 
    String punc = "";// initalizes an empty string to store the punctuation
    for(int i=word.length()-1; i >= 0; i--){// for loop that iterates through the word backwards 
      if(!Character.isLetterOrDigit(word.charAt(i))){// if the character is not a letter or digit, it is punctuation
        punc = punc + word.charAt(i);// adds the punctuation to the string 
      } else {// else
        return punc;// returns the punctuation string
      }
    }
    return punc;// returns the punctuation string 
  }
  
  /** 
   * Randomly picks a positive adjective from the positiveAdjectives.txt file and returns it.
   */
  public static String randomPositiveAdj()
  {
    int index = (int)(Math.random() * posAdjectives.size());
    return posAdjectives.get(index);
  }
  
  /** 
   * Randomly picks a negative adjective from the negativeAdjectives.txt file and returns it.
   */
  public static String randomNegativeAdj()
  {
    int index = (int)(Math.random() * negAdjectives.size());// generates a random index between 0 and the size of the negAdjectives arraylist 
    return negAdjectives.get(index);// returns the negative adjective at the random index
    
  }
  
  /** 
   * Randomly picks a positive or negative adjective and returns it.
   */
  public static String randomAdjective()
  {
    boolean positive = Math.random() < .5;// generates a random boolean value to determine if the adjective should be positive or negative 
    if(positive){// if the boolean is true
      return randomPositiveAdj();// returns a random positive adjective
    } else {// else
      return randomNegativeAdj();// returns a random negative adjective 
    }
  }
}
