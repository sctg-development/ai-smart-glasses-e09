package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@rp4
public interface o57 extends utc {
    b57 hash();

    @Deprecated
    int hashCode();

    @Override // defpackage.utc
    @vn1
    o57 putBoolean(boolean b);

    @Override // defpackage.utc
    @vn1
    o57 putByte(byte b);

    @Override // defpackage.utc
    @vn1
    o57 putBytes(ByteBuffer bytes);

    @Override // defpackage.utc
    @vn1
    o57 putBytes(byte[] bytes);

    @Override // defpackage.utc
    @vn1
    o57 putBytes(byte[] bytes, int off, int len);

    @Override // defpackage.utc
    @vn1
    o57 putChar(char c);

    @Override // defpackage.utc
    @vn1
    o57 putDouble(double d);

    @Override // defpackage.utc
    @vn1
    o57 putFloat(float f);

    @Override // defpackage.utc
    @vn1
    o57 putInt(int i);

    @Override // defpackage.utc
    @vn1
    o57 putLong(long l);

    @vn1
    <T> o57 putObject(@ozb T instance, jo6<? super T> funnel);

    @Override // defpackage.utc
    @vn1
    o57 putShort(short s);

    @Override // defpackage.utc
    @vn1
    o57 putString(CharSequence charSequence, Charset charset);

    @Override // defpackage.utc
    @vn1
    o57 putUnencodedChars(CharSequence charSequence);
}
