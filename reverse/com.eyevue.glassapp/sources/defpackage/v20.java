package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class v20 {
    public static final int n = -1;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;

    @kya
    public final TextView a;
    public ddg b;
    public ddg c;
    public ddg d;
    public ddg e;
    public ddg f;
    public ddg g;
    public ddg h;

    @kya
    public final w20 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public class a extends vod.f {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ WeakReference c;

        public a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.b = i2;
            this.c = weakReference;
        }

        @Override // vod.f
        /* JADX INFO: renamed from: onFontRetrievalFailed */
        public void lambda$callbackFailAsync$1(int i) {
        }

        @Override // vod.f
        /* JADX INFO: renamed from: onFontRetrieved */
        public void lambda$callbackSuccessAsync$0(@kya Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = g.a(typeface, i, (this.b & 2) != 0);
            }
            v20.this.l(this.c, typeface);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Typeface b;
        public final /* synthetic */ int c;

        public b(TextView textView, Typeface typeface, int i) {
            this.a = textView;
            this.b = typeface;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTypeface(this.b, this.c);
        }
    }

    @smd(17)
    public static class c {
        private c() {
        }

        @la4
        public static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        @la4
        public static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        @la4
        public static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    @smd(21)
    public static class d {
        private d() {
        }

        @la4
        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    @smd(24)
    public static class e {
        private e() {
        }

        @la4
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @la4
        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    @smd(26)
    public static class f {
        private f() {
        }

        @la4
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @la4
        public static void b(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @la4
        public static void c(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @la4
        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    @smd(28)
    public static class g {
        private g() {
        }

        @la4
        public static Typeface a(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    public v20(@kya TextView textView) {
        this.a = textView;
        this.i = new w20(textView);
    }

    private void applyCompoundDrawableTint(Drawable drawable, ddg ddgVar) {
        if (drawable == null || ddgVar == null) {
            return;
        }
        j20.e(drawable, ddgVar, this.a.getDrawableState());
    }

    private static ddg createTintInfo(Context context, j20 j20Var, int i) {
        ColorStateList colorStateListC = j20Var.c(context, i);
        if (colorStateListC == null) {
            return null;
        }
        ddg ddgVar = new ddg();
        ddgVar.d = true;
        ddgVar.a = colorStateListC;
        return ddgVar;
    }

    private void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = c.a(this.a);
            TextView textView = this.a;
            if (drawable5 == null) {
                drawable5 = drawableArrA[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrA[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrA[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrA[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrA2 = c.a(this.a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.a;
            if (drawable2 == null) {
                drawable2 = drawableArrA2[1];
            }
            Drawable drawable8 = drawableArrA2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrA2[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView3 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void setCompoundTints() {
        ddg ddgVar = this.h;
        this.b = ddgVar;
        this.c = ddgVar;
        this.d = ddgVar;
        this.e = ddgVar;
        this.f = ddgVar;
        this.g = ddgVar;
    }

    private void setTextSizeInternal(int i, float f2) {
        this.i.o(i, f2);
    }

    private void updateTypefaceAndStyle(Context context, fdg fdgVar) {
        String string;
        this.j = fdgVar.getInt(R.styleable.TextAppearance_android_textStyle, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int i2 = fdgVar.getInt(R.styleable.TextAppearance_android_textFontWeight, -1);
            this.k = i2;
            if (i2 != -1) {
                this.j &= 2;
            }
        }
        if (!fdgVar.hasValue(R.styleable.TextAppearance_android_fontFamily) && !fdgVar.hasValue(R.styleable.TextAppearance_fontFamily)) {
            if (fdgVar.hasValue(R.styleable.TextAppearance_android_typeface)) {
                this.m = false;
                int i3 = fdgVar.getInt(R.styleable.TextAppearance_android_typeface, 1);
                if (i3 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i3 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i4 = fdgVar.hasValue(R.styleable.TextAppearance_fontFamily) ? R.styleable.TextAppearance_fontFamily : R.styleable.TextAppearance_android_fontFamily;
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface font = fdgVar.getFont(i4, this.j, new a(i5, i6, new WeakReference(this.a)));
                if (font != null) {
                    if (i < 28 || this.k == -1) {
                        this.l = font;
                    } else {
                        this.l = g.a(Typeface.create(font, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = fdgVar.getString(i4)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = g.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }

    public void a() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            applyCompoundDrawableTint(compoundDrawables[0], this.b);
            applyCompoundDrawableTint(compoundDrawables[1], this.c);
            applyCompoundDrawableTint(compoundDrawables[2], this.d);
            applyCompoundDrawableTint(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] drawableArrA = c.a(this.a);
        applyCompoundDrawableTint(drawableArrA[0], this.f);
        applyCompoundDrawableTint(drawableArrA[2], this.g);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void b() {
        this.i.a();
    }

    public int c() {
        return this.i.c();
    }

    public int d() {
        return this.i.d();
    }

    public int e() {
        return this.i.e();
    }

    public int[] f() {
        return this.i.f();
    }

    public int g() {
        return this.i.g();
    }

    @l1b
    public ColorStateList h() {
        ddg ddgVar = this.h;
        if (ddgVar != null) {
            return ddgVar.a;
        }
        return null;
    }

    @l1b
    public PorterDuff.Mode i() {
        ddg ddgVar = this.h;
        if (ddgVar != null) {
            return ddgVar.b;
        }
        return null;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean j() {
        return this.i.j();
    }

    @nrf({"NewApi"})
    public void k(@l1b AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        boolean z3;
        Context context = this.a.getContext();
        j20 j20Var = j20.get();
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.AppCompatTextHelper, i, 0);
        TextView textView = this.a;
        vfh.saveAttributeDataForStyleable(textView, textView.getContext(), R.styleable.AppCompatTextHelper, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        int resourceId = fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.b = createTintInfo(context, j20Var, fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatTextHelper_android_drawableTop)) {
            this.c = createTintInfo(context, j20Var, fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatTextHelper_android_drawableRight)) {
            this.d = createTintInfo(context, j20Var, fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.e = createTintInfo(context, j20Var, fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f = createTintInfo(context, j20Var, fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.g = createTintInfo(context, j20Var, fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        fdgVarObtainStyledAttributes.recycle();
        boolean z4 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId != -1) {
            fdg fdgVarObtainStyledAttributes2 = fdg.obtainStyledAttributes(context, resourceId, R.styleable.TextAppearance);
            if (z4 || !fdgVarObtainStyledAttributes2.hasValue(R.styleable.TextAppearance_textAllCaps)) {
                z = false;
                z2 = false;
            } else {
                z = fdgVarObtainStyledAttributes2.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
                z2 = true;
            }
            updateTypefaceAndStyle(context, fdgVarObtainStyledAttributes2);
            string = fdgVarObtainStyledAttributes2.hasValue(R.styleable.TextAppearance_textLocale) ? fdgVarObtainStyledAttributes2.getString(R.styleable.TextAppearance_textLocale) : null;
            string2 = fdgVarObtainStyledAttributes2.hasValue(R.styleable.TextAppearance_fontVariationSettings) ? fdgVarObtainStyledAttributes2.getString(R.styleable.TextAppearance_fontVariationSettings) : null;
            fdgVarObtainStyledAttributes2.recycle();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        fdg fdgVarObtainStyledAttributes3 = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.TextAppearance, i, 0);
        if (z4 || !fdgVarObtainStyledAttributes3.hasValue(R.styleable.TextAppearance_textAllCaps)) {
            z3 = z2;
        } else {
            z = fdgVarObtainStyledAttributes3.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
            z3 = true;
        }
        if (fdgVarObtainStyledAttributes3.hasValue(R.styleable.TextAppearance_textLocale)) {
            string = fdgVarObtainStyledAttributes3.getString(R.styleable.TextAppearance_textLocale);
        }
        if (fdgVarObtainStyledAttributes3.hasValue(R.styleable.TextAppearance_fontVariationSettings)) {
            string2 = fdgVarObtainStyledAttributes3.getString(R.styleable.TextAppearance_fontVariationSettings);
        }
        if (i2 >= 28 && fdgVarObtainStyledAttributes3.hasValue(R.styleable.TextAppearance_android_textSize) && fdgVarObtainStyledAttributes3.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        updateTypefaceAndStyle(context, fdgVarObtainStyledAttributes3);
        fdgVarObtainStyledAttributes3.recycle();
        if (!z4 && z3) {
            q(z);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.a.setTypeface(typeface, this.j);
            } else {
                this.a.setTypeface(typeface);
            }
        }
        if (string2 != null) {
            f.d(this.a, string2);
        }
        if (string != null) {
            e.b(this.a, e.a(string));
        }
        this.i.k(attributeSet, i);
        if (mjh.c && this.i.g() != 0) {
            int[] iArrF = this.i.f();
            if (iArrF.length > 0) {
                if (f.a(this.a) != -1.0f) {
                    f.b(this.a, this.i.d(), this.i.c(), this.i.e(), 0);
                } else {
                    f.c(this.a, iArrF, 0);
                }
            }
        }
        fdg fdgVarObtainStyledAttributes4 = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.AppCompatTextView);
        int resourceId2 = fdgVarObtainStyledAttributes4.getResourceId(R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawable = resourceId2 != -1 ? j20Var.getDrawable(context, resourceId2) : null;
        int resourceId3 = fdgVarObtainStyledAttributes4.getResourceId(R.styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawable2 = resourceId3 != -1 ? j20Var.getDrawable(context, resourceId3) : null;
        int resourceId4 = fdgVarObtainStyledAttributes4.getResourceId(R.styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawable3 = resourceId4 != -1 ? j20Var.getDrawable(context, resourceId4) : null;
        int resourceId5 = fdgVarObtainStyledAttributes4.getResourceId(R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawable4 = resourceId5 != -1 ? j20Var.getDrawable(context, resourceId5) : null;
        int resourceId6 = fdgVarObtainStyledAttributes4.getResourceId(R.styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawable5 = resourceId6 != -1 ? j20Var.getDrawable(context, resourceId6) : null;
        int resourceId7 = fdgVarObtainStyledAttributes4.getResourceId(R.styleable.AppCompatTextView_drawableEndCompat, -1);
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4, drawable5, resourceId7 != -1 ? j20Var.getDrawable(context, resourceId7) : null);
        if (fdgVarObtainStyledAttributes4.hasValue(R.styleable.AppCompatTextView_drawableTint)) {
            j7g.setCompoundDrawableTintList(this.a, fdgVarObtainStyledAttributes4.getColorStateList(R.styleable.AppCompatTextView_drawableTint));
        }
        if (fdgVarObtainStyledAttributes4.hasValue(R.styleable.AppCompatTextView_drawableTintMode)) {
            j7g.setCompoundDrawableTintMode(this.a, ej4.parseTintMode(fdgVarObtainStyledAttributes4.getInt(R.styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int dimensionPixelSize = fdgVarObtainStyledAttributes4.getDimensionPixelSize(R.styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int dimensionPixelSize2 = fdgVarObtainStyledAttributes4.getDimensionPixelSize(R.styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int dimensionPixelSize3 = fdgVarObtainStyledAttributes4.getDimensionPixelSize(R.styleable.AppCompatTextView_lineHeight, -1);
        fdgVarObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            j7g.setFirstBaselineToTopHeight(this.a, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            j7g.setLastBaselineToBottomHeight(this.a, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            j7g.setLineHeight(this.a, dimensionPixelSize3);
        }
    }

    public void l(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.m) {
            this.l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (vfh.isAttachedToWindow(textView)) {
                    textView.post(new b(textView, typeface, this.j));
                } else {
                    textView.setTypeface(typeface, this.j);
                }
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void m(boolean z, int i, int i2, int i3, int i4) {
        if (mjh.c) {
            return;
        }
        b();
    }

    public void n() {
        a();
    }

    public void o(Context context, int i) {
        String string;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, i, R.styleable.TextAppearance);
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.TextAppearance_textAllCaps)) {
            q(fdgVarObtainStyledAttributes.getBoolean(R.styleable.TextAppearance_textAllCaps, false));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textSize) && fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        updateTypefaceAndStyle(context, fdgVarObtainStyledAttributes);
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.TextAppearance_fontVariationSettings) && (string = fdgVarObtainStyledAttributes.getString(R.styleable.TextAppearance_fontVariationSettings)) != null) {
            f.d(this.a, string);
        }
        fdgVarObtainStyledAttributes.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    public void p(@kya TextView textView, @l1b InputConnection inputConnection, @kya EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        zo4.setInitialSurroundingText(editorInfo, textView.getText());
    }

    public void q(boolean z) {
        this.a.setAllCaps(z);
    }

    public void r(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.i.l(i, i2, i3, i4);
    }

    public void s(@kya int[] iArr, int i) throws IllegalArgumentException {
        this.i.m(iArr, i);
    }

    public void t(int i) {
        this.i.n(i);
    }

    public void u(@l1b ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new ddg();
        }
        ddg ddgVar = this.h;
        ddgVar.a = colorStateList;
        ddgVar.d = colorStateList != null;
        setCompoundTints();
    }

    public void v(@l1b PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new ddg();
        }
        ddg ddgVar = this.h;
        ddgVar.b = mode;
        ddgVar.c = mode != null;
        setCompoundTints();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void w(int i, float f2) {
        if (mjh.c || j()) {
            return;
        }
        setTextSizeInternal(i, f2);
    }
}
