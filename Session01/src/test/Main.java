package test;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        try{
            FileReader fileReader = new FileReader("data.txt");
        }catch(FileNotFoundException fnfe){
            System.out.println("Không tìm thấy file");
        }
    }
}
