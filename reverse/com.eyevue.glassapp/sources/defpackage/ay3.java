package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class ay3 {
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

    public ay3() {
        gqd.clearCache();
        this.a = (lsh) gqd.getService(lsh.class, iv6.r ? f00.e0 : f00.d0);
    }

    public void deleteFile(String fileName, esh listener) {
        lsh lshVar = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append(iv6.r ? e10.B : e10.A);
        sb.append(fileName);
        lshVar.deleteFile(sb.toString()).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a(listener));
    }
}
