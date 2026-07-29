package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class z1g {
    public float c;

    @l1b
    public g1g f;
    public final TextPaint a = new TextPaint(1);
    public final i1g b = new a();
    public boolean d = true;

    @l1b
    public WeakReference<b> e = new WeakReference<>(null);

    public class a extends i1g {
        public a() {
        }

        @Override // defpackage.i1g
        public void onFontRetrievalFailed(int i) {
            z1g.this.d = true;
            b bVar = (b) z1g.this.e.get();
            if (bVar != null) {
                bVar.onTextSizeChange();
            }
        }

        @Override // defpackage.i1g
        public void onFontRetrieved(@kya Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            z1g.this.d = true;
            b bVar = (b) z1g.this.e.get();
            if (bVar != null) {
                bVar.onTextSizeChange();
            }
        }
    }

    public interface b {
        @kya
        int[] getState();

        boolean onStateChange(int[] iArr);

        void onTextSizeChange();
    }

    public z1g(@l1b b bVar) {
        setDelegate(bVar);
    }

    private float calculateTextWidth(@l1b CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.a.measureText(charSequence, 0, charSequence.length());
    }

    @l1b
    public g1g getTextAppearance() {
        return this.f;
    }

    @kya
    public TextPaint getTextPaint() {
        return this.a;
    }

    public float getTextWidth(String str) {
        if (!this.d) {
            return this.c;
        }
        float fCalculateTextWidth = calculateTextWidth(str);
        this.c = fCalculateTextWidth;
        this.d = false;
        return fCalculateTextWidth;
    }

    public boolean isTextWidthDirty() {
        return this.d;
    }

    public void setDelegate(@l1b b bVar) {
        this.e = new WeakReference<>(bVar);
    }

    public void setTextAppearance(@l1b g1g g1gVar, Context context) {
        if (this.f != g1gVar) {
            this.f = g1gVar;
            if (g1gVar != null) {
                g1gVar.updateMeasureState(context, this.a, this.b);
                b bVar = this.e.get();
                if (bVar != null) {
                    this.a.drawableState = bVar.getState();
                }
                g1gVar.updateDrawState(context, this.a, this.b);
                this.d = true;
            }
            b bVar2 = this.e.get();
            if (bVar2 != null) {
                bVar2.onTextSizeChange();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void setTextWidthDirty(boolean z) {
        this.d = z;
    }

    public void updateTextPaintDrawState(Context context) {
        this.f.updateDrawState(context, this.a, this.b);
    }
}
