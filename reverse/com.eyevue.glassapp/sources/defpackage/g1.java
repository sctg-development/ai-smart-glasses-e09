package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
public abstract class g1 implements et4, ym2 {
    @Override // defpackage.et4
    @dza
    public ym2 beginCollection(@dza hhe hheVar, int i) {
        return et4.a.beginCollection(this, hheVar, i);
    }

    @Override // defpackage.et4
    @dza
    public ym2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this;
    }

    @Override // defpackage.et4
    public void encodeBoolean(boolean z) {
        encodeValue(Boolean.valueOf(z));
    }

    @Override // defpackage.ym2
    public final void encodeBooleanElement(@dza hhe hheVar, int i, boolean z) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeBoolean(z);
        }
    }

    @Override // defpackage.et4
    public void encodeByte(byte b) {
        encodeValue(Byte.valueOf(b));
    }

    @Override // defpackage.ym2
    public final void encodeByteElement(@dza hhe hheVar, int i, byte b) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeByte(b);
        }
    }

    @Override // defpackage.et4
    public void encodeChar(char c) {
        encodeValue(Character.valueOf(c));
    }

    @Override // defpackage.ym2
    public final void encodeCharElement(@dza hhe hheVar, int i, char c) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeChar(c);
        }
    }

    @Override // defpackage.et4
    public void encodeDouble(double d) {
        encodeValue(Double.valueOf(d));
    }

    @Override // defpackage.ym2
    public final void encodeDoubleElement(@dza hhe hheVar, int i, double d) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeDouble(d);
        }
    }

    public boolean encodeElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return true;
    }

    @Override // defpackage.et4
    public void encodeEnum(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        encodeValue(Integer.valueOf(i));
    }

    @Override // defpackage.et4
    public void encodeFloat(float f) {
        encodeValue(Float.valueOf(f));
    }

    @Override // defpackage.ym2
    public final void encodeFloatElement(@dza hhe hheVar, int i, float f) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeFloat(f);
        }
    }

    @Override // defpackage.et4
    @dza
    public et4 encodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this;
    }

    @Override // defpackage.ym2
    @dza
    public final et4 encodeInlineElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return encodeElement(hheVar, i) ? encodeInline(hheVar.getElementDescriptor(i)) : zwa.a;
    }

    @Override // defpackage.et4
    public void encodeInt(int i) {
        encodeValue(Integer.valueOf(i));
    }

    @Override // defpackage.ym2
    public final void encodeIntElement(@dza hhe hheVar, int i, int i2) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeInt(i2);
        }
    }

    @Override // defpackage.et4
    public void encodeLong(long j) {
        encodeValue(Long.valueOf(j));
    }

    @Override // defpackage.ym2
    public final void encodeLongElement(@dza hhe hheVar, int i, long j) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeLong(j);
        }
    }

    @Override // defpackage.et4
    @j65
    public void encodeNotNullMark() {
        et4.a.encodeNotNullMark(this);
    }

    @Override // defpackage.et4
    public void encodeNull() {
        throw new fie("'null' is not supported by default");
    }

    @Override // defpackage.ym2
    public <T> void encodeNullableSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gieVar, "serializer");
        if (encodeElement(hheVar, i)) {
            encodeNullableSerializableValue(gieVar, t);
        }
    }

    @Override // defpackage.et4
    @j65
    public <T> void encodeNullableSerializableValue(@dza gie<? super T> gieVar, @k1b T t) {
        et4.a.encodeNullableSerializableValue(this, gieVar, t);
    }

    @Override // defpackage.ym2
    public <T> void encodeSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gieVar, "serializer");
        if (encodeElement(hheVar, i)) {
            encodeSerializableValue(gieVar, t);
        }
    }

    @Override // defpackage.et4
    public <T> void encodeSerializableValue(@dza gie<? super T> gieVar, T t) {
        et4.a.encodeSerializableValue(this, gieVar, t);
    }

    @Override // defpackage.et4
    public void encodeShort(short s) {
        encodeValue(Short.valueOf(s));
    }

    @Override // defpackage.ym2
    public final void encodeShortElement(@dza hhe hheVar, int i, short s) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (encodeElement(hheVar, i)) {
            encodeShort(s);
        }
    }

    @Override // defpackage.et4
    public void encodeString(@dza String str) {
        t08.checkNotNullParameter(str, "value");
        encodeValue(str);
    }

    @Override // defpackage.ym2
    public final void encodeStringElement(@dza hhe hheVar, int i, @dza String str) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(str, "value");
        if (encodeElement(hheVar, i)) {
            encodeString(str);
        }
    }

    public void encodeValue(@dza Object obj) {
        t08.checkNotNullParameter(obj, "value");
        throw new fie("Non-serializable " + sdd.getOrCreateKotlinClass(obj.getClass()) + " is not supported by " + sdd.getOrCreateKotlinClass(getClass()) + " encoder");
    }

    @Override // defpackage.ym2
    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
    }

    @Override // defpackage.ym2
    @j65
    public boolean shouldEncodeElementDefault(@dza hhe hheVar, int i) {
        return ym2.a.shouldEncodeElementDefault(this, hheVar, i);
    }
}
