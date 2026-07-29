package defpackage;

import android.util.Log;
import com.eyevue.common.bean.feedback.FeedbackTypeBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class df5 implements xe5.c {
    public static final String d = "FeedbackTypePresenter";
    public final xe5.d a;
    public final cf5 b = new cf5();
    public List<FeedbackTypeBean> c;

    public class a implements xf3<List<FeedbackTypeBean>> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (df5.this.a != null) {
                df5.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            df5.this.a.onGetDataFail(code, msg);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<List<FeedbackTypeBean>> t, boolean isCache) {
            Log.i("aaaaaaaa", "t =" + t);
            if (t == null || t.getData() == null || rc2.isEmpty(t.getData())) {
                return;
            }
            df5.this.c = t.getData();
            if (df5.this.a != null) {
                df5.this.a.onGetDataSuccess(df5.this.c, isCache, this.a);
            }
        }
    }

    public df5(xe5.d mFeedbackTypeView) {
        this.a = mFeedbackTypeView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getFeedbackType(new a(isRefresh));
    }

    @Override // xe5.c
    public void requestData() {
        loadData(true, false);
    }
}
