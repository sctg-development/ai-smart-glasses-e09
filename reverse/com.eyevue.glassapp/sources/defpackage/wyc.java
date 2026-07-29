package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
@us4
public abstract class wyc {
    public static final kzc a = kzc.builder().configureWith(kh0.b).build();

    private wyc() {
    }

    public static byte[] encode(Object obj) {
        return a.encode(obj);
    }

    public abstract u12 getClientMetrics();

    public static void encode(Object obj, OutputStream outputStream) throws IOException {
        a.encode(obj, outputStream);
    }
}
