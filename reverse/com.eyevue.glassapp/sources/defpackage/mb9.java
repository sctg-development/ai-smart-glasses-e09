package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class mb9 extends sb9<Integer> {
    /* JADX WARN: Multi-variable type inference failed */
    public Integer getOffset(za9<Integer> za9Var) {
        T t = this.c;
        if (t != 0) {
            return (Integer) t;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.sb9
    public Integer getValue(za9<Integer> za9Var) {
        return Integer.valueOf(pfa.lerp(za9Var.getStartValue().intValue(), za9Var.getEndValue().intValue(), za9Var.getInterpolatedKeyframeProgress()) + getOffset(za9Var).intValue());
    }
}
