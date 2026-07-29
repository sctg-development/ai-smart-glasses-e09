package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x42 {
    @dza
    @edf
    public static final w42 mask(@dza w42.a aVar, char c) {
        return new xh9(c);
    }

    @dza
    public static final CharSequence toVisualText(@dza f2g f2gVar, @dza w42 w42Var, @dza qib qibVar) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (i < f2gVar.length()) {
            int iCodePointAt = v42.codePointAt(f2gVar, i);
            int iTransform = w42Var.transform(i2, iCodePointAt);
            int iCharCount = v42.charCount(iCodePointAt);
            if (iTransform != iCodePointAt) {
                qibVar.recordEditOperation(sb.length(), sb.length() + iCharCount, v42.charCount(iTransform));
                z = true;
            }
            ikf.appendCodePointX(sb, iTransform);
            i += iCharCount;
            i2++;
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return z ? string : f2gVar;
    }
}
