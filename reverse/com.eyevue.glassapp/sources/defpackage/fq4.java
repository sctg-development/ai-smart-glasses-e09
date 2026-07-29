package defpackage;

import android.util.Log;
import com.eyevue.common.bean.login.UserBean;

/* JADX INFO: loaded from: classes4.dex */
public class fq4 implements u69.a {
    public static final String d = "EmailCodePresenter";
    public final u69.b a;
    public final bs6 b = new bs6();
    public String c;

    public class a implements xf3<String> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (fq4.this.a != null) {
                fq4.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t == null) {
                fq4.this.a.onGetDataFail();
                return;
            }
            Log.i("aaaaaaaa", "t =" + t);
            Log.i("aaaaaaaa", "3222t =" + t);
            if (fq4.this.a != null) {
                Log.i("aaaaaaaa", "t =" + t.getMsg());
                Log.i("aaaaaaaa", "t =" + t.getCode());
                fq4.this.a.onGetDataSuccess("200", isCache, this.a);
            }
        }
    }

    public fq4(u69.b mEmailCodeView) {
        this.a = mEmailCodeView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        UserBean userBean = new UserBean();
        userBean.setEmail(this.c);
        this.b.getEmailCodeData(userBean, new a(isRefresh));
    }

    @Override // u69.a
    public void requestData(String email) {
        this.c = email;
        loadData(true, false);
    }
}
