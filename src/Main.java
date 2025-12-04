//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        ContactManager manager = new ContactManager();
        Scanner input = new Scanner(System.in);

        manager.readContacts();
        while(true){
            try{
                System.out.println("******Contacts******");
                System.out.println("1. Add Contacts");
                System.out.println("2. View Contact");
                System.out.println("3. Delete Contact");
                System.out.println("4.Exit");
                System.out.println("Enter your option : ");
                int choice = input.nextInt();
                input.nextLine();
                switch(choice){
                    case 1: manager.AddContact(input);
                    break;
                    case 2: manager.viewContacts();
                    break;
                    case 3: manager.deleteContact(input);
                    break;
                    case 4: System.out.println("Bye");
                    input.close();
                    return;
                    default:System.out.println("Invalid choice");
                }
            }catch(Exception e){
                System.out.println("Something went wrong");
                input.nextLine();
            }
            }
        }
    }
