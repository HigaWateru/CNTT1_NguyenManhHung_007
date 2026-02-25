// Cau 1 Phan 2
public class Main {
    public static void checkMail (String str) {
        if (str.isEmpty()) System.out.println("Nội dung nhập bị bỏ trống");
        else {
            if(str.matches("^\\w+@\\w+\\.\\w+")) System.out.println("Email hợp lệ");
            else System.out.println("Email không hợp lệ");
        }
    }
    public static void main(String[] args) {
        String str = "abc@gmail.com";
        checkMail(str);
    }
}