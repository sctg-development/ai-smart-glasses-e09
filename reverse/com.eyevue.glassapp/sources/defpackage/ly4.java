package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class ly4 {
    public static final long a = 10485760;
    public static final int b = 200;
    public static final int c = 10000;
    public static final long d = 604800000;
    public static final int e = 81920;
    public static final ly4 f = a().f(10485760).d(200).b(10000).c(d).e(e).a();

    @AutoValue.Builder
    public static abstract class a {
        public abstract ly4 a();

        public abstract a b(int i);

        public abstract a c(long j);

        public abstract a d(int i);

        public abstract a e(int i);

        public abstract a f(long j);
    }

    public static a a() {
        return new cj0.b();
    }

    public abstract int b();

    public abstract long c();

    public abstract int d();

    public abstract int e();

    public abstract long f();

    public a g() {
        return a().f(f()).d(d()).b(b()).c(c()).e(e());
    }
}
