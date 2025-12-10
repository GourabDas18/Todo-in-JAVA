package org.example.Controller;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.Model.Todo;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Controller {
    public static String file_path = "src/main/resources/DB/db.json";
    private final Scanner scanner;

    public Controller(Scanner scanner) {
        this.scanner = scanner;
    }

    private Map<String,Object> getDB(){
        Map<String, Object> db = new HashMap<String,Object>();
        try {
            String dbString = Files.readString(Paths.get(file_path));
            ObjectMapper objectMapper = new ObjectMapper();
             db = objectMapper.readValue(dbString, new TypeReference<Map<String, Object>>() { });
             return  db;
        } catch (Exception e) {
            return db;
        }
    }


    public void makeNewTodo() {
        System.out.println("Give name : ");
        String name = scanner.nextLine();

        System.out.println("Give description : ");
        String description = scanner.nextLine();

        Todo todo = new Todo(name,description);
        try {
            Map<String,Object> db = this.getDB();

            if(db.get("data") instanceof List){
                List<Map<String,Object>> data = (List<Map<String,Object>>) db.get("data");
                data.add(todo.toJSON());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            String modData = objectMapper.writeValueAsString(db);
            Files.writeString(Paths.get(file_path),modData);
            System.out.println("Successfully added!");
        } catch (NoSuchFieldError | IOException e) {
            System.out.println("Unable to find DB");
        }
    }

    private void updateDB(Map<String,Object> db) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String modData = objectMapper.writeValueAsString(db);
            Files.writeString(Paths.get(file_path), modData);
            System.out.println("Successfully updated!");
        }catch (IOException e){
            System.out.println("Error in update Todo");
            return;
        }
    }

    public void getTodoList() {
        try {
            Map<String,Object> db = this.getDB();
            StringBuffer stringBuffer = new StringBuffer("----- Todos -----\n");
            if(db.get("data") instanceof List){
                List<Map<String,Object>> data = (List<Map<String,Object>>) db.get("data");
                AtomicInteger i = new AtomicInteger(0);
                data.forEach((d)->{
                   int x = i.incrementAndGet();
                    stringBuffer.append("| ").append("(").append(Integer.toString(x)).append(") ").append(d.get("name")).append("        ").append(d.get("isDone").equals(true)  ? "✔":"x").append("\n").append("| --->").append("  ").append("##").append("  ").append(d.get("description")).append("\n");
                    stringBuffer.append("--------------------\n");
                 });
            }

            System.out.println(stringBuffer.toString());
        } catch (NoSuchFieldError e) {
            System.out.println("Unable to find DB");
        }
    }

    public void updateTodo() {
        System.out.println("--------- Select a Todo from the list --------");
        getTodoList();
        System.out.print("\nEnter the ID :  ");
        int index = scanner.nextInt();
        Map<String,Object> db = getDB();
        if(db.get("data") instanceof  List){
            List<Map<String,Object>> data = (List<Map<String,Object>>) db.get("data");
            if(data.get(index - 1) !=null){
                Map<String,Object> item = data.get(index - 1);
                System.out.println(">---- Select an action ----<\n1. Mark as done ✔\n2. Mark as not done x\n3. Update Info");
                int updateIndex = scanner.nextInt();
                switch (updateIndex){
                    case 1:
                        item.put("isDone",true);
                        updateDB(db);
                        break;
                    case 2:
                        item.put("isDone",false);
                        updateDB(db);
                        break;
                    case 3:
                        System.out.print("Enter description : ");
                        String description = scanner.nextLine();
                        item.put("description",description);
                        updateDB(db);
                        break;
                    default:
                        break;
                }

            }else{
                System.out.println("No item found");
                return;
            }
        }
    }

    public void deleteTodo(){
        getTodoList();
        System.out.print("Give Serial No of the item to delete : ");
        try {
            int index = scanner.nextInt();
            Map<String, Object> db = this.getDB();
            if (db.get("data") instanceof List) {
                List<Map<String, Object>> data = (List<Map<String, Object>>) db.get("data");
                data.remove(index - 1);
                System.out.println("Delete successfully");
                updateDB(db);
            }
        } catch (InputMismatchException e) {
            System.out.println(" Given serial no is not valid!");
            return;
        }
    }

}
