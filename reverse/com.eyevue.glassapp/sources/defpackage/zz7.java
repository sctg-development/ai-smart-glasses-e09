package defpackage;

import android.util.Log;
import com.eyevue.common.bean.adconfig.AdConfigInfoBean;

/* JADX INFO: loaded from: classes4.dex */
public class zz7 implements a08.a {
    public static final String d = "InterstitialInfoPresenter";
    public final a08.b a;
    public int c = -1;
    public final yz7 b = new yz7();

    public class a implements xf3<AdConfigInfoBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (zz7.this.a != null) {
                zz7.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i(zz7.d, "code =" + code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<AdConfigInfoBean> t, boolean isCache) {
            if (t != null) {
                if (t.getData() == null) {
                    zz7.this.a.onGetDataFail();
                } else if (zz7.this.a != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("t.getData()  =");
                    sb.append(t.getData().getImageUrl());
                    zz7.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
                }
            }
        }
    }

    public zz7(a08.b mInterstitialView) {
        this.a = mInterstitialView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getAdInfoData(this.c, new a(isRefresh));
    }

    @Override // a08.a
    public void requestData(int id) {
        this.c = id;
        loadData(true, false);
    }
}
