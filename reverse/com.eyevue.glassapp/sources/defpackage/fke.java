package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class fke extends IOException {
    public final int a;

    public fke(int i, long j) {
        super("Response code can't handled on internal " + i + " with current offset " + j);
        this.a = i;
    }

    public int getResponseCode() {
        return this.a;
    }
}
