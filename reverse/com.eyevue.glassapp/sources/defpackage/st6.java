package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.eyevue.common.bean.login.UserInfoBean;

/* JADX INFO: loaded from: classes4.dex */
public class st6 implements u69.s {
    public static final String c = "GetUserInfoPresenter";
    public final u69.t a;
    public final rt6 b = new rt6();

    public class a implements xf3<UserInfoBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (st6.this.a != null) {
                st6.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            st6.this.a.onGetDataFail(code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<UserInfoBean> t, boolean isCache) {
            if (t != null) {
                Log.i("aaaaaaaa", "t =" + t);
                Log.i("aaaaaaaa", "3222t =" + t);
                if (st6.this.a == null || t.getData() == null) {
                    return;
                }
                Log.i("aaaaaaaa", "t =" + t);
                st6.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
            }
        }
    }

    public st6(u69.t mUserInfoView) {
        this.a = mUserInfoView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getUserInfoData(new a(isRefresh));
    }

    @Override // u69.s
    public void requestData() {
        String string = kxd.getInstance().getString("KEY_TOKEN");
        String string2 = kxd.getInstance().getString("KEY_LOGIN_EMAIL");
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
            return;
        }
        loadData(true, false);
    }
}
