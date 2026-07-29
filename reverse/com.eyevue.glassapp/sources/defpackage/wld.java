package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class wld {
    public static final long d = TimeUnit.HOURS.toMillis(24);
    public static final long e = TimeUnit.MINUTES.toMillis(30);
    public final j9h a;

    @k07("this")
    public long b;

    @k07("this")
    public int c;

    public wld(j9h j9hVar) {
        this.a = j9hVar;
    }

    private synchronized long getBackoffDuration(int i) {
        if (isRetryableError(i)) {
            return (long) Math.min(Math.pow(2.0d, this.c) + this.a.getRandomDelayForSyncPrevention(), e);
        }
        return d;
    }

    private static boolean isRetryableError(int i) {
        return i == 429 || (i >= 500 && i < 600);
    }

    private static boolean isSuccessfulOrRequiresNewFidCreation(int i) {
        return (i >= 200 && i < 300) || i == 401 || i == 404;
    }

    private synchronized void resetBackoffStrategy() {
        this.c = 0;
    }

    public synchronized boolean isRequestAllowed() {
        return this.c == 0 || this.a.currentTimeInMillis() > this.b;
    }

    public synchronized void setNextRequestTime(int i) {
        if (isSuccessfulOrRequiresNewFidCreation(i)) {
            resetBackoffStrategy();
            return;
        }
        this.c++;
        this.b = this.a.currentTimeInMillis() + getBackoffDuration(i);
    }

    public wld() {
        this.a = j9h.getInstance();
    }
}
