package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nAbstractDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractDecoder.kt\nkotlinx/serialization/encoding/AbstractDecoder\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,81:1\n270#2,2:82\n*S KotlinDebug\n*F\n+ 1 AbstractDecoder.kt\nkotlinx/serialization/encoding/AbstractDecoder\n*L\n77#1:82,2\n*E\n"})
@j65
public abstract class z0 implements vj3, vm2 {
    public static /* synthetic */ Object decodeSerializableValue$default(z0 z0Var, t04 t04Var, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableValue");
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return z0Var.decodeSerializableValue(t04Var, obj);
    }

    @Override // defpackage.vj3
    @dza
    public vm2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this;
    }

    @Override // defpackage.vj3
    public boolean decodeBoolean() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objDecodeValue).booleanValue();
    }

    @Override // defpackage.vm2
    public final boolean decodeBooleanElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeBoolean();
    }

    @Override // defpackage.vj3
    public byte decodeByte() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objDecodeValue).byteValue();
    }

    @Override // defpackage.vm2
    public final byte decodeByteElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeByte();
    }

    @Override // defpackage.vj3
    public char decodeChar() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objDecodeValue).charValue();
    }

    @Override // defpackage.vm2
    public final char decodeCharElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeChar();
    }

    @Override // defpackage.vm2
    public int decodeCollectionSize(@dza hhe hheVar) {
        return vm2.b.decodeCollectionSize(this, hheVar);
    }

    @Override // defpackage.vj3
    public double decodeDouble() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objDecodeValue).doubleValue();
    }

    @Override // defpackage.vm2
    public final double decodeDoubleElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeDouble();
    }

    @Override // defpackage.vj3
    public int decodeEnum(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objDecodeValue).intValue();
    }

    @Override // defpackage.vj3
    public float decodeFloat() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objDecodeValue).floatValue();
    }

    @Override // defpackage.vm2
    public final float decodeFloatElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeFloat();
    }

    @Override // defpackage.vj3
    @dza
    public vj3 decodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this;
    }

    @Override // defpackage.vm2
    @dza
    public vj3 decodeInlineElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeInline(hheVar.getElementDescriptor(i));
    }

    @Override // defpackage.vj3
    public int decodeInt() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objDecodeValue).intValue();
    }

    @Override // defpackage.vm2
    public final int decodeIntElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeInt();
    }

    @Override // defpackage.vj3
    public long decodeLong() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objDecodeValue).longValue();
    }

    @Override // defpackage.vm2
    public final long decodeLongElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeLong();
    }

    @Override // defpackage.vj3
    public boolean decodeNotNullMark() {
        return true;
    }

    @Override // defpackage.vj3
    @k1b
    public Void decodeNull() {
        return null;
    }

    @Override // defpackage.vm2
    @k1b
    public final <T> T decodeNullableSerializableElement(@dza hhe hheVar, int i, @dza t04<? extends T> t04Var, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (t04Var.getDescriptor().isNullable() || decodeNotNullMark()) ? (T) decodeSerializableValue(t04Var, t) : (T) decodeNull();
    }

    @Override // defpackage.vj3
    @j65
    @k1b
    public <T> T decodeNullableSerializableValue(@dza t04<? extends T> t04Var) {
        return (T) vj3.a.decodeNullableSerializableValue(this, t04Var);
    }

    @Override // defpackage.vm2
    @j65
    public boolean decodeSequentially() {
        return vm2.b.decodeSequentially(this);
    }

    public <T> T decodeSerializableElement(@dza hhe hheVar, int i, @dza t04<? extends T> t04Var, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (T) decodeSerializableValue(t04Var, t);
    }

    @Override // defpackage.vj3
    public <T> T decodeSerializableValue(@dza t04<? extends T> t04Var) {
        return (T) vj3.a.decodeSerializableValue(this, t04Var);
    }

    @Override // defpackage.vj3
    public short decodeShort() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objDecodeValue).shortValue();
    }

    @Override // defpackage.vm2
    public final short decodeShortElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeShort();
    }

    @Override // defpackage.vj3
    @dza
    public String decodeString() {
        Object objDecodeValue = decodeValue();
        t08.checkNotNull(objDecodeValue, "null cannot be cast to non-null type kotlin.String");
        return (String) objDecodeValue;
    }

    @Override // defpackage.vm2
    @dza
    public final String decodeStringElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeString();
    }

    @dza
    public Object decodeValue() {
        throw new fie(sdd.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
    }

    public <T> T decodeSerializableValue(@dza t04<? extends T> t04Var, @k1b T t) {
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (T) decodeSerializableValue(t04Var);
    }
}
