package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mjf {
    @dza
    @r88
    public static final <T> a88 decodeStringToJsonTree(@dza j78 j78Var, @dza t04<? extends T> t04Var, @dza String str) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(str, "source");
        jkf jkfVarStringJsonLexer = kkf.StringJsonLexer(j78Var, str);
        a88 a88VarDecodeJsonElement = new ljf(j78Var, dzh.OBJ, jkfVarStringJsonLexer, t04Var.getDescriptor(), null).decodeJsonElement();
        jkfVarStringJsonLexer.expectEof();
        return a88VarDecodeJsonElement;
    }

    private static final <T> T parseString(f2 f2Var, String str, gm6<? super String, ? extends T> gm6Var) {
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            return gm6Var.invoke(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type '" + str + "' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }
}
