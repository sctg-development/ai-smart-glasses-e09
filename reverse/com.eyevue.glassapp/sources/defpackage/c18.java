package defpackage;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public class c18 extends RuntimeException {
    public final UnsupportedEncodingException a;

    public c18(UnsupportedEncodingException unsupportedEncodingException) {
        if (unsupportedEncodingException == null) {
            throw new IllegalArgumentException();
        }
        this.a = unsupportedEncodingException;
    }

    public UnsupportedEncodingException getEncodingException() {
        return this.a;
    }
}
