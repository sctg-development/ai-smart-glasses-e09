package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface mn2 extends ln2 {

    public static final class a {
        @Deprecated
        @k1b
        public static mn2 find(@dza mn2 mn2Var, @dza Object obj) {
            return mn2.super.find(obj);
        }

        @Deprecated
        public static int getGroupSize(@dza mn2 mn2Var) {
            return mn2.super.getGroupSize();
        }

        @Deprecated
        @k1b
        public static Object getIdentity(@dza mn2 mn2Var) {
            return mn2.super.getIdentity();
        }

        @Deprecated
        public static int getSlotsSize(@dza mn2 mn2Var) {
            return mn2.super.getSlotsSize();
        }
    }

    @dza
    Iterable<Object> getData();

    default int getGroupSize() {
        return 0;
    }

    @k1b
    default Object getIdentity() {
        return null;
    }

    @dza
    Object getKey();

    @k1b
    Object getNode();

    default int getSlotsSize() {
        return 0;
    }

    @k1b
    String getSourceInfo();
}
