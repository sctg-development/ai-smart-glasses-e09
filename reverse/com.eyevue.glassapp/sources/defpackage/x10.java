package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class x10 {

    @kya
    public final CheckedTextView a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public x10(@kya CheckedTextView checkedTextView) {
        this.a = checkedTextView;
    }

    public void a() {
        Drawable checkMarkDrawable = fw1.getCheckMarkDrawable(this.a);
        if (checkMarkDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = mi4.wrap(checkMarkDrawable).mutate();
                if (this.d) {
                    mi4.setTintList(drawableMutate, this.b);
                }
                if (this.e) {
                    mi4.setTintMode(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.b;
    }

    public PorterDuff.Mode c() {
        return this.c;
    }

    public void d(@l1b AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(this.a.getContext(), attributeSet, R.styleable.CheckedTextView, i, 0);
        CheckedTextView checkedTextView = this.a;
        vfh.saveAttributeDataForStyleable(checkedTextView, checkedTextView.getContext(), R.styleable.CheckedTextView, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        try {
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CheckedTextView_checkMarkCompat) && (resourceId2 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.a;
                    checkedTextView2.setCheckMarkDrawable(r20.getDrawable(checkedTextView2.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CheckedTextView_android_checkMark)) {
                        CheckedTextView checkedTextView3 = this.a;
                        checkedTextView3.setCheckMarkDrawable(r20.getDrawable(checkedTextView3.getContext(), resourceId));
                    }
                }
            } else if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CheckedTextView_android_checkMark) && (resourceId = fdgVarObtainStyledAttributes.getResourceId(R.styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.a;
                checkedTextView4.setCheckMarkDrawable(r20.getDrawable(checkedTextView4.getContext(), resourceId));
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CheckedTextView_checkMarkTint)) {
                fw1.setCheckMarkTintList(this.a, fdgVarObtainStyledAttributes.getColorStateList(R.styleable.CheckedTextView_checkMarkTint));
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CheckedTextView_checkMarkTintMode)) {
                fw1.setCheckMarkTintMode(this.a, ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
        } finally {
            fdgVarObtainStyledAttributes.recycle();
        }
    }

    public void e() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void g(@l1b PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        a();
    }
}
