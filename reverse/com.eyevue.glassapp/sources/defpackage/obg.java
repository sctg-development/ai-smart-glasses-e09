package defpackage;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class obg {
    public static final obg c = new obg(null, null);

    @l1b
    public final Long a;

    @l1b
    public final TimeZone b;

    private obg(@l1b Long l, @l1b TimeZone timeZone) {
        this.a = l;
        this.b = timeZone;
    }

    public static obg a(long j) {
        return new obg(Long.valueOf(j), null);
    }

    public static obg b(long j, @l1b TimeZone timeZone) {
        return new obg(Long.valueOf(j), timeZone);
    }

    public static obg e() {
        return c;
    }

    public Calendar c() {
        return d(this.b);
    }

    public Calendar d(@l1b TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.a;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
