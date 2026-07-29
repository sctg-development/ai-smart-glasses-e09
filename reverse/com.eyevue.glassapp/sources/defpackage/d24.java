package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes4.dex */
public class d24 implements otb.c {
    public static final String c = "DevicePhotoDeletePresenter";
    public final otb.d a;
    public final ay3 b = new ay3();

    public class a implements esh {
        public a() {
        }

        @Override // defpackage.esh
        public void addNetDisposable(p84 disposable) {
            if (d24.this.a != null) {
                d24.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.esh
        public void onLoadError(String var2) {
            f.e(d24.c, "getDevicePhotoList onLoadError: " + var2);
        }

        @Override // defpackage.esh
        public void onLoadSuccess(String result) {
            f.e("getDevicePhotoList success:::" + result);
        }
    }

    public d24(otb.d devicePhotoDeleteView) {
        this.a = devicePhotoDeleteView;
    }

    private void loadData(String fileName) {
        this.b.deleteFile(fileName, new a());
    }

    @Override // otb.c
    public void requestData(String fileName) {
        loadData(fileName);
    }
}
