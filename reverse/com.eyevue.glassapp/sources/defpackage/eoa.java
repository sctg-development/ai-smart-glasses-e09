package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface eoa extends pd4, jqa<Double> {

    public static final class a {
        @ok0(preferredPropertyName = "doubleValue")
        @dza
        @Deprecated
        public static Double getValue(@dza eoa eoaVar) {
            return Double.valueOf(eoa.access$getValue$jd(eoaVar));
        }

        @ok0(preferredPropertyName = "doubleValue")
        @Deprecated
        public static void setValue(@dza eoa eoaVar, double d) {
            eoa.super.setValue(d);
        }
    }

    static /* synthetic */ double access$getValue$jd(eoa eoaVar) {
        return super.getValue().doubleValue();
    }

    @Override // defpackage.pd4
    double getDoubleValue();

    void setDoubleValue(double d);

    @Override // defpackage.jqa
    /* bridge */ /* synthetic */ default void setValue(Double d) {
        setValue(d.doubleValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pd4, defpackage.bff
    @ok0(preferredPropertyName = "doubleValue")
    @dza
    default Double getValue() {
        return Double.valueOf(getDoubleValue());
    }

    @ok0(preferredPropertyName = "doubleValue")
    default void setValue(double d) {
        setDoubleValue(d);
    }
}
