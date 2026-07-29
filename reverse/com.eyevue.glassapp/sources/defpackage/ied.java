package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.eyevue.common.bean.login.UserBean;
import com.eyevue.common.bean.login.UserTokenBean;

/* JADX INFO: loaded from: classes4.dex */
public class ied implements u69.i {
    public static final String c = "RefreshTokenPresenter";
    public final u69.j a;
    public final hed b = new hed();

    public class a implements xf3<UserTokenBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (ied.this.a != null) {
                ied.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<UserTokenBean> t, boolean isCache) {
            if (t != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(" t =");
                sb.append(t);
                if (t.getData() == null) {
                    ied.this.a.onGetDataFail();
                } else if (ied.this.a != null) {
                    ied.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
                }
            }
        }
    }

    public ied(u69.j mRefreshTokenView) {
        this.a = mRefreshTokenView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        UserBean userBean = new UserBean();
        String string = kxd.getInstance().getString("SP_KEY_REFRESH_TOKEN");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        userBean.setRefreshToken(string);
        this.b.refreshToken(userBean, new a(isRefresh));
    }

    @Override // u69.i
    public void requestData() {
        loadData(true, false);
    }
}
