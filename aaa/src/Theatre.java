import java.util.Comparator;

public class Theatre  {
    String title;
    int duration;
    Date date;
    Theatre(String title, int duration, Date date)
    {
        this.title=title;
        this.date=date;
        this.duration=Math.abs(duration);

    }

    @Override
    public String toString() {
        return "Постановкa: "+title+" "+date.toString()+" Длительность: "+duration+" мин.";
    }

    public String getTitle() {
        return title;
    }

    public Date getDate() {
        return date;
    }

    public int getDuration() {
        return duration;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public static Comparator<Theatre> TitleComp = new Comparator<Theatre>() {
        @Override
        public int compare(Theatre o1, Theatre o2) {
            return o1.getTitle().compareTo(o2.getTitle());
        }
    };

    public static Comparator<Theatre> DateComp = new Comparator<Theatre>() {
        @Override
        public int compare(Theatre o1, Theatre o2) {
            int a=o1.getDate().getMonth()-o2.getDate().getMonth();
            if (a==0) return o1.getDate().getDay()-o2.getDate().getDay();
            else return a;
        }
    };

    public static Comparator<Theatre> DurationComp = new Comparator<Theatre>() {
        @Override
        public int compare(Theatre o1, Theatre o2) {
            return o1.getDuration()-o2.getDuration();
        }
    };

}
