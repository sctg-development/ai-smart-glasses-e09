package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class e24 {
    public final lsh a;

    public class a implements vgb<String> {
        public final /* synthetic */ esh a;

        public a(final esh val$listener) {
            this.a = val$listener;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable e) {
            esh eshVar = this.a;
            if (eshVar != null) {
                eshVar.onLoadError(e.getMessage());
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 d) {
            esh eshVar = this.a;
            if (eshVar != null) {
                eshVar.addNetDisposable(d);
            }
        }

        @Override // defpackage.vgb
        public void onNext(String o) {
            esh eshVar = this.a;
            if (eshVar != null) {
                eshVar.onLoadSuccess(o);
            }
        }
    }

    public e24() {
        gqd.clearCache();
        this.a = (lsh) gqd.getService(lsh.class, iv6.r ? f00.e0 : f00.d0);
    }

    public void getDevicePhotoList(esh listener) {
        a aVar = new a(listener);
        if (iv6.r) {
            this.a.getDevicePhotoList_Ap().subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(aVar);
        } else {
            this.a.getDevicePhotoList().subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(aVar);
        }
    }
}
