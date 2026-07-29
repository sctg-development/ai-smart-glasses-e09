package defpackage;

import android.util.Log;
import com.eyevue.common.bean.GuideVideoBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class z07 implements ixc.a {
    public static final String c = "GuideVideoPresenter";
    public final r07.a a;
    public final s07 b = new s07();

    public class a implements xf3<List<GuideVideoBean>> {
        public final /* synthetic */ boolean a;

        public a(final boolean val$isRefresh) {
            this.a = val$isRefresh;
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 disposable) {
            if (z07.this.a != null) {
                z07.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int code, String msg) {
            Log.i("aaaaaaaa", "code =" + code);
            z07.this.a.onGetGuideVideoListFail();
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<List<GuideVideoBean>> t, boolean isCache) {
            if (t != null) {
                if (t.getData() == null) {
                    z07.this.a.onGetGuideVideoListFail();
                } else if (z07.this.a != null) {
                    z07.this.a.onGetGuideVideoListSuccess(t.getData(), isCache, this.a);
                }
            }
        }
    }

    public z07(r07.a mGuideVideoView) {
        this.a = mGuideVideoView;
    }

    private void loadData(String videoCode, boolean isRefresh, boolean isNeedCache) {
        this.b.getGuideVideoList(videoCode, new a(isRefresh));
    }

    @Override // ixc.a
    public void requestData(String equipmentCode) {
        loadData(equipmentCode, true, false);
    }
}
