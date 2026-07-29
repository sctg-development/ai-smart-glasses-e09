package defpackage;

import com.blankj.utilcode.util.b;
import com.eyevue.common.bean.login.UserBean;

/* JADX INFO: loaded from: classes4.dex */
public class bs6 {
    public final h10 a = (h10) gqd.getService(h10.class, f00.I);

    public class a extends wq0<String> {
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
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.q + " reqProtol = https  resCode=" + e.getCode() + " resMsg=" + e.getMessage());
            this.f.onLoadError(e.getCode(), e.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<String> result, boolean isDataFromCache) {
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.q + " reqProtol = https  resCode=" + result.getCode() + " resMsg=" + result.getMsg());
            if (result.isSuccess()) {
                this.f.onLoadSuccess(result, isDataFromCache);
            } else {
                this.f.onLoadError(1002, result.getMsg());
            }
        }
    }

    public void getEmailCodeData(UserBean userBean, xf3<String> listener) {
        StringBuilder sb = new StringBuilder();
        sb.append("getEmailCodeData =");
        sb.append(userBean.getEmail());
        this.a.getEmailsCodeData(userBean).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false, listener));
    }
}
