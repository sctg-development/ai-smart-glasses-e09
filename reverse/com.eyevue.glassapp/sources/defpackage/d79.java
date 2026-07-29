package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public final class d79 {
    public static final qqf<a79> a;

    public class a implements qqf<a79> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.qqf
        public a79 get() {
            return new e79();
        }
    }

    public class b implements qqf<a79> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.qqf
        public a79 get() {
            return new c(null);
        }
    }

    public static final class c extends AtomicLong implements a79 {
        private c() {
        }

        @Override // defpackage.a79
        public void add(long x) {
            getAndAdd(x);
        }

        @Override // defpackage.a79
        public void increment() {
            getAndIncrement();
        }

        @Override // defpackage.a79
        public long sum() {
            return get();
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    static {
        qqf<a79> bVar;
        try {
            new e79();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        a = bVar;
    }

    public static a79 create() {
        return a.get();
    }
}
