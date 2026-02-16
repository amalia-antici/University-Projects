package interpreter;
import interpreter.commands.Command;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class TextMenu {
    private Map<String, Command> commands;
    public TextMenu()
    {
        commands=new HashMap<>();
    }
    public void addCommand(Command c)
    {
        commands.put(c.getKey(),c);
    }
    private void printMenu()
    {
        for (Command command: commands.values())
        {
            String line=String.format("%4s: %s", command.getKey(), command.getDescription());
            System.out.println(line);
        }
    }
    public void show()
    {
        Scanner sc=new Scanner(System.in);
        while (true)
        {
            printMenu();
            System.out.print("Input the option: ");
            String key=sc.nextLine();
            Command cmd=commands.get(key);
            if(cmd==null)
            {
                System.out.println("Invalid option");
                continue;
            }

            cmd.execute();
        }
    }
}
