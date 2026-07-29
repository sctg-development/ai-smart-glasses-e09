package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public enum nzc {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    public final String a;

    nzc(String str) {
        this.a = str;
    }

    public static nzc get(String str) throws IOException {
        nzc nzcVar = HTTP_1_0;
        if (str.equals(nzcVar.a)) {
            return nzcVar;
        }
        nzc nzcVar2 = HTTP_1_1;
        if (str.equals(nzcVar2.a)) {
            return nzcVar2;
        }
        nzc nzcVar3 = HTTP_2;
        if (str.equals(nzcVar3.a)) {
            return nzcVar3;
        }
        nzc nzcVar4 = SPDY_3;
        if (str.equals(nzcVar4.a)) {
            return nzcVar4;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
