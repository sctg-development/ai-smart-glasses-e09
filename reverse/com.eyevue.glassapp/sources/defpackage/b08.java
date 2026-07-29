package defpackage;

import android.util.Log;
import com.eyevue.common.bean.adconfig.AdConfigDataBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b08 implements a08.c {
    public static final String c = "InterstitialPresenter";
    public final a08.d a;
    public final xz7 b = new xz7();

    public class a implements xf3<List<AdConfigDataBean>> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (b08.this.a != null) {
                b08.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<List<AdConfigDataBean>> t, boolean isCache) {
            if (t != null) {
                if (t.getData() == null) {
                    b08.this.a.onGetDataFail();
                } else if (b08.this.a != null) {
                    b08.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
                }
            }
        }
    }

    public b08(a08.d mInterstitialView) {
        this.a = mInterstitialView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getAdConfigData(new a(isRefresh));
    }

    @Override // a08.c
    public void requestData() {
        loadData(true, false);
    }
}
