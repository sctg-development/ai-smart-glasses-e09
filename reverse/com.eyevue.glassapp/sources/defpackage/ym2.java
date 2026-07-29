package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface ym2 {

    public static final class a {
        @j65
        public static boolean shouldEncodeElementDefault(@dza ym2 ym2Var, @dza hhe hheVar, int i) {
            t08.checkNotNullParameter(hheVar, "descriptor");
            return true;
        }
    }

    void encodeBooleanElement(@dza hhe hheVar, int i, boolean z);

    void encodeByteElement(@dza hhe hheVar, int i, byte b);

    void encodeCharElement(@dza hhe hheVar, int i, char c);

    void encodeDoubleElement(@dza hhe hheVar, int i, double d);

    void encodeFloatElement(@dza hhe hheVar, int i, float f);

    @dza
    et4 encodeInlineElement(@dza hhe hheVar, int i);

    void encodeIntElement(@dza hhe hheVar, int i, int i2);

    void encodeLongElement(@dza hhe hheVar, int i, long j);

    @j65
    <T> void encodeNullableSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, @k1b T t);

    <T> void encodeSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, T t);

    void encodeShortElement(@dza hhe hheVar, int i, short s);

    void encodeStringElement(@dza hhe hheVar, int i, @dza String str);

    void endStructure(@dza hhe hheVar);

    @dza
    pje getSerializersModule();

    @j65
    boolean shouldEncodeElementDefault(@dza hhe hheVar, int i);
}
