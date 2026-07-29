package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class af9 extends tm1<mab.a, mab, Object> {
    public static tm1.a<mab.a, mab, Object> m = new a();

    public class a extends tm1.a<mab.a, mab, Object> {
        @Override // tm1.a
        public void onNotifyCallback(mab.a aVar, mab mabVar, int i, Object obj) {
            aVar.onMapChanged(mabVar, obj);
        }
    }

    public af9() {
        super(m);
    }

    public void notifyChange(@kya mab mabVar, @l1b Object obj) {
        notifyCallbacks(mabVar, 0, obj);
    }
}
