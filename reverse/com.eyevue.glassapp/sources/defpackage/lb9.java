package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class lb9 extends sb9<Float> {
    public lb9() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Float getOffset(za9<Float> za9Var) {
        T t = this.c;
        if (t != 0) {
            return (Float) t;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    public lb9(@kya Float f) {
        super(f);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.sb9
    public Float getValue(za9<Float> za9Var) {
        return Float.valueOf(pfa.lerp(za9Var.getStartValue().floatValue(), za9Var.getEndValue().floatValue(), za9Var.getInterpolatedKeyframeProgress()) + getOffset(za9Var).floatValue());
    }
}
