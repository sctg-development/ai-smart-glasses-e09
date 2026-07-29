package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface vj3 {

    @p9f({"SMAP\nDecoding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Decoding.kt\nkotlinx/serialization/encoding/Decoder$DefaultImpls\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,575:1\n270#2,2:576\n*S KotlinDebug\n*F\n+ 1 Decoding.kt\nkotlinx/serialization/encoding/Decoder$DefaultImpls\n*L\n263#1:576,2\n*E\n"})
    public static final class a {
        @j65
        @k1b
        public static <T> T decodeNullableSerializableValue(@dza vj3 vj3Var, @dza t04<? extends T> t04Var) {
            t08.checkNotNullParameter(t04Var, "deserializer");
            return (t04Var.getDescriptor().isNullable() || vj3Var.decodeNotNullMark()) ? (T) vj3Var.decodeSerializableValue(t04Var) : (T) vj3Var.decodeNull();
        }

        public static <T> T decodeSerializableValue(@dza vj3 vj3Var, @dza t04<? extends T> t04Var) {
            t08.checkNotNullParameter(t04Var, "deserializer");
            return t04Var.deserialize(vj3Var);
        }
    }

    @dza
    vm2 beginStructure(@dza hhe hheVar);

    boolean decodeBoolean();

    byte decodeByte();

    char decodeChar();

    double decodeDouble();

    int decodeEnum(@dza hhe hheVar);

    float decodeFloat();

    @dza
    vj3 decodeInline(@dza hhe hheVar);

    int decodeInt();

    long decodeLong();

    @j65
    boolean decodeNotNullMark();

    @j65
    @k1b
    Void decodeNull();

    @j65
    @k1b
    <T> T decodeNullableSerializableValue(@dza t04<? extends T> t04Var);

    <T> T decodeSerializableValue(@dza t04<? extends T> t04Var);

    short decodeShort();

    @dza
    String decodeString();

    @dza
    pje getSerializersModule();
}
