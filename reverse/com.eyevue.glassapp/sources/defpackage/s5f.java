package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class s5f implements u69.o {
    public static final String d = "SmsCodePresenter";
    public final u69.p a;
    public final qs6 b = new qs6();
    public String c;

    public class a implements xf3<String> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (s5f.this.a != null) {
                s5f.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t == null) {
                s5f.this.a.onGetDataFail();
                return;
            }
            Log.i("aaaaaaaa", "t =" + t);
            Log.i("aaaaaaaa", "3222t =" + t);
            if (s5f.this.a != null) {
                Log.i("aaaaaaaa", "t =" + t);
                s5f.this.a.onGetDataSuccess("200", isCache, this.a);
            }
        }
    }

    public s5f(u69.p mSmsCodeView) {
        this.a = mSmsCodeView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getSmsCodeData(this.c, new a(isRefresh));
    }

    @Override // u69.o
    public void requestData(String mobile) {
        this.c = mobile;
        loadData(true, false);
    }
}
