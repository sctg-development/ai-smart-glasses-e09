package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class wed implements u69.m {
    public static final String c = "RegisterTouristPresenter";
    public final u69.n a;
    public final ved b = new ved();

    public class a implements xf3<String> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (wed.this.a != null) {
                wed.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t == null) {
                wed.this.a.onGetDataFail();
                return;
            }
            Log.i("aaaaaaaa", "t RegisterTouristPresenter=" + t);
            Log.i("aaaaaaaa", "3222t RegisterTouristPresenter =" + t);
            if (wed.this.a != null) {
                wed.this.a.onGetDataSuccess("200", isCache, this.a);
            }
        }
    }

    public wed(u69.n mRegisterTouristView) {
        this.a = mRegisterTouristView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.registerTourist(new a(isRefresh));
    }

    @Override // u69.m
    public void requestData() {
        loadData(true, false);
    }
}
