package Trabalho1.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Fileutil {

    public static List<String> readLines(String filePath) throws IOException {

        List<String> rows = new ArrayList<String>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String r;
            while ((r = br.readLine())!= null){
                rows.add(r);
            }
        }
        return rows;
    }
    public static void writeLines(String filePath, List<String> rows)throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            for(String r: rows){
                writer.write(r);
                writer.newLine();
            }
        }
    }
    public static void writeText(String filePath, String text)throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            for(String r: rows){
                writer.write(r);
                writer.newLine();
            }
        }
    }
    
}
