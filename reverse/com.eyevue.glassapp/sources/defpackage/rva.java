package defpackage;

import com.eyevue.common.bean.guid.NewGuidBean;
import com.eyevue.common.bean.guid.NewGuidDataBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class rva implements n07.b {
    public static final String f = "NewGuidPresenter";
    public final n07.a a;
    public int c = 1;
    public List<NewGuidBean> d = new ArrayList();
    public boolean e = false;
    public final qva b = new qva();

    public class a implements xf3<NewGuidDataBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (rva.this.a != null) {
                rva.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<NewGuidDataBean> t, boolean isCache) {
            if (this.a) {
                rva.this.d.clear();
            }
            if (t == null || t.getData() == null || rc2.isEmpty(t.getData().getList())) {
                return;
            }
            rva.this.d = t.getData().getList();
            if (rva.this.a != null) {
                rva.this.a.onGetRecListSuccess(rva.this.d, rva.this.e, isCache, this.a);
            }
        }
    }

    public rva(n07.a mRecContainerView) {
        this.a = mRecContainerView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getGuidList(isNeedCache, isRefresh, new a(isRefresh));
    }

    @Override // n07.b
    public void requestData() {
        this.e = false;
        loadData(true, true);
    }
}
