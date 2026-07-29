package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes4.dex */
public class g24 implements otb.g {
    public static final String c = "DevicePhotoTimePresenter";
    public final otb.h a;
    public final tag b = new tag();

    public class a implements esh {
        public a() {
        }

        @Override // defpackage.esh
        public void addNetDisposable(p84 disposable) {
            if (g24.this.a != null) {
                g24.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.esh
        public void onLoadError(String var2) {
            f.e(g24.c, "setTime onLoadError: " + var2);
        }

        @Override // defpackage.esh
        public void onLoadSuccess(String result) {
            f.e("setTime success:::" + result);
        }
    }

    public g24(otb.h devicePhotoTimeView) {
        this.a = devicePhotoTimeView;
    }

    private void loadData() {
        this.b.setTime(new a());
    }

    @Override // otb.g
    public void requestData() {
        loadData();
    }
}
