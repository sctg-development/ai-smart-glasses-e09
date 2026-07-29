package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 28)
public final class th1 implements rnd<ByteBuffer, Bitmap> {
    public final r11 a = new r11();

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya ByteBuffer byteBuffer, int i, int i2, @kya oqb oqbVar) throws IOException {
        return this.a.decode2(ImageDecoder.createSource(byteBuffer), i, i2, oqbVar);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya ByteBuffer byteBuffer, @kya oqb oqbVar) throws IOException {
        return true;
    }
}
