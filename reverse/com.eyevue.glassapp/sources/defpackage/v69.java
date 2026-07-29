package defpackage;

import android.util.Log;
import com.eyevue.common.bean.login.UserTokenBean;

/* JADX INFO: loaded from: classes4.dex */
public class v69 implements u69.e {
    public static final String e = "ProjectInfoPresenter";
    public final u69.f a;
    public final gq4 b = new gq4();
    public String c;
    public String d;

    public class a implements xf3<UserTokenBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (v69.this.a != null) {
                v69.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code + "--------msg =" + msg);
            v69.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<UserTokenBean> t, boolean isCache) {
            if (t != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(" t =");
                sb.append(t);
                if (t.getData() == null) {
                    v69.this.a.onGetDataFail(t.getCode(), t.getMsg());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" t 222  =");
                sb2.append(t.getData());
                if (v69.this.a == null || t.getData() == null) {
                    return;
                }
                v69.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
            }
        }
    }

    public v69(u69.f mLoginInfoView) {
        this.a = mLoginInfoView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getLogin(this.c, this.d, new a(isRefresh));
    }

    @Override // u69.e
    public void requestData(String email, String password) {
        this.c = email;
        this.d = password;
        loadData(true, false);
    }
}
