package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStreamingJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes\n+ 2 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoderKt\n*L\n1#1,391:1\n384#2,5:392\n384#2,5:397\n384#2,5:402\n384#2,5:407\n*S KotlinDebug\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes\n*L\n377#1:392,5\n378#1:397,5\n379#1:402,5\n380#1:407,5\n*E\n"})
public final class x78 extends z0 {

    @dza
    public final f2 d;

    @dza
    public final pje e;

    public x78(@dza f2 f2Var, @dza j78 j78Var) {
        t08.checkNotNullParameter(f2Var, "lexer");
        t08.checkNotNullParameter(j78Var, "json");
        this.d = f2Var;
        this.e = j78Var.getSerializersModule();
    }

    @Override // defpackage.z0, defpackage.vj3
    public byte decodeByte() {
        f2 f2Var = this.d;
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            return jzg.toUByte(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type 'UByte' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }

    @Override // defpackage.vm2
    public int decodeElementIndex(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.z0, defpackage.vj3
    public int decodeInt() {
        f2 f2Var = this.d;
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            return jzg.toUInt(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type 'UInt' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }

    @Override // defpackage.z0, defpackage.vj3
    public long decodeLong() {
        f2 f2Var = this.d;
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            return jzg.toULong(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type 'ULong' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }

    @Override // defpackage.z0, defpackage.vj3
    public short decodeShort() {
        f2 f2Var = this.d;
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            return jzg.toUShort(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type 'UShort' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }

    @Override // defpackage.vj3, defpackage.vm2
    @dza
    public pje getSerializersModule() {
        return this.e;
    }
}
