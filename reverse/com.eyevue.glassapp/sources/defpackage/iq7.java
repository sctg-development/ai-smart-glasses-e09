package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iq7 {

    @dza
    public static final String a = "androidx.compose.foundation.text.inlineContent";

    @dza
    public static final String b = "�";

    public static final void appendInlineContent(@dza iz.a aVar, @dza String str, @dza String str2) {
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("alternateText can't be an empty string.");
        }
        aVar.pushStringAnnotation(a, str);
        aVar.append(str2);
        aVar.pop();
    }

    public static /* synthetic */ void appendInlineContent$default(iz.a aVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = b;
        }
        appendInlineContent(aVar, str, str2);
    }
}
