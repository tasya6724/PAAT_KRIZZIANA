
import java.util.*;
class User {
private String username;
private String role;
public User(String username, String role) {
this.username = username;
this.role = role;
}
public String getUsername() {
return username; }
public String getRole() { return role; }
}
class PermissionManager {
public String getPermissions(String role) {
switch(role.toLowerCase()) {
case "student": return "VIEW ONLY";
case "teacher": return "VIEW + EDIT";
case "admin": return "FULL ACCESS";
default: return "NO PERMISSION";
}
}
}
class SecurityLayer {
public boolean passwordCheck(String
inputPassword, String correctPassword) {
return
inputPassword.equals(correctPassword);
}
public boolean twoFactorCheck() {
Random rand = new Random();
int code = rand.nextInt(900000) + 100000;
System.out.println("2FA code: " + code);
Scanner sc = new Scanner(System.in);
System.out.print("Enter 2FA code: ");
int entered = sc.nextInt();
return entered == code;
}
public boolean intrusionDetection(String
action, String role) {
if (action.equalsIgnoreCase("delete")
&& !role.equalsIgnoreCase("admin")) {
System.out.println("Intrusion Blocked:Unauthorized DELETE attempt.");
return false;
}
return true;
}
}
public class Main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
PermissionManager pm = new
PermissionManager();
SecurityLayer sl = new SecurityLayer();
String correctPassword = "password";
System.out.print("Enter username: ");
String username = sc.nextLine();
System.out.print("Enterrole(student/teacher/admin): ");
String role = sc.nextLine();
User user = new User(username, role);
System.out.print("Enter password: ");
String pass = sc.nextLine();
if (!sl.passwordCheck(pass, correctPassword)) {
System.out.println("Incorrect Password. Access Denied.");
return;
}
if (!sl.twoFactorCheck()) {
System.out.println("2FA Failed. Access Denied.");
return;
}
String permission =
pm.getPermissions(role);
System.out.println("\nLogin Successful");
System.out.println("User: " + username);
System.out.println("Role: " + role);
System.out.println("Permissions: " +
permission);
System.out.print("\nEnter an action(view/edit/delete): ");
String action = sc.nextLine();
if (!sl.intrusionDetection(action, role))
return;
System.out.println("Action '" + action + "' executed successfully.");
}
}