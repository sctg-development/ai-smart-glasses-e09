package defpackage;

import com.blankj.utilcode.util.b;
import com.eyevue.common.bean.ProjectInfoBean;

/* JADX INFO: loaded from: classes4.dex */
public class jxc {
    public final String a = "ProjectInfoModel";
    public final h10 b = (h10) gqd.getService(h10.class, f00.I);

    public class a extends wq0<ProjectInfoBean> {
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
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.b + " reqProtol = https  resCode=" + e.getCode() + " resMsg=" + e.getMessage());
            this.f.onLoadError(e.getCode(), e.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append("鉴权接口请求失败！:::");
            sb.append(e.getCode());
            r59.e("ProjectInfoModel", sb.toString());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<ProjectInfoBean> result, boolean isDataFromCache) {
            r59.dOnlyEvent("appName = " + b.getAppName() + " reqHost=" + f00.I + " reqUrl =" + e10.b + " reqProtol = https  resCode=" + result.getCode() + " resMsg=" + result.getMsg());
            if (result.isSuccess()) {
                this.f.onLoadSuccess(result, isDataFromCache);
                r59.e("ProjectInfoModel", "鉴权接口请求成功");
                return;
            }
            this.f.onLoadError(1002, result.getMsg());
            r59.e("ProjectInfoModel", "鉴权接口请求失败：" + result.getMsg());
        }
    }

    public void getProjectData(String equipmentCode, xf3<ProjectInfoBean> listener) {
        this.b.getProjectData(equipmentCode).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false, listener));
    }
}
