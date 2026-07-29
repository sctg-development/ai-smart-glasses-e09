package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.View;
import androidx.transition.m;
import androidx.transition.q;
import androidx.transition.v;

/* JADX INFO: loaded from: classes4.dex */
public class apg {
    public static final int a = -1;

    @qb0
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 1;
    public static final RectF e = new RectF();

    public class a implements b {
        public final /* synthetic */ RectF a;
        public final /* synthetic */ RectF b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        public a(RectF rectF, RectF rectF2, float f, float f2, float f3) {
            this.a = rectF;
            this.b = rectF2;
            this.c = f;
            this.d = f2;
            this.e = f3;
        }

        @Override // apg.b
        @kya
        public r03 apply(@kya r03 r03Var, @kya r03 r03Var2) {
            return new s(apg.l(r03Var.getCornerSize(this.a), r03Var2.getCornerSize(this.b), this.c, this.d, this.e));
        }
    }

    public interface b {
        @kya
        r03 apply(@kya r03 r03Var, @kya r03 r03Var2);
    }

    private apg() {
    }

    public static float b(@kya RectF rectF) {
        return rectF.width() * rectF.height();
    }

    public static mpe c(mpe mpeVar, final RectF rectF) {
        return mpeVar.withTransformedCornerSizes(new mpe.c() { // from class: yog
            @Override // mpe.c
            public final r03 apply(r03 r03Var) {
                return sfd.createFromCornerSize(rectF, r03Var);
            }
        });
    }

    public static Shader d(@m92 int i) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, i, i, Shader.TileMode.CLAMP);
    }

    @kya
    public static <T> T e(@l1b T t, @kya T t2) {
        return t != null ? t : t2;
    }

    public static View f(View view, @me7 int i) {
        String resourceName = view.getResources().getResourceName(i);
        while (view != null) {
            if (view.getId() != i) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        throw new IllegalArgumentException(resourceName + " is not a valid ancestor");
    }

    public static View g(View view, @me7 int i) {
        View viewFindViewById = view.findViewById(i);
        return viewFindViewById != null ? viewFindViewById : f(view, i);
    }

    public static RectF h(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new RectF(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    public static RectF i(View view) {
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    private static boolean isShapeAppearanceSignificant(mpe mpeVar, RectF rectF) {
        return (mpeVar.getTopLeftCornerSize().getCornerSize(rectF) == 0.0f && mpeVar.getTopRightCornerSize().getCornerSize(rectF) == 0.0f && mpeVar.getBottomRightCornerSize().getCornerSize(rectF) == 0.0f && mpeVar.getBottomLeftCornerSize().getCornerSize(rectF) == 0.0f) ? false : true;
    }

    public static Rect j(View view) {
        return new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public static float k(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    public static float l(float f, float f2, @it5(from = 0.0d, to = 1.0d) float f3, @it5(from = 0.0d, to = 1.0d) float f4, @it5(from = 0.0d, to = 1.0d) float f5) {
        return m(f, f2, f3, f4, f5, false);
    }

    public static float m(float f, float f2, @it5(from = 0.0d, to = 1.0d) float f3, @it5(from = 0.0d, to = 1.0d) float f4, @it5(from = 0.0d) float f5, boolean z) {
        if (z && (f5 < 0.0f || f5 > 1.0f)) {
            return k(f, f2, f5);
        }
        if (f5 < f3) {
            return f;
        }
        return f5 > f4 ? f2 : k(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static int n(int i, int i2, @it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2, @it5(from = 0.0d, to = 1.0d) float f3) {
        if (f3 < f) {
            return i;
        }
        return f3 > f2 ? i2 : (int) k(i, i2, (f3 - f) / (f2 - f));
    }

    public static mpe o(mpe mpeVar, mpe mpeVar2, RectF rectF, RectF rectF2, @it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2, @it5(from = 0.0d, to = 1.0d) float f3) {
        if (f3 < f) {
            return mpeVar;
        }
        return f3 > f2 ? mpeVar2 : w(mpeVar, mpeVar2, rectF, new a(rectF, rectF2, f, f2, f3));
    }

    public static void p(v vVar, @l1b q qVar) {
        if (qVar != null) {
            vVar.addTransition(qVar);
        }
    }

    public static boolean q(q qVar, Context context, @qb0 int i) {
        int iResolveThemeDuration;
        if (i == 0 || qVar.getDuration() != -1 || (iResolveThemeDuration = wja.resolveThemeDuration(context, i, -1)) == -1) {
            return false;
        }
        qVar.setDuration(iResolveThemeDuration);
        return true;
    }

    public static boolean r(q qVar, Context context, @qb0 int i, TimeInterpolator timeInterpolator) {
        if (i == 0 || qVar.getInterpolator() != null) {
            return false;
        }
        qVar.setInterpolator(wja.resolveThemeInterpolator(context, i, timeInterpolator));
        return true;
    }

    public static boolean s(q qVar, Context context, @qb0 int i) {
        q2c q2cVarU;
        if (i == 0 || (q2cVarU = u(context, i)) == null) {
            return false;
        }
        qVar.setPathMotion(q2cVarU);
        return true;
    }

    private static int saveLayerAlphaCompat(Canvas canvas, Rect rect, int i) {
        RectF rectF = e;
        rectF.set(rect);
        return canvas.saveLayerAlpha(rectF, i);
    }

    public static void t(v vVar, @l1b q qVar) {
        if (qVar != null) {
            vVar.removeTransition(qVar);
        }
    }

    @l1b
    public static q2c u(Context context, @qb0 int i) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.type;
        if (i2 != 16) {
            if (i2 == 3) {
                return new m(w2c.createPathFromPathData(String.valueOf(typedValue.string)));
            }
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
        }
        int i3 = typedValue.data;
        if (i3 == 0) {
            return null;
        }
        if (i3 == 1) {
            return new wi9();
        }
        throw new IllegalArgumentException("Invalid motion path type: " + i3);
    }

    public static void v(Canvas canvas, Rect rect, float f, float f2, float f3, int i, dp1.a aVar) {
        if (i <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        if (i < 255) {
            saveLayerAlphaCompat(canvas, rect, i);
        }
        aVar.run(canvas);
        canvas.restoreToCount(iSave);
    }

    public static mpe w(mpe mpeVar, mpe mpeVar2, RectF rectF, b bVar) {
        return (isShapeAppearanceSignificant(mpeVar, rectF) ? mpeVar : mpeVar2).toBuilder().setTopLeftCornerSize(bVar.apply(mpeVar.getTopLeftCornerSize(), mpeVar2.getTopLeftCornerSize())).setTopRightCornerSize(bVar.apply(mpeVar.getTopRightCornerSize(), mpeVar2.getTopRightCornerSize())).setBottomLeftCornerSize(bVar.apply(mpeVar.getBottomLeftCornerSize(), mpeVar2.getBottomLeftCornerSize())).setBottomRightCornerSize(bVar.apply(mpeVar.getBottomRightCornerSize(), mpeVar2.getBottomRightCornerSize())).build();
    }
}
