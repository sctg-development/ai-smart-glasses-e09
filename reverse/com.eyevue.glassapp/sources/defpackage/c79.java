package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@d17(emulated = true)
@mp4
public final class c79 {
    public static final qqf<b79> a;

    public class a implements qqf<b79> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.qqf
        public b79 get() {
            return new f79();
        }
    }

    public class b implements qqf<b79> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.qqf
        public b79 get() {
            return new c(null);
        }
    }

    public static final class c extends AtomicLong implements b79 {
        private c() {
        }

        @Override // defpackage.b79
        public void add(long x) {
            getAndAdd(x);
        }

        @Override // defpackage.b79
        public void increment() {
            getAndIncrement();
        }

        @Override // defpackage.b79
        public long sum() {
            return get();
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    static {
        qqf<b79> bVar;
        try {
            new f79();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        a = bVar;
    }

    public static b79 create() {
        return a.get();
    }
}
