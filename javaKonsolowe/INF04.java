import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj wyraz: ");
        String wyraz = sc.nextLine();
        System.out.println("Liczba samogłosek: " + obliczSamogloski(wyraz));

        System.out.println("Wyraz bez powtórzeń: " + usunPowtorzenia(wyraz));
    }

    public static int obliczSamogloski(String tekst){
        int licznik = 0;
        char[] tab = tekst.toCharArray();

        if(tekst.trim() == "" || tekst == null){
            return 0;
        }

        for(int i=0;i<tab.length;i++){
            if(String.valueOf(tab[i]).matches("[aąeęioóuyAĄEĘIOÓUY]")){
                licznik++;
            }
        }
        return licznik;
    }

    public static String usunPowtorzenia(String tekst){
        if(tekst.trim() == "" || tekst == null){
            return "0";
        }


        StringBuilder sb = new StringBuilder();
        for (char c : tekst.toCharArray()) {
            sb.append(c);
        }

        for(int i=0;i<sb.length()-1;i++){
            if(sb.charAt(i) == sb.charAt(i+1)){
                sb.deleteCharAt(i);
                i--;
            }
        }

        String nowyTekst = sb.toString();
        return nowyTekst;
    }
}
