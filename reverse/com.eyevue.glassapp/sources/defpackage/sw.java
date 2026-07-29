package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public interface sw extends Animatable {

    public static abstract class a {
        public Animatable2.AnimationCallback a;

        /* JADX INFO: renamed from: sw$a$a, reason: collision with other inner class name */
        public class C0655a extends Animatable2.AnimationCallback {
            public C0655a() {
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                a.this.onAnimationEnd(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationStart(Drawable drawable) {
                a.this.onAnimationStart(drawable);
            }
        }

        @smd(23)
        public Animatable2.AnimationCallback a() {
            if (this.a == null) {
                this.a = new C0655a();
            }
            return this.a;
        }

        public void onAnimationEnd(Drawable drawable) {
        }

        public void onAnimationStart(Drawable drawable) {
        }
    }

    void clearAnimationCallbacks();

    void registerAnimationCallback(@kya a aVar);

    boolean unregisterAnimationCallback(@kya a aVar);
}
