package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface sc8<D, E, V> extends pc8<V>, wm6<D, E, V> {

    public static final class a {
        public static /* synthetic */ void getGetter$annotations() {
        }
    }

    public interface b<D, E, V> extends pc8.c<V>, wm6<D, E, V> {
    }

    V get(D d, E e);

    @nxe(version = "1.1")
    @k1b
    Object getDelegate(D d, E e);

    @Override // defpackage.pc8
    @dza
    b<D, E, V> getGetter();
}
