import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LevelLoader {

    public static List<Rock> loadLevel(String filepath){
        List<Rock> rocks = new ArrayList<>();
        try{
            Scanner sc = new Scanner(new FileReader(filepath));
            int y = 0;
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                for(int x = 0; x < line.length(); ++x){
                    if(line.charAt(x) == 'R'){
                        rocks.add(new Rock(x,y));
                    }
                }
                y++;
            }
            sc.close();
        } catch (FileNotFoundException e ){
            JOptionPane.showMessageDialog(null, "A pálya nem található.\n");
        }
        return rocks;
    }
}
