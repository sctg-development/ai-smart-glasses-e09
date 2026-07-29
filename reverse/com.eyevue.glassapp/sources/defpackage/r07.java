package defpackage;

import com.eyevue.common.bean.GuideVideoBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface r07 {

    public interface a extends us0 {
        void onGetGuideVideoListFail();

        void onGetGuideVideoListSuccess(List<GuideVideoBean> list, boolean isCache, boolean isRefresh);
    }

    public interface b extends kr0<a> {
        void requestData();
    }
}
