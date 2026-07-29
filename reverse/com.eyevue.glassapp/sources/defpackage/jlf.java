package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class jlf {
    @dza
    public static final <T extends Appendable> T append(@dza T t, @dza CharSequence... charSequenceArr) throws IOException {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(charSequenceArr, "value");
        for (CharSequence charSequence : charSequenceArr) {
            t.append(charSequence);
        }
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void appendElement(@dza Appendable appendable, T t, @k1b gm6<? super T, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(appendable, "<this>");
        if (gm6Var != null) {
            appendable.append(gm6Var.invoke(t));
            return;
        }
        if (t == 0 ? true : t instanceof CharSequence) {
            appendable.append((CharSequence) t);
        } else if (t instanceof Character) {
            appendable.append(((Character) t).charValue());
        } else {
            appendable.append(t.toString());
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final Appendable appendLine(Appendable appendable) {
        t08.checkNotNullParameter(appendable, "<this>");
        return appendable.append('\n');
    }

    @dza
    @nxe(version = "1.4")
    public static final <T extends Appendable> T appendRange(@dza T t, @dza CharSequence charSequence, int i, int i2) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(charSequence, "value");
        T t2 = (T) t.append(charSequence, i, i2);
        t08.checkNotNull(t2, "null cannot be cast to non-null type T of kotlin.text.StringsKt__AppendableKt.appendRange");
        return t2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final Appendable appendLine(Appendable appendable, CharSequence charSequence) {
        t08.checkNotNullParameter(appendable, "<this>");
        return appendable.append(charSequence).append('\n');
    }

    @bq7
    @nxe(version = "1.4")
    private static final Appendable appendLine(Appendable appendable, char c) {
        t08.checkNotNullParameter(appendable, "<this>");
        return appendable.append(c).append('\n');
    }
}
