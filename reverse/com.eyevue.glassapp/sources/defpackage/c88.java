package defpackage;

import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJsonElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElement.kt\nkotlinx/serialization/json/JsonElementKt\n*L\n1#1,348:1\n338#1,4:349\n330#1,4:353\n338#1,4:357\n330#1,4:361\n*S KotlinDebug\n*F\n+ 1 JsonElement.kt\nkotlinx/serialization/json/JsonElementKt\n*L\n259#1:349,4\n269#1:353,4\n278#1:357,4\n285#1:361,4\n*E\n"})
public final class c88 {

    @dza
    public static final hhe a = mp7.InlinePrimitiveDescriptor("kotlinx.serialization.json.JsonUnquotedLiteral", qf1.serializer(yjf.a));

    @dza
    public static final n98 JsonPrimitive(@k1b Boolean bool) {
        return bool == null ? f98.INSTANCE : new y88(bool, false, null, 4, null);
    }

    @j65
    @dza
    /* JADX INFO: renamed from: JsonPrimitive-7apg3OU, reason: not valid java name */
    public static final n98 m999JsonPrimitive7apg3OU(byte b) {
        return m1000JsonPrimitiveVKZWuLQ(iyg.m2347constructorimpl(((long) b) & 255));
    }

    @j65
    @dza
    @lrf
    /* JADX INFO: renamed from: JsonPrimitive-VKZWuLQ, reason: not valid java name */
    public static final n98 m1000JsonPrimitiveVKZWuLQ(long j) {
        return JsonUnquotedLiteral(Long.toUnsignedString(j));
    }

    @j65
    @dza
    /* JADX INFO: renamed from: JsonPrimitive-WZ4Q5Ns, reason: not valid java name */
    public static final n98 m1001JsonPrimitiveWZ4Q5Ns(int i) {
        return m1000JsonPrimitiveVKZWuLQ(iyg.m2347constructorimpl(((long) i) & 4294967295L));
    }

    @j65
    @dza
    /* JADX INFO: renamed from: JsonPrimitive-xj2QHRw, reason: not valid java name */
    public static final n98 m1002JsonPrimitivexj2QHRw(short s) {
        return m1000JsonPrimitiveVKZWuLQ(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @j65
    @dza
    public static final n98 JsonUnquotedLiteral(@k1b String str) {
        if (str == null) {
            return f98.INSTANCE;
        }
        if (t08.areEqual(str, f98.INSTANCE.getContent())) {
            throw new n88("Creating a literal unquoted value of 'null' is forbidden. If you want to create JSON null literal, use JsonNull object, otherwise, use JsonPrimitive");
        }
        return new y88(str, false, a);
    }

    private static final Void error(a88 a88Var, String str) {
        throw new IllegalArgumentException("Element " + sdd.getOrCreateKotlinClass(a88Var.getClass()) + " is not a " + str);
    }

    public static final boolean getBoolean(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        Boolean booleanStrictOrNull = rkf.toBooleanStrictOrNull(n98Var.getContent());
        if (booleanStrictOrNull != null) {
            return booleanStrictOrNull.booleanValue();
        }
        throw new IllegalStateException(n98Var + " does not represent a Boolean");
    }

    @k1b
    public static final Boolean getBooleanOrNull(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        return rkf.toBooleanStrictOrNull(n98Var.getContent());
    }

    @k1b
    public static final String getContentOrNull(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        if (n98Var instanceof f98) {
            return null;
        }
        return n98Var.getContent();
    }

    public static final double getDouble(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        return Double.parseDouble(n98Var.getContent());
    }

    @k1b
    public static final Double getDoubleOrNull(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        return slf.toDoubleOrNull(n98Var.getContent());
    }

    public static final float getFloat(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        return Float.parseFloat(n98Var.getContent());
    }

    @k1b
    public static final Float getFloatOrNull(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        return slf.toFloatOrNull(n98Var.getContent());
    }

    public static final int getInt(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        try {
            long jConsumeNumericLiteral = new jkf(n98Var.getContent()).consumeNumericLiteral();
            if (-2147483648L <= jConsumeNumericLiteral && jConsumeNumericLiteral <= 2147483647L) {
                return (int) jConsumeNumericLiteral;
            }
            throw new NumberFormatException(n98Var.getContent() + " is not an Int");
        } catch (y78 e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    @k1b
    public static final Integer getIntOrNull(@dza n98 n98Var) {
        Long lValueOf;
        t08.checkNotNullParameter(n98Var, "<this>");
        try {
            lValueOf = Long.valueOf(new jkf(n98Var.getContent()).consumeNumericLiteral());
        } catch (y78 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    @dza
    public static final k78 getJsonArray(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "<this>");
        k78 k78Var = a88Var instanceof k78 ? (k78) a88Var : null;
        if (k78Var != null) {
            return k78Var;
        }
        error(a88Var, "JsonArray");
        throw new bg8();
    }

    @dza
    public static final f98 getJsonNull(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "<this>");
        f98 f98Var = a88Var instanceof f98 ? (f98) a88Var : null;
        if (f98Var != null) {
            return f98Var;
        }
        error(a88Var, "JsonNull");
        throw new bg8();
    }

    @dza
    public static final i98 getJsonObject(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "<this>");
        i98 i98Var = a88Var instanceof i98 ? (i98) a88Var : null;
        if (i98Var != null) {
            return i98Var;
        }
        error(a88Var, "JsonObject");
        throw new bg8();
    }

    @dza
    public static final n98 getJsonPrimitive(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "<this>");
        n98 n98Var = a88Var instanceof n98 ? (n98) a88Var : null;
        if (n98Var != null) {
            return n98Var;
        }
        error(a88Var, "JsonPrimitive");
        throw new bg8();
    }

    @dza
    public static final hhe getJsonUnquotedLiteralDescriptor() {
        return a;
    }

    public static final long getLong(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        try {
            return new jkf(n98Var.getContent()).consumeNumericLiteral();
        } catch (y78 e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    @k1b
    public static final Long getLongOrNull(@dza n98 n98Var) {
        t08.checkNotNullParameter(n98Var, "<this>");
        try {
            return Long.valueOf(new jkf(n98Var.getContent()).consumeNumericLiteral());
        } catch (y78 unused) {
            return null;
        }
    }

    private static final <T> T mapExceptions(dm6<? extends T> dm6Var) {
        try {
            return dm6Var.invoke();
        } catch (y78 e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    private static final <T> T mapExceptionsToNull(dm6<? extends T> dm6Var) {
        try {
            return dm6Var.invoke();
        } catch (y78 unused) {
            return null;
        }
    }

    @dza
    @o1d
    public static final Void unexpectedJson(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "expected");
        throw new IllegalArgumentException("Element " + str + " is not a " + str2);
    }

    @dza
    public static final n98 JsonPrimitive(@k1b Number number) {
        if (number == null) {
            return f98.INSTANCE;
        }
        return new y88(number, false, null, 4, null);
    }

    @dza
    public static final n98 JsonPrimitive(@k1b String str) {
        if (str == null) {
            return f98.INSTANCE;
        }
        return new y88(str, true, null, 4, null);
    }

    @j65
    @dza
    public static final f98 JsonPrimitive(@k1b Void r0) {
        return f98.INSTANCE;
    }
}
