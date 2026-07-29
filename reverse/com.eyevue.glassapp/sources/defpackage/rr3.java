package defpackage;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 28)
public final class rr3 implements ImageDecoder$OnHeaderDecodedListener {
    public static final String h = "ImageDecoder";
    public final h47 a = h47.getInstance();
    public final int b;
    public final int c;
    public final oj3 d;
    public final vf4 e;
    public final boolean f;
    public final trc g;

    public class a implements ImageDecoder$OnPartialImageListener {
        public a() {
        }

        public boolean onPartialImage(@kya ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public rr3(int i, int i2, @kya oqb oqbVar) {
        this.b = i;
        this.c = i2;
        this.d = (oj3) oqbVar.get(wf4.g);
        this.e = (vf4) oqbVar.get(vf4.h);
        ypb<Boolean> ypbVar = wf4.k;
        this.f = oqbVar.get(ypbVar) != null && ((Boolean) oqbVar.get(ypbVar)).booleanValue();
        this.g = (trc) oqbVar.get(wf4.h);
    }

    public void onHeaderDecoded(@kya ImageDecoder imageDecoder, @kya ImageDecoder.ImageInfo imageInfo, @kya ImageDecoder.Source source) {
        if (this.a.isHardwareConfigAllowed(this.b, this.c, this.f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.d == oj3.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float scaleFactor = this.e.getScaleFactor(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * scaleFactor);
        int iRound2 = Math.round(size.getHeight() * scaleFactor);
        if (Log.isLoggable(h, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Resizing from [");
            sb.append(size.getWidth());
            sb.append("x");
            sb.append(size.getHeight());
            sb.append("] to [");
            sb.append(iRound);
            sb.append("x");
            sb.append(iRound2);
            sb.append("] scaleFactor: ");
            sb.append(scaleFactor);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        trc trcVar = this.g;
        if (trcVar != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((trcVar == trc.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
