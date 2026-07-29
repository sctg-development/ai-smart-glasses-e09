package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface pd4 extends bff<Double> {

    public static final class a {
        @ok0(preferredPropertyName = "doubleValue")
        @dza
        @Deprecated
        public static Double getValue(@dza pd4 pd4Var) {
            return Double.valueOf(pd4.access$getValue$jd(pd4Var));
        }
    }

    static /* synthetic */ double access$getValue$jd(pd4 pd4Var) {
        return super.getValue().doubleValue();
    }

    double getDoubleValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.bff
    @ok0(preferredPropertyName = "doubleValue")
    @dza
    default Double getValue() {
        return Double.valueOf(getDoubleValue());
    }
}
