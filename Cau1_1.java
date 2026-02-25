// Cau 1 Phan 1
public class Main {
    public static void main(String[] args) {
        String str = "  lap trinh java";
        str = str.trim();
        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();
        for(String w : words) {
            char c = Character.toUpperCase(w.charAt(0));
            w = w.replace(w.charAt(0), c);
            result.append(w + " ");
        }
        System.out.println(result);
    }
}
