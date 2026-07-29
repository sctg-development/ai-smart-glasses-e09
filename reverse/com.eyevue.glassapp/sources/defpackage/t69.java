package defpackage;

import android.util.Log;
import com.eyevue.common.bean.login.UserTokenBean;

/* JADX INFO: loaded from: classes4.dex */
public class t69 implements u69.e {
    public static final String e = "LoginBySmsPresenter";
    public final u69.f a;
    public final s69 b = new s69();
    public String c;
    public String d;

    public class a implements xf3<UserTokenBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (t69.this.a != null) {
                t69.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "msg =" + msg);
            t69.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<UserTokenBean> t, boolean isCache) {
            if (t != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(" t =");
                sb.append(t);
                if (t.getData() != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(" t 222  =");
                    sb2.append(t.getData());
                    if (t69.this.a != null) {
                        t69.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
                    }
                }
            }
        }
    }

    public t69(u69.f mLoginInfoView) {
        this.a = mLoginInfoView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getLogin(this.c, this.d, new a(isRefresh));
    }

    @Override // u69.e
    public void requestData(String mobile, String code) {
        this.c = mobile;
        this.d = code;
        loadData(true, false);
    }
}
