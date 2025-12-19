import java.util.ArrayList;

public class TheatreTimetable {
    ArrayList<Theatre> a;

    TheatreTimetable()
    {
        a=new ArrayList<Theatre>();
    }

    void add(Theatre t)
    {
        a.add(t);
    }

    void del(String title)
    {
        int p=-1;
        for (int i=0; i<a.size(); i++)
            if (title.equalsIgnoreCase(a.get(i).getTitle())) p=i;
        if (p>-1)
        {
            a.remove(p);
            System.out.println("Удалена постановка "+title);
        }
        else System.out.println("Такой постановки нет");
    }

    void print()
    {
        for (int i=0; i<a.size(); i++) System.out.println(a.get(i).toString());
    }

    void sortByTitle()
    {
        a.sort(Theatre.TitleComp);
    }

    void sortByDate()
    {
        a.sort(Theatre.DateComp);
    }

    void sortByDuration()
    {
        a.sort(Theatre.DurationComp);
    }
}
