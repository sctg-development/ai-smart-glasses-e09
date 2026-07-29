package defpackage;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class u58 {
    private u58() {
    }

    public static void a(Buffer b) {
        b.clear();
    }

    public static void b(Buffer b) {
        b.flip();
    }

    public static void c(Buffer b, int limit) {
        b.limit(limit);
    }

    public static void d(Buffer b) {
        b.mark();
    }

    public static void e(Buffer b, int position) {
        b.position(position);
    }

    public static void f(Buffer b) {
        b.reset();
    }
}
