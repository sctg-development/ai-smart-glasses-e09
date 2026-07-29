package defpackage;

import android.util.Log;
import com.blankj.utilcode.util.b;
import com.eyevue.common.bean.login.UserBean;
import com.eyevue.common.bean.login.UserTokenBean;

/* JADX INFO: loaded from: classes4.dex */
public class xed {
    public final h10 a = (h10) gqd.getService(h10.class, f00.I);

    public class a extends wq0<UserTokenBean> {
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
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.n + " reqProtol = https  resCode=" + e.getCode() + " resMsg=" + e.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append("getCode =");
            sb.append(e.getCode());
            Log.i("aaaaaaaa", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getMessage =");
            sb2.append(e.getMessage());
            Log.i("aaaaaaaa", sb2.toString());
            this.f.onLoadError(e.getCode(), e.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<UserTokenBean> result, boolean isDataFromCache) {
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.n + " reqProtol = https  resCode=" + result.getCode() + " resMsg=" + result.getMsg());
            StringBuilder sb = new StringBuilder();
            sb.append("onSuccess-------------------------- =");
            sb.append(result);
            if (result.isSuccess()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("result =");
                sb2.append(result);
                this.f.onLoadSuccess(result, isDataFromCache);
                return;
            }
            if (result.getCode() == 400) {
                this.f.onLoadSuccess(result, isDataFromCache);
            } else {
                this.f.onLoadError(1002, result.getMsg());
            }
        }
    }

    public void postRegisterUserData(UserBean userBean, xf3<UserTokenBean> listener) {
        this.a.postRegisterUser(userBean).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false, listener));
    }
}
