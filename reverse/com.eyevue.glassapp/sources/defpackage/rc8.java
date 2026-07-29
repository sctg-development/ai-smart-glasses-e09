package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface rc8<T, V> extends pc8<V>, gm6<T, V> {

    public static final class a {
        public static /* synthetic */ void getGetter$annotations() {
        }
    }

    public interface b<T, V> extends pc8.c<V>, gm6<T, V> {
    }

    V get(T t);

    @nxe(version = "1.1")
    @k1b
    Object getDelegate(T t);

    @Override // defpackage.pc8
    @dza
    b<T, V> getGetter();
}
