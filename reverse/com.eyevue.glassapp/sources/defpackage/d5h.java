package defpackage;

import android.util.Log;
import com.eyevue.common.bean.login.UserInfoBean;

/* JADX INFO: loaded from: classes4.dex */
public class d5h implements u69.q {
    public static final String d = "UpdateUserInfoPresenter";
    public final u69.r a;
    public final c5h b = new c5h();
    public UserInfoBean c;

    public class a implements xf3<String> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (d5h.this.a != null) {
                d5h.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            d5h.this.a.onGetDataFail(code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t != null) {
                Log.i("aaaaaaaa", "t =" + t);
                Log.i("aaaaaaaa", "3222t =" + t);
                if (d5h.this.a == null || t.getData() == null) {
                    return;
                }
                Log.i("aaaaaaaa", "t =" + t);
                d5h.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
            }
        }
    }

    public d5h(u69.r mUserInfoView) {
        this.a = mUserInfoView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.updateUserInfoData(this.c, new a(isRefresh));
    }

    @Override // u69.q
    public void requestData(UserInfoBean userInfo) {
        this.c = userInfo;
        loadData(true, false);
    }
}
