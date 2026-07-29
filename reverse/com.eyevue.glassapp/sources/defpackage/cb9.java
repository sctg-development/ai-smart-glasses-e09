package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public class cb9 extends eb9<Integer> {
    public cb9(Integer num, Integer num2) {
        super(num, num2);
    }

    @Override // defpackage.eb9
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(Integer num, Integer num2, float f) {
        return Integer.valueOf(pfa.lerp(num.intValue(), num2.intValue(), f));
    }

    @Override // defpackage.eb9, defpackage.sb9
    public /* bridge */ /* synthetic */ Object getValue(za9 za9Var) {
        return super.getValue(za9Var);
    }

    public cb9(Integer num, Integer num2, Interpolator interpolator) {
        super(num, num2, interpolator);
    }
}
