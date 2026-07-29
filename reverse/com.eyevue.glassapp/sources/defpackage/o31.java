package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class o31 extends d31 {
    public static final int C = 5;
    public static final int F = 6;
    public static final int H = 7;
    public static final int L = 8;
    public static final int M = 9;
    public static final int N = 2147483646;
    public static final int Q = Integer.MAX_VALUE;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int m = 4;
    public final int a;
    public final Date b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public o31(int i) {
        super(createMessage(i, null));
        this.a = i;
        this.b = null;
    }

    private static String createMessage(int i, Date date) {
        return reasonDescription(i) + " (code " + i + wja.d + retryDateSuggestionIfExists(date);
    }

    private static String reasonDescription(int i) {
        if (i == 2147483646) {
            return "Undocumented scan throttle";
        }
        switch (i) {
            case 0:
                return "Bluetooth cannot start";
            case 1:
                return "Bluetooth disabled";
            case 2:
                return "Bluetooth not available";
            case 3:
                return "Location Permission missing";
            case 4:
                return "Location Services disabled";
            case 5:
                return "Scan failed because it has already started";
            case 6:
                return "Scan failed because application registration failed";
            case 7:
                return "Scan failed because of an internal error";
            case 8:
                return "Scan failed because feature unsupported";
            case 9:
                return "Scan failed because out of hardware resources";
            default:
                return "Unknown error";
        }
    }

    private static String retryDateSuggestionIfExists(Date date) {
        if (date == null) {
            return "";
        }
        return ", suggested retry date is " + date;
    }

    public int getReason() {
        return this.a;
    }

    @l1b
    public Date getRetryDateSuggestion() {
        return this.b;
    }

    public o31(int i, @kya Date date) {
        super(createMessage(i, date));
        this.a = i;
        this.b = date;
    }

    public o31(int i, Throwable th) {
        super(createMessage(i, null), th);
        this.a = i;
        this.b = null;
    }
}
