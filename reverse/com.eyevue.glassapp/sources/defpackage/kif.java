package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class kif {
    @dza
    @nxe(version = "1.8")
    @r55
    public static final InputStream decodingWith(@dza InputStream inputStream, @dza co0 co0Var) {
        t08.checkNotNullParameter(inputStream, "<this>");
        t08.checkNotNullParameter(co0Var, "base64");
        return new rj3(inputStream, co0Var);
    }

    @dza
    @nxe(version = "1.8")
    @r55
    public static final OutputStream encodingWith(@dza OutputStream outputStream, @dza co0 co0Var) {
        t08.checkNotNullParameter(outputStream, "<this>");
        t08.checkNotNullParameter(co0Var, "base64");
        return new xs4(outputStream, co0Var);
    }
}
