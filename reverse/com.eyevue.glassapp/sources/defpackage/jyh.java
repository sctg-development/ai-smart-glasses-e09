package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class jyh extends Exception {
    public final jph a;
    public final IOException b;

    public jyh(jph jphVar, IOException iOException) {
        this.a = jphVar;
        this.b = iOException;
    }

    public jph getConnection() {
        return this.a;
    }

    public IOException getIOException() {
        return this.b;
    }
}
