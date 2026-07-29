package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class nif implements rnd<InputStream, GifDrawable> {
    public static final String d = "StreamGifDecoder";
    public final List<ImageHeaderParser> a;
    public final rnd<ByteBuffer, GifDrawable> b;
    public final v60 c;

    public nif(List<ImageHeaderParser> list, rnd<ByteBuffer, GifDrawable> rndVar, v60 v60Var) {
        this.a = list;
        this.b = rndVar;
        this.c = v60Var;
    }

    private static byte[] inputStreamToBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            if (!Log.isLoggable(d, 5)) {
                return null;
            }
            Log.w(d, "Error reading data from stream", e);
            return null;
        }
    }

    @Override // defpackage.rnd
    public jnd<GifDrawable> decode(@kya InputStream inputStream, int i, int i2, @kya oqb oqbVar) throws IOException {
        byte[] bArrInputStreamToBytes = inputStreamToBytes(inputStream);
        if (bArrInputStreamToBytes == null) {
            return null;
        }
        return this.b.decode(ByteBuffer.wrap(bArrInputStreamToBytes), i, i2, oqbVar);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya InputStream inputStream, @kya oqb oqbVar) throws IOException {
        return !((Boolean) oqbVar.get(fu6.b)).booleanValue() && a.getType(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF;
    }
}
