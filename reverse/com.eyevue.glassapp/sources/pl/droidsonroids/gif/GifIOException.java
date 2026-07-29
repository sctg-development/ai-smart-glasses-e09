package pl.droidsonroids.gif;

import defpackage.cu6;
import defpackage.kya;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class GifIOException extends IOException {
    private static final long serialVersionUID = 13038402904505L;

    @kya
    public final cu6 a;
    public final String b;

    public GifIOException(int i, String str) {
        this.a = cu6.a(i);
        this.b = str;
    }

    public static GifIOException a(int i) {
        if (i == cu6.NO_ERROR.b) {
            return null;
        }
        return new GifIOException(i, null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.b == null) {
            return this.a.b();
        }
        return this.a.b() + ": " + this.b;
    }
}
