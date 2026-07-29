package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface htc<T> {

    public static final class a {
        @Deprecated
        public static <T> int getCount(@dza htc<T> htcVar) {
            return htc.super.getCount();
        }
    }

    default int getCount() {
        return xge.count(getValues());
    }

    @dza
    yfe<T> getValues();
}
