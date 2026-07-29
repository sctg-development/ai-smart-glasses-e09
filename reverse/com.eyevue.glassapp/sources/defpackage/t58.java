package defpackage;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
@g17
@rp4
public final class t58 {
    private t58() {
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

    public static void d(Buffer b, int position) {
        b.position(position);
    }
}
