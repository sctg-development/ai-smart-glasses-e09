package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface pt5 extends bff<Float> {

    public static final class a {
        @ok0(preferredPropertyName = "floatValue")
        @dza
        @Deprecated
        public static Float getValue(@dza pt5 pt5Var) {
            return Float.valueOf(pt5.access$getValue$jd(pt5Var));
        }
    }

    static /* synthetic */ float access$getValue$jd(pt5 pt5Var) {
        return super.getValue().floatValue();
    }

    float getFloatValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.bff
    @ok0(preferredPropertyName = "floatValue")
    @dza
    default Float getValue() {
        return Float.valueOf(getFloatValue());
    }
}
