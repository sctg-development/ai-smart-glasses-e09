package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes4.dex */
public class vy8 implements otb.i {
    public static final String c = "LivePresenter";
    public final otb.j a;
    public final ty8 b = new ty8();

    public class a implements esh {
        public a() {
        }

        @Override // defpackage.esh
        public void addNetDisposable(p84 disposable) {
            if (vy8.this.a != null) {
                vy8.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.esh
        public void onLoadError(String var2) {
            f.e(vy8.c, "startLive onLoadError: " + var2);
            if (vy8.this.a != null) {
                vy8.this.a.onLiveFail(var2);
            }
        }

        @Override // defpackage.esh
        public void onLoadSuccess(String result) {
            f.e("startLive success:::" + result);
            if (vy8.this.a != null) {
                vy8.this.a.onLiveSuccess();
            }
        }
    }

    public vy8(otb.j liveView) {
        this.a = liveView;
    }

    private void loadData() {
        this.b.startLive(new a());
    }

    @Override // otb.i
    public void requestData() {
        loadData();
    }
}
