import java.util.Scanner;


public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Scanner scL=new Scanner(System.in);
        TheatreTimetable tt= new TheatreTimetable();
        System.out.println("Введите кол-во постановок:");
        int n=sc.nextInt();
        for (int j=0; j<n; j++) {
            System.out.println("Введите название постановки:");
            String title = scL.nextLine();
            System.out.println("Введите через пробел день, месяц и длительность (в минутах) данной постановки:");
            int d = sc.nextInt();
            int m = sc.nextInt();
            try {
                Date date = new Date(d, m);
                int dur = sc.nextInt();
                Theatre t = new Theatre(title, dur, date);
                tt.add(t);
            } catch (InvalidDate e) {
                System.out.println(e.getMessage());
            }

        }
        tt.sortByTitle();
        tt.print();
        tt.sortByDate();
        tt.print();
        tt.sortByDuration();
        tt.print();
    }
}
