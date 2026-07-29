package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface zna {
    public static final zna a = new a();

    public class a implements zna {
        @Override // defpackage.zna
        public void ensureMutable() {
            throw new UnsupportedOperationException();
        }
    }

    void ensureMutable();
}
