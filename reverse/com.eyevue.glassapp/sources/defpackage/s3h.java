package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class s3h {
    private s3h() {
    }

    public static vi1 unsafeWrap(byte[] buffer) {
        return vi1.n(buffer);
    }

    public static void unsafeWriteTo(vi1 bytes, mi1 output) throws IOException {
        bytes.p(output);
    }

    public static vi1 unsafeWrap(byte[] buffer, int offset, int length) {
        return vi1.o(buffer, offset, length);
    }

    public static vi1 unsafeWrap(ByteBuffer buffer) {
        return vi1.m(buffer);
    }
}
