package defpackage;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes7.dex */
public final class gu6 extends ScheduledThreadPoolExecutor {

    public static final class b {
        public static final gu6 a = new gu6();

        private b() {
        }
    }

    public static gu6 a() {
        return b.a;
    }

    private gu6() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
