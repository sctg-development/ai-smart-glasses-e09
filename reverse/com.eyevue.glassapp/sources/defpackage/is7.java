package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface is7 {

    public static final class a {
        @dza
        @Deprecated
        public static yfe<iah> getInspectableElements(@dza is7 is7Var) {
            return is7.super.getInspectableElements();
        }

        @Deprecated
        @k1b
        public static String getNameFallback(@dza is7 is7Var) {
            return is7.super.getNameFallback();
        }

        @Deprecated
        @k1b
        public static Object getValueOverride(@dza is7 is7Var) {
            return is7.super.getValueOverride();
        }
    }

    @dza
    default yfe<iah> getInspectableElements() {
        return kge.emptySequence();
    }

    @k1b
    default String getNameFallback() {
        return null;
    }

    @k1b
    default Object getValueOverride() {
        return null;
    }
}
