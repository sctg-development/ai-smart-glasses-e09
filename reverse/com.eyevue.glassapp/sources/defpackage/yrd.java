package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class yrd extends Drawable implements hqe, bdg {
    public b a;

    public static final class b extends Drawable.ConstantState {

        @kya
        public rp9 a;
        public boolean b;

        public b(rp9 rp9Var) {
            this.a = rp9Var;
            this.b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @kya
        public yrd newDrawable() {
            return new yrd(new b(this));
        }

        public b(@kya b bVar) {
            this.a = (rp9) bVar.a.getConstantState().newDrawable();
            this.b = bVar.b;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.a;
        if (bVar.b) {
            bVar.a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @l1b
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.a.a.getOpacity();
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return this.a.a.getShapeAppearanceModel();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@kya Rect rect) {
        super.onBoundsChange(rect);
        this.a.a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@kya int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.a.a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zShouldDrawRippleCompat = zrd.shouldDrawRippleCompat(iArr);
        b bVar = this.a;
        if (bVar.b == zShouldDrawRippleCompat) {
            return zOnStateChange;
        }
        bVar.b = zShouldDrawRippleCompat;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.a.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        this.a.a.setColorFilter(colorFilter);
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        this.a.a.setShapeAppearanceModel(mpeVar);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTint(@m92 int i) {
        this.a.a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintList(@l1b ColorStateList colorStateList) {
        this.a.a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintMode(@l1b PorterDuff.Mode mode) {
        this.a.a.setTintMode(mode);
    }

    public yrd(mpe mpeVar) {
        this(new b(new rp9(mpeVar)));
    }

    @Override // android.graphics.drawable.Drawable
    @kya
    public yrd mutate() {
        this.a = new b(this.a);
        return this;
    }

    private yrd(b bVar) {
        this.a = bVar;
    }
}
