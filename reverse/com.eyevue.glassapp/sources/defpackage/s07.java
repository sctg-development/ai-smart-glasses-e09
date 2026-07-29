package defpackage;

import com.blankj.utilcode.util.b;
import com.eyevue.common.bean.GuideVideoBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class s07 {
    public final h10 a = (h10) gqd.getService(h10.class, f00.I);

    public class a extends wq0<List<GuideVideoBean>> {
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
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.H + " reqProtol = https  resCode=" + e.getCode() + " resMsg=" + e.getMessage());
            this.f.onLoadError(e.getCode(), e.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<List<GuideVideoBean>> result, boolean isDataFromCache) {
            super.onSuccess(result, isDataFromCache);
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.H + " reqProtol = https  resCode=" + result.getCode() + " resMsg=" + result.getMsg());
            if (result.isSuccess()) {
                this.f.onLoadSuccess(result, isDataFromCache);
            } else {
                this.f.onLoadError(1002, result.getMsg());
            }
        }
    }

    public void getGuideVideoList(String videoCode, xf3<List<GuideVideoBean>> listener) {
        this.a.getGuideVideoList(videoCode).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false, listener));
    }
}
