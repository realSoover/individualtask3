public class Date {
    int day, month;
    Date(int day, int month) throws InvalidDate
    {
        if (day<0||month<0||month>12||day>InvalidDate.m[month-1]) throw new InvalidDate("Некорректная дата");
        this.day=day;
        this.month=month;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    @Override
    public String toString() {
        String s="";
        if (day<10) s+="0"+day+".";
        else s+=day+".";
        if (month<10) s+="0"+month;
        else s+=month;
        return s;
    }
}
