package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface et4 {

    public static final class a {
        @dza
        public static ym2 beginCollection(@dza et4 et4Var, @dza hhe hheVar, int i) {
            t08.checkNotNullParameter(hheVar, "descriptor");
            return et4Var.beginStructure(hheVar);
        }

        @j65
        public static void encodeNotNullMark(@dza et4 et4Var) {
        }

        @j65
        public static <T> void encodeNullableSerializableValue(@dza et4 et4Var, @dza gie<? super T> gieVar, @k1b T t) {
            t08.checkNotNullParameter(gieVar, "serializer");
            if (gieVar.getDescriptor().isNullable()) {
                et4Var.encodeSerializableValue(gieVar, t);
            } else if (t == null) {
                et4Var.encodeNull();
            } else {
                et4Var.encodeNotNullMark();
                et4Var.encodeSerializableValue(gieVar, t);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <T> void encodeSerializableValue(@dza et4 et4Var, @dza gie<? super T> gieVar, T t) {
            t08.checkNotNullParameter(gieVar, "serializer");
            gieVar.serialize(et4Var, t);
        }
    }

    @dza
    ym2 beginCollection(@dza hhe hheVar, int i);

    @dza
    ym2 beginStructure(@dza hhe hheVar);

    void encodeBoolean(boolean z);

    void encodeByte(byte b);

    void encodeChar(char c);

    void encodeDouble(double d);

    void encodeEnum(@dza hhe hheVar, int i);

    void encodeFloat(float f);

    @dza
    et4 encodeInline(@dza hhe hheVar);

    void encodeInt(int i);

    void encodeLong(long j);

    @j65
    void encodeNotNullMark();

    @j65
    void encodeNull();

    @j65
    <T> void encodeNullableSerializableValue(@dza gie<? super T> gieVar, @k1b T t);

    <T> void encodeSerializableValue(@dza gie<? super T> gieVar, T t);

    void encodeShort(short s);

    void encodeString(@dza String str);

    @dza
    pje getSerializersModule();
}
