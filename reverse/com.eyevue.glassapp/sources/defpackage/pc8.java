package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface pc8<V> extends vb8<V> {

    public interface a<V> {
        @dza
        pc8<V> getProperty();
    }

    public static final class b {
        @nxe(version = "1.1")
        public static /* synthetic */ void isConst$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isLateinit$annotations() {
        }
    }

    public interface c<V> extends a<V>, bc8<V> {
    }

    @dza
    c<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
