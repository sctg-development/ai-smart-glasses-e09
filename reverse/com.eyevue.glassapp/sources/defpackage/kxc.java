package defpackage;

import com.eyevue.common.bean.ProjectInfoBean;

/* JADX INFO: loaded from: classes4.dex */
public class kxc implements ixc.a {
    public static final String c = "ProjectInfoPresenter";
    public final ixc.b a;
    public final jxc b = new jxc();

    public class a implements xf3<ProjectInfoBean> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (kxc.this.a != null) {
                kxc.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            r59.e("ProjectInfoPresenter onLoadError", "code =" + code);
            kxc.this.a.onGetDataFail();
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<ProjectInfoBean> t, boolean isCache) {
            if (t != null) {
                if (t.getData() == null) {
                    kxc.this.a.onGetDataFail();
                } else if (kxc.this.a != null) {
                    kxc.this.a.onGetDataSuccess(t.getData(), isCache, this.a);
                }
            }
        }
    }

    public kxc(ixc.b mProjectInfoView) {
        this.a = mProjectInfoView;
    }

    private void loadData(String equipmentCode, boolean isRefresh, boolean isNeedCache) {
        this.b.getProjectData(equipmentCode, new a(isRefresh));
    }

    @Override // ixc.a
    public void requestData(String equipmentCode) {
        loadData(equipmentCode, true, false);
    }
}
