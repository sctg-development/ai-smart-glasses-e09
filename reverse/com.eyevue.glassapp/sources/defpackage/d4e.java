package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class d4e implements io0 {
    public static final float b = 0.5f;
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
    public d4e() {
        this(0.0f, 1, null);
    }

    @Override // defpackage.io0
    @dza
    public Animator[] animators(@dza View view) {
        t08.checkParameterIsNotNull(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", this.a, 1.0f);
        t08.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "scaleX");
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", this.a, 1.0f);
        t08.checkExpressionValueIsNotNull(objectAnimatorOfFloat2, "scaleY");
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        return new Animator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2};
    }

    @gb8
    public d4e(float f) {
        this.a = f;
    }

    public /* synthetic */ d4e(float f, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 0.5f : f);
    }
}
