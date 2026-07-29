package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e40 {
    private e40() {
    }

    public static void a(@kya Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void b(@kya Appendable appendable, @kya CharSequence charSequence) {
        try {
            appendable.append(charSequence);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void c(@kya Appendable appendable, @kya CharSequence charSequence, int i, int i2) {
        try {
            appendable.append(charSequence, i, i2);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
