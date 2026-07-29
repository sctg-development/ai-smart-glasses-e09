package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class l6e {
    public static final String a = "rx3.purge-enabled";
    public static final boolean b = a(true, a, true, true, new a());

    public static final class a implements im6<String, String> {
        @Override // defpackage.im6
        public String apply(String t) {
            return System.getProperty(t);
        }
    }

    private l6e() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean a(boolean enabled, String key, boolean defaultNotFound, boolean defaultNotEnabled, im6<String, String> propertyAccessor) {
        if (!enabled) {
            return defaultNotEnabled;
        }
        try {
            String strApply = propertyAccessor.apply(key);
            return strApply == null ? defaultNotFound : "true".equals(strApply);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            return defaultNotFound;
        }
    }

    public static ScheduledExecutorService create(ThreadFactory factory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, factory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(b);
        return scheduledThreadPoolExecutor;
    }
}
