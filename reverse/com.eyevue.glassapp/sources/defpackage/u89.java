package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface u89 extends bff<Long> {

    public static final class a {
        @ok0(preferredPropertyName = "longValue")
        @dza
        @Deprecated
        public static Long getValue(@dza u89 u89Var) {
            return Long.valueOf(u89.access$getValue$jd(u89Var));
        }
    }

    static /* synthetic */ long access$getValue$jd(u89 u89Var) {
        return super.getValue().longValue();
    }

    long getLongValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.bff
    @ok0(preferredPropertyName = "longValue")
    @dza
    default Long getValue() {
        return Long.valueOf(getLongValue());
    }
}
