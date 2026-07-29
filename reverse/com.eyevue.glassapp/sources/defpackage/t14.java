package defpackage;

import com.eyevue.common.bean.SupportDeviceBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class t14 implements r14.a {
    public final r14.b a;
    public s14 b = new s14();

    public class a implements xf3<List<SupportDeviceBean>> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (t14.this.a != null) {
                t14.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int i, String s) {
            if (t14.this.a != null) {
                t14.this.a.loadDeviceListError();
            }
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<List<SupportDeviceBean>> baseHttpResult, boolean b) {
            if (t14.this.a != null) {
                if (baseHttpResult.getData() != null) {
                    t14.this.a.loadDeviceListSuccess(baseHttpResult.getData(), b);
                } else {
                    t14.this.a.loadDeviceListError();
                }
            }
        }
    }

    public t14(r14.b deviceListView) {
        this.a = deviceListView;
    }

    private void loadData(boolean isRefresh, boolean isNeedCache) {
        this.b.getSupportDeviceList(new a());
    }

    @Override // r14.a
    public void refreshData() {
        loadData(false, false);
    }
}
