package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public class bb9 extends eb9<Float> {
    public bb9(Float f, Float f2) {
        super(f, f2);
    }

    @Override // defpackage.eb9
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(Float f, Float f2, float f3) {
        return Float.valueOf(pfa.lerp(f.floatValue(), f2.floatValue(), f3));
    }

    @Override // defpackage.eb9, defpackage.sb9
    public /* bridge */ /* synthetic */ Object getValue(za9 za9Var) {
        return super.getValue(za9Var);
    }

    public bb9(Float f, Float f2, Interpolator interpolator) {
        super(f, f2, interpolator);
    }
}
