package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPrimitives.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Primitives.kt\nkotlinx/serialization/internal/PrimitivesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class auc {

    @dza
    public static final Map<wb8<?>, tc8<?>> a = cgc.initBuiltins();

    @dza
    public static final hhe PrimitiveDescriptorSafe(@dza String str, @dza ptc ptcVar) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(ptcVar, "kind");
        checkName(str);
        return new ttc(str, ptcVar);
    }

    @k1b
    public static final <T> tc8<T> builtinSerializerOrNull(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        return (tc8) a.get(wb8Var);
    }

    private static final String capitalize(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? qu1.titlecase(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    private static final void checkName(String str) {
        for (tc8<?> tc8Var : a.values()) {
            if (t08.areEqual(str, tc8Var.getDescriptor().getSerialName())) {
                throw new IllegalArgumentException(nlf.trimIndent("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exists " + sdd.getOrCreateKotlinClass(tc8Var.getClass()).getSimpleName() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
