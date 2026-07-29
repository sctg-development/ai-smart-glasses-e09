package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class g1g {
    public static final String r = "TextAppearance";
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;

    @l1b
    public final ColorStateList a;

    @l1b
    public final ColorStateList b;

    @l1b
    public final ColorStateList c;

    @l1b
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;
    public final float h;
    public final float i;
    public final float j;
    public final boolean k;
    public final float l;

    @l1b
    public ColorStateList m;
    public float n;

    @fd6
    public final int o;
    public boolean p = false;
    public Typeface q;

    public class a extends vod.f {
        public final /* synthetic */ i1g a;

        public a(i1g i1gVar) {
            this.a = i1gVar;
        }

        @Override // vod.f
        /* JADX INFO: renamed from: onFontRetrievalFailed */
        public void lambda$callbackFailAsync$1(int i) {
            g1g.this.p = true;
            this.a.onFontRetrievalFailed(i);
        }

        @Override // vod.f
        /* JADX INFO: renamed from: onFontRetrieved */
        public void lambda$callbackSuccessAsync$0(@kya Typeface typeface) {
            g1g g1gVar = g1g.this;
            g1gVar.q = Typeface.create(typeface, g1gVar.e);
            g1g.this.p = true;
            this.a.onFontRetrieved(g1g.this.q, false);
        }
    }

    public class b extends i1g {
        public final /* synthetic */ Context a;
        public final /* synthetic */ TextPaint b;
        public final /* synthetic */ i1g c;

        public b(Context context, TextPaint textPaint, i1g i1gVar) {
            this.a = context;
            this.b = textPaint;
            this.c = i1gVar;
        }

        @Override // defpackage.i1g
        public void onFontRetrievalFailed(int i) {
            this.c.onFontRetrievalFailed(i);
        }

        @Override // defpackage.i1g
        public void onFontRetrieved(@kya Typeface typeface, boolean z) {
            g1g.this.updateTextPaintMeasureState(this.a, this.b, typeface);
            this.c.onFontRetrieved(typeface, z);
        }
    }

    public g1g(@kya Context context, @qnf int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.TextAppearance);
        setTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.TextAppearance_android_textSize, 0.0f));
        setTextColor(qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.TextAppearance_android_textColor));
        this.a = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.TextAppearance_android_textColorHint);
        this.b = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.TextAppearance_android_textColorLink);
        this.e = typedArrayObtainStyledAttributes.getInt(R.styleable.TextAppearance_android_textStyle, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.TextAppearance_android_typeface, 1);
        int iA = qp9.a(typedArrayObtainStyledAttributes, R.styleable.TextAppearance_fontFamily, R.styleable.TextAppearance_android_fontFamily);
        this.o = typedArrayObtainStyledAttributes.getResourceId(iA, 0);
        this.d = typedArrayObtainStyledAttributes.getString(iA);
        this.g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
        this.c = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.TextAppearance_android_shadowColor);
        this.h = typedArrayObtainStyledAttributes.getFloat(R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getFloat(R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getFloat(R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, R.styleable.MaterialTextAppearance);
        this.k = typedArrayObtainStyledAttributes2.hasValue(R.styleable.MaterialTextAppearance_android_letterSpacing);
        this.l = typedArrayObtainStyledAttributes2.getFloat(R.styleable.MaterialTextAppearance_android_letterSpacing, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void createFallbackFont() {
        String str;
        if (this.q == null && (str = this.d) != null) {
            this.q = Typeface.create(str, this.e);
        }
        if (this.q == null) {
            int i = this.f;
            if (i == 1) {
                this.q = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.q = Typeface.SERIF;
            } else if (i != 3) {
                this.q = Typeface.DEFAULT;
            } else {
                this.q = Typeface.MONOSPACE;
            }
            this.q = Typeface.create(this.q, this.e);
        }
    }

    private boolean shouldLoadFontSynchronously(Context context) {
        if (h1g.shouldLoadFontSynchronously()) {
            return true;
        }
        int i = this.o;
        return (i != 0 ? vod.getCachedFont(context, i) : null) != null;
    }

    public Typeface getFallbackFont() {
        createFallbackFont();
        return this.q;
    }

    @kya
    @mkh
    public Typeface getFont(@kya Context context) {
        if (this.p) {
            return this.q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface font = vod.getFont(context, this.o);
                this.q = font;
                if (font != null) {
                    this.q = Typeface.create(font, this.e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception unused2) {
                StringBuilder sb = new StringBuilder();
                sb.append("Error loading font ");
                sb.append(this.d);
            }
        }
        createFallbackFont();
        this.p = true;
        return this.q;
    }

    public void getFontAsync(@kya Context context, @kya i1g i1gVar) {
        if (shouldLoadFontSynchronously(context)) {
            getFont(context);
        } else {
            createFallbackFont();
        }
        int i = this.o;
        if (i == 0) {
            this.p = true;
        }
        if (this.p) {
            i1gVar.onFontRetrieved(this.q, true);
            return;
        }
        try {
            vod.getFont(context, i, new a(i1gVar), null);
        } catch (Resources.NotFoundException unused) {
            this.p = true;
            i1gVar.onFontRetrievalFailed(1);
        } catch (Exception unused2) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error loading font ");
            sb.append(this.d);
            this.p = true;
            i1gVar.onFontRetrievalFailed(-3);
        }
    }

    @l1b
    public ColorStateList getTextColor() {
        return this.m;
    }

    public float getTextSize() {
        return this.n;
    }

    public void setTextColor(@l1b ColorStateList colorStateList) {
        this.m = colorStateList;
    }

    public void setTextSize(float f) {
        this.n = f;
    }

    public void updateDrawState(@kya Context context, @kya TextPaint textPaint, @kya i1g i1gVar) {
        updateMeasureState(context, textPaint, i1gVar);
        ColorStateList colorStateList = this.m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.j;
        float f2 = this.h;
        float f3 = this.i;
        ColorStateList colorStateList2 = this.c;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void updateMeasureState(@kya Context context, @kya TextPaint textPaint, @kya i1g i1gVar) {
        if (shouldLoadFontSynchronously(context)) {
            updateTextPaintMeasureState(context, textPaint, getFont(context));
        } else {
            getFontAsync(context, textPaint, i1gVar);
        }
    }

    public void updateTextPaintMeasureState(@kya Context context, @kya TextPaint textPaint, @kya Typeface typeface) {
        Typeface typefaceMaybeCopyWithFontWeightAdjustment = nwg.maybeCopyWithFontWeightAdjustment(context, typeface);
        if (typefaceMaybeCopyWithFontWeightAdjustment != null) {
            typeface = typefaceMaybeCopyWithFontWeightAdjustment;
        }
        textPaint.setTypeface(typeface);
        int i = this.e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.n);
        if (this.k) {
            textPaint.setLetterSpacing(this.l);
        }
    }

    public void getFontAsync(@kya Context context, @kya TextPaint textPaint, @kya i1g i1gVar) {
        updateTextPaintMeasureState(context, textPaint, getFallbackFont());
        getFontAsync(context, new b(context, textPaint, i1gVar));
    }
}
