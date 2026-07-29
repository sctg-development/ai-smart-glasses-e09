package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 28)
public final class mr7 implements rnd<InputStream, Bitmap> {
    public final r11 a = new r11();

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya InputStream inputStream, int i, int i2, @kya oqb oqbVar) throws IOException {
        return this.a.decode2(ImageDecoder.createSource(di1.fromStream(inputStream)), i, i2, oqbVar);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya InputStream inputStream, @kya oqb oqbVar) throws IOException {
        return true;
    }
}
