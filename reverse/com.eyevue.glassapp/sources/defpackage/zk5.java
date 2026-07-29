package defpackage;

import android.util.Log;
import com.eyevue.common.bean.login.UserBean;

/* JADX INFO: loaded from: classes4.dex */
public class zk5 implements u69.c {
    public static final String d = "FindPasswordPresenter";
    public final u69.d a;
    public final yk5 b = new yk5();
    public UserBean c;

    public class a implements xf3<String> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (zk5.this.a != null) {
                zk5.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            Log.i("aaaaaaaa", "msg =" + msg);
            zk5.this.a.onGetDataFail(msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t == null || zk5.this.a == null) {
                return;
            }
            Log.i("aaaaaaaa", "t =" + t.getCode());
            Log.i("aaaaaaaa", "t =" + t.getMsg());
            zk5.this.a.onGetDataSuccess(String.valueOf(t.getCode()));
        }
    }

    public zk5(u69.d mFindPasswordView) {
        this.a = mFindPasswordView;
    }

    private void loadData() {
        this.b.postFindPasswordData(this.c, new a());
    }

    @Override // u69.c
    public void requestData(UserBean userBean) {
        this.c = userBean;
        loadData();
    }
}
