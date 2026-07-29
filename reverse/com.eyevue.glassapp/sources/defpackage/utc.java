package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@rp4
public interface utc {
    @vn1
    utc putBoolean(boolean b);

    @vn1
    utc putByte(byte b);

    @vn1
    utc putBytes(ByteBuffer bytes);

    @vn1
    utc putBytes(byte[] bytes);

    @vn1
    utc putBytes(byte[] bytes, int off, int len);

    @vn1
    utc putChar(char c);

    @vn1
    utc putDouble(double d);

    @vn1
    utc putFloat(float f);

    @vn1
    utc putInt(int i);

    @vn1
    utc putLong(long l);

    @vn1
    utc putShort(short s);

    @vn1
    utc putString(CharSequence charSequence, Charset charset);

    @vn1
    utc putUnencodedChars(CharSequence charSequence);
}
