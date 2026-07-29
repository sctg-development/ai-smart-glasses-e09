package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class yi9 {

    @ow1(api = 21)
    public static final boolean u = true;
    public static final boolean v = false;
    public final MaterialButton a;

    @kya
    public mpe b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    @l1b
    public PorterDuff.Mode i;

    @l1b
    public ColorStateList j;

    @l1b
    public ColorStateList k;

    @l1b
    public ColorStateList l;

    @l1b
    public Drawable m;
    public boolean q;
    public LayerDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public yi9(MaterialButton materialButton, @kya mpe mpeVar) {
        this.a = materialButton;
        this.b = mpeVar;
    }

    private Drawable createBackground() {
        rp9 rp9Var = new rp9(this.b);
        rp9Var.initializeElevationOverlay(this.a.getContext());
        mi4.setTintList(rp9Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            mi4.setTintMode(rp9Var, mode);
        }
        rp9Var.setStroke(this.h, this.k);
        rp9 rp9Var2 = new rp9(this.b);
        rp9Var2.setTint(0);
        rp9Var2.setStroke(this.h, this.n ? ej9.getColor(this.a, R.attr.colorSurface) : 0);
        if (u) {
            rp9 rp9Var3 = new rp9(this.b);
            this.m = rp9Var3;
            mi4.setTint(rp9Var3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(zrd.sanitizeRippleDrawableColor(this.l), wrapDrawableWithInset(new LayerDrawable(new Drawable[]{rp9Var2, rp9Var})), this.m);
            this.s = rippleDrawable;
            return rippleDrawable;
        }
        yrd yrdVar = new yrd(this.b);
        this.m = yrdVar;
        mi4.setTintList(yrdVar, zrd.sanitizeRippleDrawableColor(this.l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{rp9Var2, rp9Var, this.m});
        this.s = layerDrawable;
        return wrapDrawableWithInset(layerDrawable);
    }

    @l1b
    private rp9 getMaterialShapeDrawable(boolean z) {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return u ? (rp9) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (rp9) this.s.getDrawable(!z ? 1 : 0);
    }

    @l1b
    private rp9 getSurfaceColorStrokeDrawable() {
        return getMaterialShapeDrawable(true);
    }

    private void setVerticalInsets(@a64 int i, @a64 int i2) {
        int paddingStart = vfh.getPaddingStart(this.a);
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = vfh.getPaddingEnd(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            updateBackground();
        }
        vfh.setPaddingRelative(this.a, paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    private void updateBackground() {
        this.a.setInternalBackground(createBackground());
        rp9 rp9VarB = b();
        if (rp9VarB != null) {
            rp9VarB.setElevation(this.t);
            rp9VarB.setState(this.a.getDrawableState());
        }
    }

    private void updateButtonShape(@kya mpe mpeVar) {
        if (v && !this.o) {
            int paddingStart = vfh.getPaddingStart(this.a);
            int paddingTop = this.a.getPaddingTop();
            int paddingEnd = vfh.getPaddingEnd(this.a);
            int paddingBottom = this.a.getPaddingBottom();
            updateBackground();
            vfh.setPaddingRelative(this.a, paddingStart, paddingTop, paddingEnd, paddingBottom);
            return;
        }
        if (b() != null) {
            b().setShapeAppearanceModel(mpeVar);
        }
        if (getSurfaceColorStrokeDrawable() != null) {
            getSurfaceColorStrokeDrawable().setShapeAppearanceModel(mpeVar);
        }
        if (getMaskDrawable() != null) {
            getMaskDrawable().setShapeAppearanceModel(mpeVar);
        }
    }

    private void updateStroke() {
        rp9 rp9VarB = b();
        rp9 surfaceColorStrokeDrawable = getSurfaceColorStrokeDrawable();
        if (rp9VarB != null) {
            rp9VarB.setStroke(this.h, this.k);
            if (surfaceColorStrokeDrawable != null) {
                surfaceColorStrokeDrawable.setStroke(this.h, this.n ? ej9.getColor(this.a, R.attr.colorSurface) : 0);
            }
        }
    }

    @kya
    private InsetDrawable wrapDrawableWithInset(Drawable drawable) {
        return new InsetDrawable(drawable, this.c, this.e, this.d, this.f);
    }

    public int a() {
        return this.g;
    }

    @l1b
    public rp9 b() {
        return getMaterialShapeDrawable(false);
    }

    @l1b
    public ColorStateList c() {
        return this.l;
    }

    @kya
    public mpe d() {
        return this.b;
    }

    @l1b
    public ColorStateList e() {
        return this.k;
    }

    public int f() {
        return this.h;
    }

    public ColorStateList g() {
        return this.j;
    }

    public int getInsetBottom() {
        return this.f;
    }

    public int getInsetTop() {
        return this.e;
    }

    @l1b
    public hqe getMaskDrawable() {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.s.getNumberOfLayers() > 2 ? (hqe) this.s.getDrawable(2) : (hqe) this.s.getDrawable(1);
    }

    public PorterDuff.Mode h() {
        return this.i;
    }

    public boolean i() {
        return this.o;
    }

    public boolean j() {
        return this.q;
    }

    public boolean k() {
        return this.r;
    }

    public void l(@kya TypedArray typedArray) {
        this.c = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetLeft, 0);
        this.d = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetRight, 0);
        this.e = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetTop, 0);
        this.f = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetBottom, 0);
        if (typedArray.hasValue(R.styleable.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.MaterialButton_cornerRadius, -1);
            this.g = dimensionPixelSize;
            r(this.b.withCornerSize(dimensionPixelSize));
            this.p = true;
        }
        this.h = typedArray.getDimensionPixelSize(R.styleable.MaterialButton_strokeWidth, 0);
        this.i = jjh.parseTintMode(typedArray.getInt(R.styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.j = qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialButton_backgroundTint);
        this.k = qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialButton_strokeColor);
        this.l = qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialButton_rippleColor);
        this.q = typedArray.getBoolean(R.styleable.MaterialButton_android_checkable, false);
        this.t = typedArray.getDimensionPixelSize(R.styleable.MaterialButton_elevation, 0);
        this.r = typedArray.getBoolean(R.styleable.MaterialButton_toggleCheckedStateOnClick, true);
        int paddingStart = vfh.getPaddingStart(this.a);
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = vfh.getPaddingEnd(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        if (typedArray.hasValue(R.styleable.MaterialButton_android_background)) {
            n();
        } else {
            updateBackground();
        }
        vfh.setPaddingRelative(this.a, paddingStart + this.c, paddingTop + this.e, paddingEnd + this.d, paddingBottom + this.f);
    }

    public void m(int i) {
        if (b() != null) {
            b().setTint(i);
        }
    }

    public void n() {
        this.o = true;
        this.a.setSupportBackgroundTintList(this.j);
        this.a.setSupportBackgroundTintMode(this.i);
    }

    public void o(boolean z) {
        this.q = z;
    }

    public void p(int i) {
        if (this.p && this.g == i) {
            return;
        }
        this.g = i;
        this.p = true;
        r(this.b.withCornerSize(i));
    }

    public void q(@l1b ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            boolean z = u;
            if (z && (this.a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.a.getBackground()).setColor(zrd.sanitizeRippleDrawableColor(colorStateList));
            } else {
                if (z || !(this.a.getBackground() instanceof yrd)) {
                    return;
                }
                ((yrd) this.a.getBackground()).setTintList(zrd.sanitizeRippleDrawableColor(colorStateList));
            }
        }
    }

    public void r(@kya mpe mpeVar) {
        this.b = mpeVar;
        updateButtonShape(mpeVar);
    }

    public void s(boolean z) {
        this.n = z;
        updateStroke();
    }

    public void setInsetBottom(@a64 int i) {
        setVerticalInsets(this.e, i);
    }

    public void setInsetTop(@a64 int i) {
        setVerticalInsets(i, this.f);
    }

    public void t(@l1b ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            updateStroke();
        }
    }

    public void u(int i) {
        if (this.h != i) {
            this.h = i;
            updateStroke();
        }
    }

    public void v(@l1b ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            if (b() != null) {
                mi4.setTintList(b(), this.j);
            }
        }
    }

    public void w(@l1b PorterDuff.Mode mode) {
        if (this.i != mode) {
            this.i = mode;
            if (b() == null || this.i == null) {
                return;
            }
            mi4.setTintMode(b(), this.i);
        }
    }

    public void x(boolean z) {
        this.r = z;
    }

    public void y(int i, int i2) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setBounds(this.c, this.e, i2 - this.d, i - this.f);
        }
    }
}
