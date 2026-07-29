package defpackage;

import com.blankj.utilcode.util.b;
import com.eyevue.common.bean.ota.OtaBean;

/* JADX INFO: loaded from: classes4.dex */
public class lrb {
    public final hrb a = i10.getOtaApiService();

    public class a extends wq0<OtaBean> {
        public final /* synthetic */ xf3 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String cacheKey, boolean isNeedCache, boolean isSaveResultData, final xf3 val$listener) {
            super(cacheKey, isNeedCache, isSaveResultData);
            this.f = val$listener;
        }

        @Override // defpackage.wq0
        public void onCompleted() {
        }

        @Override // defpackage.wq0
        public void onDisposable(p84 d) {
            this.f.addNetDisposable(d);
        }

        @Override // defpackage.wq0
        public void onFail(yy4.a e) {
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.C + " reqProtol = https  resCode=" + e.getCode() + " resMsg=" + e.getMessage());
            this.f.onLoadError(e.getCode(), e.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<OtaBean> result, boolean isDataFromCache) {
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.C + " reqProtol = https  resCode=" + result.getCode() + " resMsg=" + result.getMsg());
            if (result.isSuccess()) {
                this.f.onLoadSuccess(result, isDataFromCache);
            } else {
                this.f.onLoadError(1002, result.getMsg());
            }
        }
    }

    public void checkOtaVersion(String version, String customer, boolean isNeedCache, boolean isSaveResultData, xf3<OtaBean> listener) {
        this.a.checkoutOtaVersion(version, customer).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", isNeedCache, isSaveResultData, listener));
    }
}
