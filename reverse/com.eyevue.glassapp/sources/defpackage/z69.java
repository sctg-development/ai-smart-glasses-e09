package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class z69 implements u69.g {
    public static final String c = "LogoutPresenter";
    public final u69.h a;
    public final y69 b = new y69();

    public class a implements xf3<String> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (z69.this.a != null) {
                z69.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code + "--------msg =" + msg);
            z69.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t != null) {
                z69.this.a.onGetDataSuccess(t.getCode());
            }
        }
    }

    public z69(u69.h mLogoutView) {
        this.a = mLogoutView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.logoutData(new a());
    }

    @Override // u69.g
    public void requestData() {
        loadData(true, false);
    }
}
