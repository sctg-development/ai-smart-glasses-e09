package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class uq0 extends tq0 {

    public class a extends a4b.a {
        public a() {
        }

        @Override // a4b.a
        public void onPropertyChanged(a4b a4bVar, int i) {
            uq0.this.notifyChange();
        }
    }

    public uq0() {
    }

    public uq0(a4b... a4bVarArr) {
        if (a4bVarArr == null || a4bVarArr.length == 0) {
            return;
        }
        a aVar = new a();
        for (a4b a4bVar : a4bVarArr) {
            a4bVar.addOnPropertyChangedCallback(aVar);
        }
    }
}
