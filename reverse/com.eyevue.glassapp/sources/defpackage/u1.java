package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public abstract class u1 implements d57 {
    @Override // defpackage.d57
    public b57 hashBytes(byte[] input) {
        return hashBytes(input, 0, input.length);
    }

    @Override // defpackage.d57
    public b57 hashInt(int input) {
        return newHasher(4).putInt(input).hash();
    }

    @Override // defpackage.d57
    public b57 hashLong(long input) {
        return newHasher(8).putLong(input).hash();
    }

    @Override // defpackage.d57
    public <T> b57 hashObject(@ozb T instance, jo6<? super T> funnel) {
        return newHasher().putObject(instance, funnel).hash();
    }

    @Override // defpackage.d57
    public b57 hashString(CharSequence input, Charset charset) {
        return newHasher().putString(input, charset).hash();
    }

    @Override // defpackage.d57
    public b57 hashUnencodedChars(CharSequence input) {
        return newHasher(input.length() * 2).putUnencodedChars(input).hash();
    }

    @Override // defpackage.d57
    public o57 newHasher(int expectedInputSize) {
        bqc.checkArgument(expectedInputSize >= 0, "expectedInputSize must be >= 0 but was %s", expectedInputSize);
        return newHasher();
    }

    @Override // defpackage.d57
    public b57 hashBytes(byte[] input, int off, int len) {
        bqc.checkPositionIndexes(off, off + len, input.length);
        return newHasher(len).putBytes(input, off, len).hash();
    }

    @Override // defpackage.d57
    public b57 hashBytes(ByteBuffer input) {
        return newHasher(input.remaining()).putBytes(input).hash();
    }
}
