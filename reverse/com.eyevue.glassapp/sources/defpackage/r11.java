package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 28)
public final class r11 implements rnd<ImageDecoder.Source, Bitmap> {
    public static final String b = "BitmapImageDecoder";
    public final y11 a = new z11();

    @Override // defpackage.rnd
    public /* bridge */ /* synthetic */ jnd<Bitmap> decode(@kya ImageDecoder.Source source, int i, int i2, @kya oqb oqbVar) throws IOException {
        return decode2(q11.a(source), i, i2, oqbVar);
    }

    @Override // defpackage.rnd
    public /* bridge */ /* synthetic */ boolean handles(@kya ImageDecoder.Source source, @kya oqb oqbVar) throws IOException {
        return handles2(q11.a(source), oqbVar);
    }

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    public jnd<Bitmap> decode2(@kya ImageDecoder.Source source, int i, int i2, @kya oqb oqbVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new rr3(i, i2, oqbVar));
        if (Log.isLoggable(b, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Decoded [");
            sb.append(bitmapDecodeBitmap.getWidth());
            sb.append("x");
            sb.append(bitmapDecodeBitmap.getHeight());
            sb.append("] for [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("]");
        }
        return new c21(bitmapDecodeBitmap, this.a);
    }

    /* JADX INFO: renamed from: handles, reason: avoid collision after fix types in other method */
    public boolean handles2(@kya ImageDecoder.Source source, @kya oqb oqbVar) throws IOException {
        return true;
    }
}
