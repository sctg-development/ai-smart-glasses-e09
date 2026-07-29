package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface uoa extends cv7, jqa<Integer> {

    public static final class a {
        @ok0(preferredPropertyName = "intValue")
        @dza
        @Deprecated
        public static Integer getValue(@dza uoa uoaVar) {
            return Integer.valueOf(uoa.access$getValue$jd(uoaVar));
        }

        @ok0(preferredPropertyName = "intValue")
        @Deprecated
        public static void setValue(@dza uoa uoaVar, int i) {
            uoa.super.setValue(i);
        }
    }

    static /* synthetic */ int access$getValue$jd(uoa uoaVar) {
        return super.getValue().intValue();
    }

    @Override // defpackage.cv7
    int getIntValue();

    void setIntValue(int i);

    @Override // defpackage.jqa
    /* bridge */ /* synthetic */ default void setValue(Integer num) {
        setValue(num.intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.cv7, defpackage.bff
    @ok0(preferredPropertyName = "intValue")
    @dza
    default Integer getValue() {
        return Integer.valueOf(getIntValue());
    }

    @ok0(preferredPropertyName = "intValue")
    default void setValue(int i) {
        setIntValue(i);
    }
}
