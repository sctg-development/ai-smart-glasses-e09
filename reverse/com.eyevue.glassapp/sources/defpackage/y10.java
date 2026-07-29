package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class y10 {

    @kya
    public final CompoundButton a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public y10(@kya CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public void a() {
        Drawable buttonDrawable = io2.getButtonDrawable(this.a);
        if (buttonDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = mi4.wrap(buttonDrawable).mutate();
                if (this.d) {
                    mi4.setTintList(drawableMutate, this.b);
                }
                if (this.e) {
                    mi4.setTintMode(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public int b(int i) {
        return i;
    }

    public ColorStateList c() {
        return this.b;
    }

    public PorterDuff.Mode d() {
        return this.c;
    }

    public void e(@l1b AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(this.a.getContext(), attributeSet, R.styleable.CompoundButton, i, 0);
        CompoundButton compoundButton = this.a;
        vfh.saveAttributeDataForStyleable(compoundButton, compoundButton.getContext(), R.styleable.CompoundButton, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        try {
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CompoundButton_buttonCompat) && (resourceId2 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.a;
                    compoundButton2.setButtonDrawable(r20.getDrawable(compoundButton2.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CompoundButton_android_button)) {
                        CompoundButton compoundButton3 = this.a;
                        compoundButton3.setButtonDrawable(r20.getDrawable(compoundButton3.getContext(), resourceId));
                    }
                }
            } else if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CompoundButton_android_button) && (resourceId = fdgVarObtainStyledAttributes.getResourceId(R.styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton4 = this.a;
                compoundButton4.setButtonDrawable(r20.getDrawable(compoundButton4.getContext(), resourceId));
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CompoundButton_buttonTint)) {
                io2.setButtonTintList(this.a, fdgVarObtainStyledAttributes.getColorStateList(R.styleable.CompoundButton_buttonTint));
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.CompoundButton_buttonTintMode)) {
                io2.setButtonTintMode(this.a, ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            fdgVarObtainStyledAttributes.recycle();
        }
    }

    public void f() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void g(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void h(@l1b PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        a();
    }
}
