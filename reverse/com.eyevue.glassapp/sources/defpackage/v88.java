package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class v88 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[uj3.values().length];
            try {
                iArr[uj3.WHITESPACE_SEPARATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uj3.ARRAY_WRAPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[uj3.AUTO_DETECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @dza
    public static final <T> Iterator<T> JsonIterator(@dza uj3 uj3Var, @dza j78 j78Var, @dza e9d e9dVar, @dza t04<? extends T> t04Var) {
        t08.checkNotNullParameter(uj3Var, "mode");
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(e9dVar, "lexer");
        t08.checkNotNullParameter(t04Var, "deserializer");
        int i = a.a[determineFormat(e9dVar, uj3Var).ordinal()];
        if (i == 1) {
            return new w88(j78Var, e9dVar, t04Var);
        }
        if (i == 2) {
            return new u88(j78Var, e9dVar, t04Var);
        }
        if (i != 3) {
            throw new ixa();
        }
        throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
    }

    private static final uj3 determineFormat(f2 f2Var, uj3 uj3Var) {
        int i = a.a[uj3Var.ordinal()];
        if (i == 1) {
            return uj3.WHITESPACE_SEPARATED;
        }
        if (i != 2) {
            if (i == 3) {
                return tryConsumeStartArray(f2Var) ? uj3.ARRAY_WRAPPED : uj3.WHITESPACE_SEPARATED;
            }
            throw new ixa();
        }
        if (tryConsumeStartArray(f2Var)) {
            return uj3.ARRAY_WRAPPED;
        }
        f2.fail$kotlinx_serialization_json$default(f2Var, (byte) 8, false, 2, null);
        throw new bg8();
    }

    private static final boolean tryConsumeStartArray(f2 f2Var) {
        if (f2Var.peekNextToken() != 8) {
            return false;
        }
        f2Var.consumeNextToken((byte) 8);
        return true;
    }
}
