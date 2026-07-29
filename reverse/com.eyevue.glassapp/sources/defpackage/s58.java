package defpackage;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public final class s58 {
    private s58() {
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
