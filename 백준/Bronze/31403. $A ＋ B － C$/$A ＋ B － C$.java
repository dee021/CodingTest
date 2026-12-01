import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String a = br.readLine(), b = br.readLine();
        int ab = Integer.parseInt(a)+Integer.parseInt(b), c = Integer.parseInt(br.readLine());
        System.out.println(ab-c);
        System.out.println(Integer.parseInt(a+b)-c);
        br.close();
    }
}