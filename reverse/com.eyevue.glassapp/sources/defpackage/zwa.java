package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zwa extends g1 {

    @dza
    public static final zwa a = new zwa();

    @dza
    public static final pje b = rje.EmptySerializersModule();

    private zwa() {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeBoolean(boolean z) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeByte(byte b2) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeChar(char c) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeDouble(double d) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeEnum(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeFloat(float f) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeInt(int i) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeLong(long j) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeNull() {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeShort(short s) {
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeString(@dza String str) {
        t08.checkNotNullParameter(str, "value");
    }

    @Override // defpackage.g1
    public void encodeValue(@dza Object obj) {
        t08.checkNotNullParameter(obj, "value");
    }

    @Override // defpackage.et4, defpackage.ym2
    @dza
    public pje getSerializersModule() {
        return b;
    }
}
