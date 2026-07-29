package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.arthenica.ffmpegkit.StreamInformation;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fq0 implements b {
    public final Context a;

    @kya
    public final ExtendedFloatingActionButton b;
    public final ArrayList<Animator.AnimatorListener> c = new ArrayList<>();
    public final ez d;

    @l1b
    public uja e;

    @l1b
    public uja f;

    public class a extends Property<ExtendedFloatingActionButton, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(qy.lerp(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.G1.getColorForState(extendedFloatingActionButton.getDrawableState(), fq0.this.b.G1.getDefaultColor()))));
        }

        @Override // android.util.Property
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.G1.getColorForState(extendedFloatingActionButton.getDrawableState(), fq0.this.b.G1.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (qy.lerp(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.n(extendedFloatingActionButton.G1);
            } else {
                extendedFloatingActionButton.n(colorStateListValueOf);
            }
        }
    }

    public fq0(@kya ExtendedFloatingActionButton extendedFloatingActionButton, ez ezVar) {
        this.b = extendedFloatingActionButton;
        this.a = extendedFloatingActionButton.getContext();
        this.d = ezVar;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public final void addAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.c.add(animatorListener);
    }

    @kya
    public AnimatorSet b(@kya uja ujaVar) {
        ArrayList arrayList = new ArrayList();
        if (ujaVar.hasPropertyValues("opacity")) {
            arrayList.add(ujaVar.getAnimator("opacity", this.b, View.ALPHA));
        }
        if (ujaVar.hasPropertyValues("scale")) {
            arrayList.add(ujaVar.getAnimator("scale", this.b, View.SCALE_Y));
            arrayList.add(ujaVar.getAnimator("scale", this.b, View.SCALE_X));
        }
        if (ujaVar.hasPropertyValues(StreamInformation.KEY_WIDTH)) {
            arrayList.add(ujaVar.getAnimator(StreamInformation.KEY_WIDTH, this.b, ExtendedFloatingActionButton.V1));
        }
        if (ujaVar.hasPropertyValues(StreamInformation.KEY_HEIGHT)) {
            arrayList.add(ujaVar.getAnimator(StreamInformation.KEY_HEIGHT, this.b, ExtendedFloatingActionButton.W1));
        }
        if (ujaVar.hasPropertyValues("paddingStart")) {
            arrayList.add(ujaVar.getAnimator("paddingStart", this.b, ExtendedFloatingActionButton.X1));
        }
        if (ujaVar.hasPropertyValues("paddingEnd")) {
            arrayList.add(ujaVar.getAnimator("paddingEnd", this.b, ExtendedFloatingActionButton.Y1));
        }
        if (ujaVar.hasPropertyValues("labelOpacity")) {
            arrayList.add(ujaVar.getAnimator("labelOpacity", this.b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        dz.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public AnimatorSet createAnimator() {
        return b(getCurrentMotionSpec());
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public final uja getCurrentMotionSpec() {
        uja ujaVar = this.f;
        if (ujaVar != null) {
            return ujaVar;
        }
        if (this.e == null) {
            this.e = uja.createFromResource(this.a, getDefaultMotionSpecResource());
        }
        return (uja) fqc.checkNotNull(this.e);
    }

    @Override // com.google.android.material.floatingactionbutton.b
    @kya
    public final List<Animator.AnimatorListener> getListeners() {
        return this.c;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    @l1b
    public uja getMotionSpec() {
        return this.f;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    @em1
    public void onAnimationCancel() {
        this.d.clear();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    @em1
    public void onAnimationEnd() {
        this.d.clear();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    @em1
    public void onAnimationStart(Animator animator) {
        this.d.onNextAnimationStart(animator);
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public final void removeAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.c.remove(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public final void setMotionSpec(@l1b uja ujaVar) {
        this.f = ujaVar;
    }
}
