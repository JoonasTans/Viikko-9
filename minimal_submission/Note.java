package com.example.viikko_9;

import java.util.Calendar;

public class Note {
    public int Id;
    public String title;
    public String content;
    public String timeAndDate;

    private static int counter = 0;

    public Note(String title, String content) {
        counter++;
        this.Id = counter;

        this.title = title;
        this.content = content;

        Calendar cal = Calendar.getInstance();
        int h = cal.get(Calendar.HOUR_OF_DAY);
        int m = cal.get(Calendar.MINUTE);
        int d = cal.get(Calendar.DAY_OF_MONTH);
        int mo = cal.get(Calendar.MONTH) + 1;
        int y = cal.get(Calendar.YEAR);

        this.timeAndDate = String.format("%d:%02d %d.%d.%d", h, m, d, mo, y);
    }
}

