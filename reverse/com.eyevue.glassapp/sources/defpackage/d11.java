package defpackage;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class d11 implements sod<Bitmap, byte[]> {
    public final Bitmap.CompressFormat a;
    public final int b;

    public d11() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // defpackage.sod
    @l1b
    public jnd<byte[]> transcode(@kya jnd<Bitmap> jndVar, @kya oqb oqbVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        jndVar.get().compress(this.a, this.b, byteArrayOutputStream);
        jndVar.recycle();
        return new dj1(byteArrayOutputStream.toByteArray());
    }

    public d11(@kya Bitmap.CompressFormat compressFormat, int i) {
        this.a = compressFormat;
        this.b = i;
    }
}
