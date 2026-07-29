package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "TimingKt")
public final class adg {
    public static final long measureNanoTime(@dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        long jNanoTime = System.nanoTime();
        dm6Var.invoke();
        return System.nanoTime() - jNanoTime;
    }

    public static final long measureTimeMillis(@dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        dm6Var.invoke();
        return System.currentTimeMillis() - jCurrentTimeMillis;
    }
}
