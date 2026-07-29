package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class ckf extends ap0 {
    public final Appendable b;

    public ckf() {
        this(new StringBuilder());
    }

    public static String asString(hee heeVar) {
        return toString(heeVar);
    }

    public static String toString(hee heeVar) {
        return new ckf().appendDescriptionOf(heeVar).toString();
    }

    @Override // defpackage.ap0
    public void a(char c) {
        try {
            this.b.append(c);
        } catch (IOException e) {
            throw new RuntimeException("Could not write description", e);
        }
    }

    @Override // defpackage.ap0
    public void b(String str) {
        try {
            this.b.append(str);
        } catch (IOException e) {
            throw new RuntimeException("Could not write description", e);
        }
    }

    public ckf(Appendable appendable) {
        this.b = appendable;
    }

    public String toString() {
        return this.b.toString();
    }
}
