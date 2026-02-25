//Cau 3
public class Main {
    public static void main(String[] args) {
        String str1 = "lis te";
        String str2 = "silent";
        int[] ascii1 = new int[26];
        int[] ascii2 = new int[26];
        String[] word1 = str1.trim().split("");
        for(String w : word1) if(!w.trim().isEmpty()) ascii1[w.charAt(0) - 'a']++;
        String[] word2 = str2.trim().split("");
        for(String w : word2) if(!w.trim().isEmpty()) ascii2[w.charAt(0) - 'a']++;
        boolean check = true;
        for(int i = 0; i < 26; i++) if(ascii1[i] != ascii2[i]) check = false;
        if(check) System.out.println("Hai chuỗi là Anagram");
        else System.out.println("Hai chuỗi không phải là Anagram");
    }
}