package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes4.dex */
public class c24 implements otb.a {
    public static final String c = "DevicePhotoDataPresenter";
    public final otb.b a;
    public final if3 b = new if3();

    public class a implements esh {
        public a() {
        }

        @Override // defpackage.esh
        public void addNetDisposable(p84 disposable) {
            if (c24.this.a != null) {
                c24.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.esh
        public void onLoadError(String var2) {
            f.e(c24.c, "setData onLoadError: " + var2);
        }

        @Override // defpackage.esh
        public void onLoadSuccess(String result) {
            f.e("setData success:::" + result);
        }
    }

    public c24(otb.b devicePhotoDataView) {
        this.a = devicePhotoDataView;
    }

    private void loadData() {
        this.b.setData(new a());
    }

    @Override // otb.a
    public void requestData() {
        loadData();
    }
}
