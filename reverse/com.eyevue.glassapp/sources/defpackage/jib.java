package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class jib {
    public static long a = 0;
    public static final int b = 500;

    public static boolean isFastClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - a <= 500) {
            return true;
        }
        a = jCurrentTimeMillis;
        return false;
    }
}
