/*
code to create new file
import java.io.File;

import  java.io.IOException;
public class File_Handling_1 {
    public static  void main(String[] args){
        File myFile = new File("myfile.txt");
        try{
            myFile.createNewFile();
        }catch (IOException e){
            System.out.println("Unable to create this file");
            e.printStackTrace();
        }
    }
}
*/
/*
//code to write to file
import java.io.File;
import java.io.FileWriter;
import  java.io.IOException;
public class File_Handling_1 {
    public static  void main(String[] args){
     try {
     FileWriter fwrite = new FileWriter("myfirst.txt");
     fwrite.write("This is our first file from this java course");
     fwrite.close();//close fridge
     }catch(IOException e){
     e.printStackTrace();
     }

    }
}
*/

/*
//Reading to a file
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class File_Handling_1 {
    public static void main(String[] args){
        File myFile = new File("myfirst.txt");
        try{
            Scanner sc = new Scanner(myFile);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }


      delete the file
      File myFile = new File("myfirst.txt");
      if(myfirst.delete()){
      System.out.println("I have deleted: " + myFile.getName());
      }else{
      System.out.println("Some problem occurred while deleting");
      }

    }
}



File Handling :- File handling is used to create, read, write, and update files stored on the system. In simple words it helps a program store data permanently

we use file handling to:
save data permanently
read data later

Basic operations in File Handling
1) create a file
2) Write into file
3) Read from file
4) Append / Update file
5) Delete file

Important classes in java
File -> create/ delete File
FileWriter -> write data
FileReader -> read data
BufferedReader -> read efficiently
BufferedWriter -> write efficiently

Interview
File handling in java is used to perform operations like creating, reading, writing, and deleting files. It helps in storing data permanently in the system. Java provides classes like File, FileWriter, and BufferReader to handle files efficiently. It also Supports exception handling to manage errors during file operations.


*/

