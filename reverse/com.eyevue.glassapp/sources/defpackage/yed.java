package defpackage;

import android.util.Log;
import com.eyevue.common.bean.login.UserBean;
import com.eyevue.common.bean.login.UserTokenBean;

/* JADX INFO: loaded from: classes4.dex */
public class yed implements u69.k {
    public static final String d = "RegisterUserPresenter";
    public final u69.l a;
    public final xed b = new xed();
    public UserBean c;

    public class a implements xf3<UserTokenBean> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (yed.this.a != null) {
                yed.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "onLoadError code =" + code);
            Log.i("aaaaaaaa", "onLoadError msg =" + msg);
            yed.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<UserTokenBean> t, boolean isCache) {
            if (t == null || yed.this.a == null) {
                return;
            }
            Log.i("aaaaaaaa", "t =" + t.getData());
            Log.i("aaaaaaaa", "t =" + t.getCode());
            if (t.getData() != null) {
                yed.this.a.onGetDataSuccess(t.getCode(), t.getData());
            } else {
                yed.this.a.onGetDataFail(t.getCode(), t.getMsg());
            }
        }
    }

    public yed(u69.l mRegisterEmailView) {
        this.a = mRegisterEmailView;
    }

    private void loadData() {
        this.b.postRegisterUserData(this.c, new a());
    }

    @Override // u69.k
    public void requestData(UserBean userBean) {
        this.c = userBean;
        loadData();
    }
}
