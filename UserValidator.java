public class UserValidator {
    
    // ❌ VULNERABLE - Logic Error: impossible condition
    public static void checkUserAge(int age) {
        if (age < 18) {
            System.out.println("Utilisateur mineur");
        } else if (age < 18) {  // ❌ Cette condition ne sera JAMAIS vraie !
            System.out.println("Condition impossible");
        } else {
            System.out.println("Utilisateur majeur");
        }
    }
}