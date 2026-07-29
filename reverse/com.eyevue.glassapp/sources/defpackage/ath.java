package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ath {
    public static final boolean b = false;
    public static final String c = "WindowInsetsAnimCompat";
    public e a;

    public static abstract class b {
        public static final int c = 0;
        public static final int d = 1;
        public WindowInsets a;
        public final int b;

        @fpd({fpd.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(int i) {
            this.b = i;
        }

        public final int getDispatchMode() {
            return this.b;
        }

        public void onEnd(@kya ath athVar) {
        }

        public void onPrepare(@kya ath athVar) {
        }

        @kya
        public abstract vth onProgress(@kya vth vthVar, @kya List<ath> list);

        @kya
        public a onStart(@kya ath athVar, @kya a aVar) {
            return aVar;
        }
    }

    @smd(21)
    public static class c extends e {
        public static final Interpolator f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        public static final Interpolator g = new oe5();
        public static final Interpolator h = new DecelerateInterpolator();

        @smd(21)
        public static class a implements View.OnApplyWindowInsetsListener {
            public static final int c = 160;
            public final b a;
            public vth b;

            /* JADX INFO: renamed from: ath$c$a$a, reason: collision with other inner class name */
            public class C0191a implements ValueAnimator.AnimatorUpdateListener {
                public final /* synthetic */ ath a;
                public final /* synthetic */ vth b;
                public final /* synthetic */ vth c;
                public final /* synthetic */ int d;
                public final /* synthetic */ View e;

                public C0191a(ath athVar, vth vthVar, vth vthVar2, int i, View view) {
                    this.a = athVar;
                    this.b = vthVar;
                    this.c = vthVar2;
                    this.d = i;
                    this.e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.setFraction(valueAnimator.getAnimatedFraction());
                    c.f(this.e, c.j(this.b, this.c, this.a.getInterpolatedFraction(), this.d), Collections.singletonList(this.a));
                }
            }

            public class b extends AnimatorListenerAdapter {
                public final /* synthetic */ ath a;
                public final /* synthetic */ View b;

                public b(ath athVar, View view) {
                    this.a = athVar;
                    this.b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.a.setFraction(1.0f);
                    c.d(this.b, this.a);
                }
            }

            /* JADX INFO: renamed from: ath$c$a$c, reason: collision with other inner class name */
            public class RunnableC0192c implements Runnable {
                public final /* synthetic */ View a;
                public final /* synthetic */ ath b;
                public final /* synthetic */ a c;
                public final /* synthetic */ ValueAnimator d;

                public RunnableC0192c(View view, ath athVar, a aVar, ValueAnimator valueAnimator) {
                    this.a = view;
                    this.b = athVar;
                    this.c = aVar;
                    this.d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.g(this.a, this.b, this.c);
                    this.d.start();
                }
            }

            public a(@kya View view, @kya b bVar) {
                this.a = bVar;
                vth rootWindowInsets = vfh.getRootWindowInsets(view);
                this.b = rootWindowInsets != null ? new vth.b(rootWindowInsets).build() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                int iA;
                if (!view.isLaidOut()) {
                    this.b = vth.toWindowInsetsCompat(windowInsets, view);
                    return c.h(view, windowInsets);
                }
                vth windowInsetsCompat = vth.toWindowInsetsCompat(windowInsets, view);
                if (this.b == null) {
                    this.b = vfh.getRootWindowInsets(view);
                }
                if (this.b == null) {
                    this.b = windowInsetsCompat;
                    return c.h(view, windowInsets);
                }
                b bVarI = c.i(view);
                if ((bVarI == null || !Objects.equals(bVarI.a, windowInsets)) && (iA = c.a(windowInsetsCompat, this.b)) != 0) {
                    vth vthVar = this.b;
                    ath athVar = new ath(iA, c.c(iA, windowInsetsCompat, vthVar), 160L);
                    athVar.setFraction(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(athVar.getDurationMillis());
                    a aVarB = c.b(windowInsetsCompat, vthVar, iA);
                    c.e(view, athVar, windowInsets, false);
                    duration.addUpdateListener(new C0191a(athVar, windowInsetsCompat, vthVar, iA, view));
                    duration.addListener(new b(athVar, view));
                    fob.add(view, new RunnableC0192c(view, athVar, aVarB, duration));
                    this.b = windowInsetsCompat;
                    return c.h(view, windowInsets);
                }
                return c.h(view, windowInsets);
            }
        }

        public c(int i, @l1b Interpolator interpolator, long j) {
            super(i, interpolator, j);
        }

        @nrf({"WrongConstant"})
        public static int a(@kya vth vthVar, @kya vth vthVar2) {
            int i = 0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if (!vthVar.getInsets(i2).equals(vthVar2.getInsets(i2))) {
                    i |= i2;
                }
            }
            return i;
        }

        @kya
        public static a b(@kya vth vthVar, @kya vth vthVar2, int i) {
            yr7 insets = vthVar.getInsets(i);
            yr7 insets2 = vthVar2.getInsets(i);
            return new a(yr7.of(Math.min(insets.a, insets2.a), Math.min(insets.b, insets2.b), Math.min(insets.c, insets2.c), Math.min(insets.d, insets2.d)), yr7.of(Math.max(insets.a, insets2.a), Math.max(insets.b, insets2.b), Math.max(insets.c, insets2.c), Math.max(insets.d, insets2.d)));
        }

        public static Interpolator c(int i, vth vthVar, vth vthVar2) {
            if ((i & 8) != 0) {
                return vthVar.getInsets(vth.m.ime()).d > vthVar2.getInsets(vth.m.ime()).d ? f : g;
            }
            return h;
        }

        @kya
        private static View.OnApplyWindowInsetsListener createProxyListener(@kya View view, @kya b bVar) {
            return new a(view, bVar);
        }

        public static void d(@kya View view, @kya ath athVar) {
            b bVarI = i(view);
            if (bVarI != null) {
                bVarI.onEnd(athVar);
                if (bVarI.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    d(viewGroup.getChildAt(i), athVar);
                }
            }
        }

        public static void e(View view, ath athVar, WindowInsets windowInsets, boolean z) {
            b bVarI = i(view);
            if (bVarI != null) {
                bVarI.a = windowInsets;
                if (!z) {
                    bVarI.onPrepare(athVar);
                    z = bVarI.getDispatchMode() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    e(viewGroup.getChildAt(i), athVar, windowInsets, z);
                }
            }
        }

        public static void f(@kya View view, @kya vth vthVar, @kya List<ath> list) {
            b bVarI = i(view);
            if (bVarI != null) {
                vthVar = bVarI.onProgress(vthVar, list);
                if (bVarI.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    f(viewGroup.getChildAt(i), vthVar, list);
                }
            }
        }

        public static void g(View view, ath athVar, a aVar) {
            b bVarI = i(view);
            if (bVarI != null) {
                bVarI.onStart(athVar, aVar);
                if (bVarI.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    g(viewGroup.getChildAt(i), athVar, aVar);
                }
            }
        }

        @kya
        public static WindowInsets h(@kya View view, @kya WindowInsets windowInsets) {
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        @l1b
        public static b i(View view) {
            Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).a;
            }
            return null;
        }

        @nrf({"WrongConstant"})
        public static vth j(vth vthVar, vth vthVar2, float f2, int i) {
            vth.b bVar = new vth.b(vthVar);
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) == 0) {
                    bVar.setInsets(i2, vthVar.getInsets(i2));
                } else {
                    yr7 insets = vthVar.getInsets(i2);
                    yr7 insets2 = vthVar2.getInsets(i2);
                    float f3 = 1.0f - f2;
                    bVar.setInsets(i2, vth.b(insets, (int) (((double) ((insets.a - insets2.a) * f3)) + 0.5d), (int) (((double) ((insets.b - insets2.b) * f3)) + 0.5d), (int) (((double) ((insets.c - insets2.c) * f3)) + 0.5d), (int) (((double) ((insets.d - insets2.d) * f3)) + 0.5d)));
                }
            }
            return bVar.build();
        }

        public static void setCallback(@kya View view, @l1b b bVar) {
            Object tag = view.getTag(R.id.tag_on_apply_window_listener);
            if (bVar == null) {
                view.setTag(R.id.tag_window_insets_animation_callback, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerCreateProxyListener = createProxyListener(view, bVar);
            view.setTag(R.id.tag_window_insets_animation_callback, onApplyWindowInsetsListenerCreateProxyListener);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerCreateProxyListener);
            }
        }
    }

    public static class e {
        public final int a;
        public float b;

        @l1b
        public final Interpolator c;
        public final long d;
        public float e;

        public e(int i, @l1b Interpolator interpolator, long j) {
            this.a = i;
            this.c = interpolator;
            this.d = j;
        }

        public float getAlpha() {
            return this.e;
        }

        public long getDurationMillis() {
            return this.d;
        }

        public float getFraction() {
            return this.b;
        }

        public float getInterpolatedFraction() {
            Interpolator interpolator = this.c;
            return interpolator != null ? interpolator.getInterpolation(this.b) : this.b;
        }

        @l1b
        public Interpolator getInterpolator() {
            return this.c;
        }

        public int getTypeMask() {
            return this.a;
        }

        public void setAlpha(float f) {
            this.e = f;
        }

        public void setFraction(float f) {
            this.b = f;
        }
    }

    public ath(int i, @l1b Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(i, interpolator, j);
        } else {
            this.a = new c(i, interpolator, j);
        }
    }

    public static void a(@kya View view, @l1b b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.setCallback(view, bVar);
        } else {
            c.setCallback(view, bVar);
        }
    }

    @smd(30)
    public static ath b(WindowInsetsAnimation windowInsetsAnimation) {
        return new ath(windowInsetsAnimation);
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getAlpha() {
        return this.a.getAlpha();
    }

    public long getDurationMillis() {
        return this.a.getDurationMillis();
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getFraction() {
        return this.a.getFraction();
    }

    public float getInterpolatedFraction() {
        return this.a.getInterpolatedFraction();
    }

    @l1b
    public Interpolator getInterpolator() {
        return this.a.getInterpolator();
    }

    public int getTypeMask() {
        return this.a.getTypeMask();
    }

    public void setAlpha(@it5(from = 0.0d, to = 1.0d) float f) {
        this.a.setAlpha(f);
    }

    public void setFraction(@it5(from = 0.0d, to = 1.0d) float f) {
        this.a.setFraction(f);
    }

    @smd(30)
    public static class d extends e {

        @kya
        public final WindowInsetsAnimation f;

        @smd(30)
        public static class a extends WindowInsetsAnimation$Callback {
            public final b a;
            public List<ath> b;
            public ArrayList<ath> c;
            public final HashMap<WindowInsetsAnimation, ath> d;

            public a(@kya b bVar) {
                super(bVar.getDispatchMode());
                this.d = new HashMap<>();
                this.a = bVar;
            }

            @kya
            private ath getWindowInsetsAnimationCompat(@kya WindowInsetsAnimation windowInsetsAnimation) {
                ath athVar = this.d.get(windowInsetsAnimation);
                if (athVar != null) {
                    return athVar;
                }
                ath athVarB = ath.b(windowInsetsAnimation);
                this.d.put(windowInsetsAnimation, athVarB);
                return athVarB;
            }

            public void onEnd(@kya WindowInsetsAnimation windowInsetsAnimation) {
                this.a.onEnd(getWindowInsetsAnimationCompat(windowInsetsAnimation));
                this.d.remove(windowInsetsAnimation);
            }

            public void onPrepare(@kya WindowInsetsAnimation windowInsetsAnimation) {
                this.a.onPrepare(getWindowInsetsAnimationCompat(windowInsetsAnimation));
            }

            @kya
            public WindowInsets onProgress(@kya WindowInsets windowInsets, @kya List<WindowInsetsAnimation> list) {
                ArrayList<ath> arrayList = this.c;
                if (arrayList == null) {
                    ArrayList<ath> arrayList2 = new ArrayList<>(list.size());
                    this.c = arrayList2;
                    this.b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = nth.a(list.get(size));
                    ath windowInsetsAnimationCompat = getWindowInsetsAnimationCompat(windowInsetsAnimationA);
                    windowInsetsAnimationCompat.setFraction(windowInsetsAnimationA.getFraction());
                    this.c.add(windowInsetsAnimationCompat);
                }
                return this.a.onProgress(vth.toWindowInsetsCompat(windowInsets), this.b).toWindowInsets();
            }

            @kya
            public WindowInsetsAnimation.Bounds onStart(@kya WindowInsetsAnimation windowInsetsAnimation, @kya WindowInsetsAnimation.Bounds bounds) {
                return this.a.onStart(getWindowInsetsAnimationCompat(windowInsetsAnimation), a.toBoundsCompat(bounds)).toBounds();
            }
        }

        public d(@kya WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f = windowInsetsAnimation;
        }

        @kya
        public static WindowInsetsAnimation.Bounds createPlatformBounds(@kya a aVar) {
            dth.a();
            return cth.a(aVar.getLowerBound().toPlatformInsets(), aVar.getUpperBound().toPlatformInsets());
        }

        @kya
        public static yr7 getHigherBounds(@kya WindowInsetsAnimation.Bounds bounds) {
            return yr7.toCompatInsets(bounds.getUpperBound());
        }

        @kya
        public static yr7 getLowerBounds(@kya WindowInsetsAnimation.Bounds bounds) {
            return yr7.toCompatInsets(bounds.getLowerBound());
        }

        public static void setCallback(@kya View view, @l1b b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // ath.e
        public long getDurationMillis() {
            return this.f.getDurationMillis();
        }

        @Override // ath.e
        public float getFraction() {
            return this.f.getFraction();
        }

        @Override // ath.e
        public float getInterpolatedFraction() {
            return this.f.getInterpolatedFraction();
        }

        @Override // ath.e
        @l1b
        public Interpolator getInterpolator() {
            return this.f.getInterpolator();
        }

        @Override // ath.e
        public int getTypeMask() {
            return this.f.getTypeMask();
        }

        @Override // ath.e
        public void setFraction(float f) {
            this.f.setFraction(f);
        }

        public d(int i, Interpolator interpolator, long j) {
            this(mth.a(i, interpolator, j));
        }
    }

    public static final class a {
        public final yr7 a;
        public final yr7 b;

        public a(@kya yr7 yr7Var, @kya yr7 yr7Var2) {
            this.a = yr7Var;
            this.b = yr7Var2;
        }

        @kya
        @smd(30)
        public static a toBoundsCompat(@kya WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        @kya
        public yr7 getLowerBound() {
            return this.a;
        }

        @kya
        public yr7 getUpperBound() {
            return this.b;
        }

        @kya
        public a inset(@kya yr7 yr7Var) {
            return new a(vth.b(this.a, yr7Var.a, yr7Var.b, yr7Var.c, yr7Var.d), vth.b(this.b, yr7Var.a, yr7Var.b, yr7Var.c, yr7Var.d));
        }

        @kya
        @smd(30)
        public WindowInsetsAnimation.Bounds toBounds() {
            return d.createPlatformBounds(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.a + " upper=" + this.b + qqh.e;
        }

        @smd(30)
        private a(@kya WindowInsetsAnimation.Bounds bounds) {
            this.a = d.getLowerBounds(bounds);
            this.b = d.getHigherBounds(bounds);
        }
    }

    @smd(30)
    private ath(@kya WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(windowInsetsAnimation);
        }
    }
}
