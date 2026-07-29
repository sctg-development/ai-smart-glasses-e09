package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class in implements io0 {
    public static final float b = 0.0f;
    public static final a c = new a(null);
    public final float a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }
    }

    @gb8
    public in() {
        this(0.0f, 1, null);
    }

    @Override // defpackage.io0
    @dza
    public Animator[] animators(@dza View view) {
        t08.checkParameterIsNotNull(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", this.a, 1.0f);
        t08.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "animator");
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return new Animator[]{objectAnimatorOfFloat};
    }

    @gb8
    public in(float f) {
        this.a = f;
    }

    public /* synthetic */ in(float f, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 0.0f : f);
    }
}
