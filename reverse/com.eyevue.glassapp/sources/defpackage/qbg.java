package defpackage;

import com.blankj.utilcode.util.f;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class qbg {
    public static long Date2ms(String _data) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(_data).getTime();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static String dateTosStamp(String time) throws ParseException {
        return String.valueOf(new SimpleDateFormat("ss").parse(time).getTime());
    }

    public static int[] getTime() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        int[] iArr = {i, i2, i3, i4, i5};
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(rc4.b);
        sb.append(i2 + 1);
        sb.append(rc4.b);
        sb.append(i3);
        sb.append(f.z);
        sb.append(i4);
        sb.append(j9h.c);
        sb.append(i5);
        sb.append(j9h.c);
        sb.append(i6);
        return iArr;
    }

    public static String getTimeStamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String stampToDate(long timeMillis) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(timeMillis));
    }

    public static String stampToMinute(long timeMillis) {
        return new SimpleDateFormat("mm").format(new Date(timeMillis));
    }

    public String dateToStamp(String time) throws ParseException {
        return String.valueOf(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(time).getTime());
    }
}
