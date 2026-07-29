package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class u59 {
    public static u59 a = null;
    public static final String b = "WM-";
    public static final int c = 23;
    public static final int d = 20;

    public static class a extends u59 {
        public int e;

        public a(int loggingLevel) {
            super(loggingLevel);
            this.e = loggingLevel;
        }

        @Override // defpackage.u59
        public void debug(String tag, String message, Throwable... throwables) {
            if (this.e > 3 || throwables == null || throwables.length < 1) {
                return;
            }
            Throwable th = throwables[0];
        }

        @Override // defpackage.u59
        public void error(String tag, String message, Throwable... throwables) {
            if (this.e <= 6) {
                if (throwables == null || throwables.length < 1) {
                    Log.e(tag, message);
                } else {
                    Log.e(tag, message, throwables[0]);
                }
            }
        }

        @Override // defpackage.u59
        public void info(String tag, String message, Throwable... throwables) {
            if (this.e <= 4) {
                if (throwables == null || throwables.length < 1) {
                    Log.i(tag, message);
                } else {
                    Log.i(tag, message, throwables[0]);
                }
            }
        }

        @Override // defpackage.u59
        public void verbose(String tag, String message, Throwable... throwables) {
            if (this.e > 2 || throwables == null || throwables.length < 1) {
                return;
            }
            Throwable th = throwables[0];
        }

        @Override // defpackage.u59
        public void warning(String tag, String message, Throwable... throwables) {
            if (this.e <= 5) {
                if (throwables == null || throwables.length < 1) {
                    Log.w(tag, message);
                } else {
                    Log.w(tag, message, throwables[0]);
                }
            }
        }
    }

    public u59(int loggingLevel) {
    }

    public static synchronized u59 get() {
        try {
            if (a == null) {
                a = new a(3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static synchronized void setLogger(u59 logger) {
        a = logger;
    }

    public static String tagWithPrefix(@kya String tag) {
        int length = tag.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(b);
        int i = d;
        if (length >= i) {
            sb.append(tag.substring(0, i));
        } else {
            sb.append(tag);
        }
        return sb.toString();
    }

    public abstract void debug(String tag, String message, Throwable... throwables);

    public abstract void error(String tag, String message, Throwable... throwables);

    public abstract void info(String tag, String message, Throwable... throwables);

    public abstract void verbose(String tag, String message, Throwable... throwables);

    public abstract void warning(String tag, String message, Throwable... throwables);
}
