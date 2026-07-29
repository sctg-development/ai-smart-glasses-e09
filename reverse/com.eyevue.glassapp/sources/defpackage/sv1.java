package defpackage;

import android.util.Log;
import com.eyevue.common.bean.authcode.AuthCode;
import com.eyevue.common.bean.authcode.CheckDeviceNameBean;

/* JADX INFO: loaded from: classes4.dex */
public class sv1 implements c2d.a {
    public static final String d = "CheckDeviceNamePresenter";
    public final c2d.b a;
    public final rv1 b = new rv1();
    public String c;

    public class a implements xf3<CheckDeviceNameBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (sv1.this.a != null) {
                sv1.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            sv1.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<CheckDeviceNameBean> t, boolean isCache) {
            if (t == null || sv1.this.a == null) {
                return;
            }
            sv1.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
        }
    }

    public sv1(c2d.b mQrCheckDeviceNameView) {
        this.a = mQrCheckDeviceNameView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        AuthCode authCode = new AuthCode();
        authCode.setAuthCode(this.c);
        this.b.checkDeviceNameData(authCode, new a(isRefresh));
    }

    @Override // c2d.a
    public void requestData(String qrCode) {
        this.c = qrCode;
        loadData(true, false);
    }
}
