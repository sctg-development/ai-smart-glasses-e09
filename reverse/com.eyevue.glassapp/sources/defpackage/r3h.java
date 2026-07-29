package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class r3h {
    private r3h() {
    }

    public static ui1 unsafeWrap(byte[] buffer) {
        return ui1.m(buffer);
    }

    public static void unsafeWriteTo(ui1 bytes, li1 output) throws IOException {
        bytes.o(output);
    }

    public static ui1 unsafeWrap(byte[] buffer, int offset, int length) {
        return ui1.n(buffer, offset, length);
    }

    public static ui1 unsafeWrap(ByteBuffer buffer) {
        return ui1.l(buffer);
    }
}
