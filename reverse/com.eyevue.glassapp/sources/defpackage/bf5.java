package defpackage;

import android.util.Log;
import com.eyevue.common.bean.feedback.SaveFeedbackBean;

/* JADX INFO: loaded from: classes4.dex */
public class bf5 implements xe5.a {
    public static final String d = "FeedbackSubmitPresenter";
    public final xe5.b a;
    public final af5 b = new af5();
    public SaveFeedbackBean c;

    public class a implements xf3<String> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (bf5.this.a != null) {
                bf5.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            bf5.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<String> t, boolean isCache) {
            if (t == null || bf5.this.a == null) {
                return;
            }
            bf5.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
        }
    }

    public bf5(xe5.b mFeedbackSubmitView) {
        this.a = mFeedbackSubmitView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.submitFeedback(this.c, new a(isRefresh));
    }

    @Override // xe5.a
    public void requestData(SaveFeedbackBean feedbackBean) {
        this.c = feedbackBean;
        loadData(true, false);
    }
}
