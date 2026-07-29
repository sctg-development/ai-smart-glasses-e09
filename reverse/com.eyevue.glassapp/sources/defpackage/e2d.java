package defpackage;

import android.util.Log;
import com.eyevue.common.bean.authcode.AuthCode;

/* JADX INFO: loaded from: classes4.dex */
public class e2d implements c2d.c {
    public static final String d = "QrCodeSubmitPresenter";
    public final c2d.d a;
    public final d2d b = new d2d();
    public String c;

    public class a implements xf3<String> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (e2d.this.a != null) {
                e2d.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            e2d.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t == null || e2d.this.a == null) {
                return;
            }
            e2d.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
        }
    }

    public e2d(c2d.d mQrCodeSubmitView) {
        this.a = mQrCodeSubmitView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        AuthCode authCode = new AuthCode();
        authCode.setAuthCode(this.c);
        this.b.submitQrCode(authCode, new a(isRefresh));
    }

    @Override // c2d.c
    public void requestData(String qrCode) {
        this.c = qrCode;
        loadData(true, false);
    }
}
