package com.example.demo.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryFileUtil {

    public static String folder = "data";

    static {
        File f = new File(folder);
        if(f.exists() == false){
            f.mkdir();
        }
    }

    public static List load(String name){
        List list = new ArrayList();
        try{
            File file = new File(folder+"/"+name);
            if(file.exists()){
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
                list = (List) ois.readObject();
                ois.close();
            }
        }catch(Exception e){
            System.out.println("load error: "+name);
        }
        return list;
    }

    public static void save(String name, List list){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(folder+"/"+name));
            oos.writeObject(list);
            oos.close();
        }catch(Exception e){
            System.out.println("save error: "+name);
        }
    }
}
