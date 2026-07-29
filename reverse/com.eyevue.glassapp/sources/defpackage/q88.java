package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class q88 {
    @dza
    public static final y78 InvalidFloatingPointDecoded(@dza Number number, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(number, "value");
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "output");
        return JsonDecodingException(-1, unexpectedFpErrorMessage(number, str, str2));
    }

    @dza
    public static final n88 InvalidFloatingPointEncoded(@dza Number number, @dza String str) {
        t08.checkNotNullParameter(number, "value");
        t08.checkNotNullParameter(str, "output");
        return new n88("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) minify$default(str, 0, 1, null)));
    }

    @dza
    public static final n88 InvalidKeyKindException(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "keyDescriptor");
        return new n88("Value of type '" + hheVar.getSerialName() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + hheVar.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    @dza
    public static final y78 JsonDecodingException(int i, @dza String str) {
        t08.checkNotNullParameter(str, ax4.h);
        if (i >= 0) {
            str = "Unexpected JSON token at offset " + i + ": " + str;
        }
        return new y78(str);
    }

    @dza
    public static final y78 UnknownKeyException(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "input");
        return JsonDecodingException(-1, "Encountered an unknown key '" + str + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) minify$default(str2, 0, 1, null)));
    }

    @dza
    public static final Void invalidTrailingComma(@dza f2 f2Var, @dza String str) {
        t08.checkNotNullParameter(f2Var, "<this>");
        t08.checkNotNullParameter(str, "entity");
        f2Var.fail("Trailing comma before the end of JSON " + str, f2Var.a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw new bg8();
    }

    public static /* synthetic */ Void invalidTrailingComma$default(f2 f2Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "object";
        }
        return invalidTrailingComma(f2Var, str);
    }

    @dza
    public static final CharSequence minify(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() < 200) {
            return charSequence;
        }
        if (i == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i2 = i - 30;
        int i3 = i + 30;
        return (i2 <= 0 ? "" : ".....") + charSequence.subSequence(y6d.coerceAtLeast(i2, 0), y6d.coerceAtMost(i3, charSequence.length())).toString() + (i3 >= charSequence.length() ? "" : ".....");
    }

    public static /* synthetic */ CharSequence minify$default(CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return minify(charSequence, i);
    }

    @dza
    public static final Void throwInvalidFloatingPointDecoded(@dza f2 f2Var, @dza Number number) {
        t08.checkNotNullParameter(f2Var, "<this>");
        t08.checkNotNullParameter(number, "result");
        f2.fail$default(f2Var, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, g2.c, 2, null);
        throw new bg8();
    }

    private static final String unexpectedFpErrorMessage(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) minify$default(str2, 0, 1, null));
    }

    @dza
    public static final y78 JsonDecodingException(int i, @dza String str, @dza CharSequence charSequence) {
        t08.checkNotNullParameter(str, ax4.h);
        t08.checkNotNullParameter(charSequence, "input");
        return JsonDecodingException(i, str + "\nJSON input: " + ((Object) minify(charSequence, i)));
    }

    @dza
    public static final n88 InvalidFloatingPointEncoded(@dza Number number, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(number, "value");
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "output");
        return new n88(unexpectedFpErrorMessage(number, str, str2));
    }
}
