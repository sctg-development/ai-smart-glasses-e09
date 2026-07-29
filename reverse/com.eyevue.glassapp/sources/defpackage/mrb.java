package defpackage;

import com.eyevue.common.bean.ota.OtaBean;

/* JADX INFO: loaded from: classes4.dex */
public class mrb implements frb.a {
    public final frb.b a;
    public lrb b = new lrb();

    public class a implements xf3<OtaBean> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (mrb.this.a != null) {
                mrb.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<OtaBean> t, boolean isCache) {
            if (mrb.this.a != null) {
                if (t.getData() != null) {
                    mrb.this.a.onGetDataSuccess(t.getData(), false, false);
                } else {
                    q59.e("OtaVersionPresenter", "onLoadSuccess: t.getData() is null");
                }
            }
        }
    }

    public mrb(frb.b mView) {
        this.a = mView;
    }

    @Override // frb.a
    public void requestData(String version, String customer) {
        this.b.checkOtaVersion(version, customer, false, false, new a());
    }
}
