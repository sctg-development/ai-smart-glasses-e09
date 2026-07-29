package defpackage;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class j9h {
    public static final String c = ":";
    public static j9h e;
    public final u22 a;
    public static final long b = TimeUnit.HOURS.toSeconds(1);
    public static final Pattern d = Pattern.compile("\\AA[\\w-]{38}\\z");

    private j9h(u22 u22Var) {
        this.a = u22Var;
    }

    public static boolean a(@l1b String str) {
        return d.matcher(str).matches();
    }

    public static boolean b(@l1b String str) {
        return str.contains(c);
    }

    public static j9h getInstance() {
        return getInstance(buf.getInstance());
    }

    public long currentTimeInMillis() {
        return this.a.currentTimeMillis();
    }

    public long currentTimeInSecs() {
        return TimeUnit.MILLISECONDS.toSeconds(currentTimeInMillis());
    }

    public long getRandomDelayForSyncPrevention() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean isAuthTokenExpired(@kya j9c j9cVar) {
        return TextUtils.isEmpty(j9cVar.getAuthToken()) || j9cVar.getTokenCreationEpochInSecs() + j9cVar.getExpiresInSecs() < currentTimeInSecs() + b;
    }

    public static j9h getInstance(u22 u22Var) {
        if (e == null) {
            e = new j9h(u22Var);
        }
        return e;
    }
}
