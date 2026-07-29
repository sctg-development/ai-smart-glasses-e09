package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class txc extends tm1<a4b.a, a4b, Void> {
    public static final tm1.a<a4b.a, a4b, Void> m = new a();

    public class a extends tm1.a<a4b.a, a4b, Void> {
        @Override // tm1.a
        public void onNotifyCallback(a4b.a aVar, a4b a4bVar, int i, Void r4) {
            aVar.onPropertyChanged(a4bVar, i);
        }
    }

    public txc() {
        super(m);
    }

    public void notifyChange(@kya a4b a4bVar, int i) {
        notifyCallbacks(a4bVar, i, null);
    }
}
