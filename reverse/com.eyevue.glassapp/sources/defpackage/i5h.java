package defpackage;

import com.eyevue.common.bean.update.VersionData;

/* JADX INFO: loaded from: classes4.dex */
public class i5h implements g5h.a {
    public final g5h.b a;
    public h5h b = new h5h();

    public class a implements xf3<VersionData> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (i5h.this.a != null) {
                i5h.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<VersionData> t, boolean isCache) {
            if (i5h.this.a == null || t.getData() == null) {
                return;
            }
            i5h.this.a.loadVersionSuccess(t.getData(), isCache);
        }
    }

    public i5h(g5h.b mView) {
        this.a = mView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getCheckVersion(isNeedCache, isRefresh, new a());
    }

    @Override // g5h.a
    public void refreshData() {
        loadData(false, false);
    }
}
