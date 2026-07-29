package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class icg implements e0g {
    public final long a;
    public final TimeUnit b;
    public final boolean c;

    public class a extends yff {
        public final /* synthetic */ Exception a;

        public a(Exception exc) {
            this.a = exc;
        }

        @Override // defpackage.yff
        public void evaluate() throws Throwable {
            throw new RuntimeException("Invalid parameters for Timeout", this.a);
        }
    }

    public static class b {
        public boolean a = false;
        public long b = 0;
        public TimeUnit c = TimeUnit.SECONDS;

        public boolean a() {
            return this.a;
        }

        public TimeUnit b() {
            return this.c;
        }

        public icg build() {
            return new icg(this);
        }

        public long c() {
            return this.b;
        }

        public b withLookingForStuckThread(boolean z) {
            this.a = z;
            return this;
        }

        public b withTimeout(long j, TimeUnit timeUnit) {
            this.b = j;
            this.c = timeUnit;
            return this;
        }
    }

    @Deprecated
    public icg(int i) {
        this(i, TimeUnit.MILLISECONDS);
    }

    public static b builder() {
        return new b();
    }

    public static icg millis(long j) {
        return new icg(j, TimeUnit.MILLISECONDS);
    }

    public static icg seconds(long j) {
        return new icg(j, TimeUnit.SECONDS);
    }

    public yff a(yff yffVar) throws Exception {
        return de5.builder().withTimeout(this.a, this.b).withLookingForStuckThread(this.c).build(yffVar);
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        try {
            return a(yffVar);
        } catch (Exception e) {
            return new a(e);
        }
    }

    public final boolean b() {
        return this.c;
    }

    public final long c(TimeUnit timeUnit) {
        return timeUnit.convert(this.a, this.b);
    }

    public icg(long j, TimeUnit timeUnit) {
        this.a = j;
        this.b = timeUnit;
        this.c = false;
    }

    public icg(b bVar) {
        this.a = bVar.c();
        this.b = bVar.b();
        this.c = bVar.a();
    }
}
