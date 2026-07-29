package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class tag {
    public final lsh a = (lsh) gqd.getService(lsh.class, f00.d0);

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

    public static String getCurrentTime() {
        return new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
    }

    public void setTime(esh listener) {
        this.a.setTime(e10.E + getCurrentTime()).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a(listener));
    }
}
