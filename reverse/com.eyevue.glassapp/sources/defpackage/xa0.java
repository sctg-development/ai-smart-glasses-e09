package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class xa0 {
    public static final Logger c = Logger.getLogger(xa0.class.getName());
    public final String a;
    public final AtomicLong b;

    @e9g
    public final class b {
        public static final /* synthetic */ boolean c = false;
        public final long a;

        public void backoff() {
            long j = this.a;
            long jMax = Math.max(2 * j, j);
            if (xa0.this.b.compareAndSet(this.a, jMax)) {
                xa0.c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{xa0.this.a, Long.valueOf(jMax)});
            }
        }

        public long get() {
            return this.a;
        }

        private b(long j) {
            this.a = j;
        }
    }

    public xa0(String str, long j) {
        AtomicLong atomicLong = new AtomicLong();
        this.b = atomicLong;
        bqc.checkArgument(j > 0, "value must be positive");
        this.a = str;
        atomicLong.set(j);
    }

    public b getState() {
        return new b(this.b.get());
    }
}
