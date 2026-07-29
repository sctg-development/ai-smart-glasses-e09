package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public abstract class v1 implements o57 {
    @Override // defpackage.o57
    @vn1
    public <T> o57 putObject(@ozb T instance, jo6<? super T> funnel) {
        funnel.funnel(instance, this);
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public final o57 putBoolean(boolean z) {
        return putByte(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putChar(char c) {
        putByte((byte) c);
        putByte((byte) (c >>> '\b'));
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public final o57 putDouble(double d) {
        return putLong(Double.doubleToRawLongBits(d));
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public final o57 putFloat(float f) {
        return putInt(Float.floatToRawIntBits(f));
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putInt(int i) {
        putByte((byte) i);
        putByte((byte) (i >>> 8));
        putByte((byte) (i >>> 16));
        putByte((byte) (i >>> 24));
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putLong(long l) {
        for (int i = 0; i < 64; i += 8) {
            putByte((byte) (l >>> i));
        }
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putShort(short s) {
        putByte((byte) s);
        putByte((byte) (s >>> 8));
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putString(CharSequence charSequence, Charset charset) {
        return putBytes(charSequence.toString().getBytes(charset));
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putUnencodedChars(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            putChar(charSequence.charAt(i));
        }
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putBytes(byte[] bytes) {
        return putBytes(bytes, 0, bytes.length);
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putBytes(byte[] bytes, int off, int len) {
        bqc.checkPositionIndexes(off, off + len, bytes.length);
        for (int i = 0; i < len; i++) {
            putByte(bytes[off + i]);
        }
        return this;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putBytes(ByteBuffer b) {
        if (b.hasArray()) {
            putBytes(b.array(), b.arrayOffset() + b.position(), b.remaining());
            t58.d(b, b.limit());
        } else {
            for (int iRemaining = b.remaining(); iRemaining > 0; iRemaining--) {
                putByte(b.get());
            }
        }
        return this;
    }
}
