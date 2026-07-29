package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import defpackage.bpg;
import defpackage.kya;
import defpackage.rj7;
import defpackage.rq9;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class e extends q {
    public static final String L1 = "android:changeImageTransform:matrix";
    public static final String M1 = "android:changeImageTransform:bounds";
    public static final String[] N1 = {L1, M1};
    public static final TypeEvaluator<Matrix> O1 = new a();
    public static final Property<ImageView, Matrix> P1 = new b(Matrix.class, "animatedTransform");

    public static class a implements TypeEvaluator<Matrix> {
        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    public static class b extends Property<ImageView, Matrix> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Matrix get(ImageView imageView) {
            return null;
        }

        @Override // android.util.Property
        public void set(ImageView imageView, Matrix matrix) {
            rj7.a(imageView, matrix);
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public e() {
    }

    private void captureValues(bpg bpgVar) {
        View view = bpgVar.b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map<String, Object> map = bpgVar.a;
            map.put(M1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            map.put(L1, copyImageMatrix(imageView));
        }
    }

    private static Matrix centerCropMatrix(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f2 = intrinsicHeight;
        float fMax = Math.max(width / f, height / f2);
        int iRound = Math.round((width - (f * fMax)) / 2.0f);
        int iRound2 = Math.round((height - (f2 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(iRound, iRound2);
        return matrix;
    }

    @kya
    private static Matrix copyImageMatrix(@kya ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
            int i = c.a[imageView.getScaleType().ordinal()];
            if (i == 1) {
                return fitXYMatrix(imageView);
            }
            if (i == 2) {
                return centerCropMatrix(imageView);
            }
        }
        return new Matrix(imageView.getImageMatrix());
    }

    private ObjectAnimator createMatrixAnimator(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) P1, (TypeEvaluator) new w.a(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    @kya
    private ObjectAnimator createNullAnimator(@kya ImageView imageView) {
        Property<ImageView, Matrix> property = P1;
        TypeEvaluator<Matrix> typeEvaluator = O1;
        Matrix matrix = rq9.a;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix});
    }

    private static Matrix fitXYMatrix(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    @Override // androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public Animator createAnimator(@kya ViewGroup viewGroup, bpg bpgVar, bpg bpgVar2) {
        if (bpgVar == null || bpgVar2 == null) {
            return null;
        }
        Rect rect = (Rect) bpgVar.a.get(M1);
        Rect rect2 = (Rect) bpgVar2.a.get(M1);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) bpgVar.a.get(L1);
        Matrix matrix2 = (Matrix) bpgVar2.a.get(L1);
        boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z) {
            return null;
        }
        ImageView imageView = (ImageView) bpgVar2.b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return createNullAnimator(imageView);
        }
        if (matrix == null) {
            matrix = rq9.a;
        }
        if (matrix2 == null) {
            matrix2 = rq9.a;
        }
        P1.set(imageView, matrix);
        return createMatrixAnimator(imageView, matrix, matrix2);
    }

    @Override // androidx.transition.q
    public String[] getTransitionProperties() {
        return N1;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
