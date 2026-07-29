package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface cv7 extends bff<Integer> {

    public static final class a {
        @ok0(preferredPropertyName = "intValue")
        @dza
        @Deprecated
        public static Integer getValue(@dza cv7 cv7Var) {
            return Integer.valueOf(cv7.access$getValue$jd(cv7Var));
        }
    }

    static /* synthetic */ int access$getValue$jd(cv7 cv7Var) {
        return super.getValue().intValue();
    }

    int getIntValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.bff
    @ok0(preferredPropertyName = "intValue")
    @dza
    default Integer getValue() {
        return Integer.valueOf(getIntValue());
    }
}
