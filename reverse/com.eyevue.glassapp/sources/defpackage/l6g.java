package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.q;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class l6g extends q {
    public static final String L1 = "android:textscale:scale";

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ TextView a;

        public a(TextView textView) {
            this.a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.a.setScaleX(fFloatValue);
            this.a.setScaleY(fFloatValue);
        }
    }

    private void captureValues(@kya bpg bpgVar) {
        View view = bpgVar.b;
        if (view instanceof TextView) {
            bpgVar.a.put(L1, Float.valueOf(((TextView) view).getScaleX()));
        }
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
    public Animator createAnimator(@kya ViewGroup viewGroup, @l1b bpg bpgVar, @l1b bpg bpgVar2) {
        if (bpgVar == null || bpgVar2 == null || !(bpgVar.b instanceof TextView)) {
            return null;
        }
        View view = bpgVar2.b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = bpgVar.a;
        Map<String, Object> map2 = bpgVar2.a;
        float fFloatValue = map.get(L1) != null ? ((Float) map.get(L1)).floatValue() : 1.0f;
        float fFloatValue2 = map2.get(L1) != null ? ((Float) map2.get(L1)).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
