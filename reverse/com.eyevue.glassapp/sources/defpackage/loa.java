package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface loa extends pt5, jqa<Float> {

    public static final class a {
        @ok0(preferredPropertyName = "floatValue")
        @dza
        @Deprecated
        public static Float getValue(@dza loa loaVar) {
            return Float.valueOf(loa.access$getValue$jd(loaVar));
        }

        @ok0(preferredPropertyName = "floatValue")
        @Deprecated
        public static void setValue(@dza loa loaVar, float f) {
            loa.super.setValue(f);
        }
    }

    static /* synthetic */ float access$getValue$jd(loa loaVar) {
        return super.getValue().floatValue();
    }

    @Override // defpackage.pt5
    float getFloatValue();

    void setFloatValue(float f);

    @Override // defpackage.jqa
    /* bridge */ /* synthetic */ default void setValue(Float f) {
        setValue(f.floatValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pt5, defpackage.bff
    @ok0(preferredPropertyName = "floatValue")
    @dza
    default Float getValue() {
        return Float.valueOf(getFloatValue());
    }

    @ok0(preferredPropertyName = "floatValue")
    default void setValue(float f) {
        setFloatValue(f);
    }
}
