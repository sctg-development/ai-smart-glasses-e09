package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public interface d57 {
    int bits();

    b57 hashBytes(ByteBuffer input);

    b57 hashBytes(byte[] input);

    b57 hashBytes(byte[] input, int off, int len);

    b57 hashInt(int input);

    b57 hashLong(long input);

    <T> b57 hashObject(@ozb T instance, jo6<? super T> funnel);

    b57 hashString(CharSequence input, Charset charset);

    b57 hashUnencodedChars(CharSequence input);

    o57 newHasher();

    o57 newHasher(int expectedInputSize);
}
