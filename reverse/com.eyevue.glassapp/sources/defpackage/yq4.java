package defpackage;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
public abstract class yq4 extends ReplacementSpan {

    @kya
    public final fwg b;
    public final Paint.FontMetricsInt a = new Paint.FontMetricsInt();
    public short c = -1;
    public short d = -1;
    public float e = 1.0f;

    @fpd({fpd.a.LIBRARY})
    public yq4(@kya fwg fwgVar) {
        fqc.checkNotNull(fwgVar, "rasterizer cannot be null");
        this.b = fwgVar;
    }

    @fpd({fpd.a.LIBRARY})
    public final float a() {
        return this.e;
    }

    @fpd({fpd.a.LIBRARY})
    public final int b() {
        return this.c;
    }

    @fpd({fpd.a.TESTS})
    public final int getHeight() {
        return this.d;
    }

    @fpd({fpd.a.TESTS})
    public final int getId() {
        return getTypefaceRasterizer().getId();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@kya Paint paint, @nrf({"UnknownNullness"}) CharSequence charSequence, int i, int i2, @l1b Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.a);
        Paint.FontMetricsInt fontMetricsInt2 = this.a;
        this.e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.b.getHeight();
        this.d = (short) (this.b.getHeight() * this.e);
        short width = (short) (this.b.getWidth() * this.e);
        this.c = width;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return width;
    }

    @kya
    public final fwg getTypefaceRasterizer() {
        return this.b;
    }
}
