package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "ProcessKt")
public final class gvc {
    @bq7
    private static final Void exitProcess(int i) {
        System.exit(i);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
