package defpackage;

import com.eyevue.common.bean.guid.NewGuidBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface n07 {

    public interface a extends us0 {
        void onGetRecListSuccess(List<NewGuidBean> list, boolean hasMore, boolean isCache, boolean isRefresh);
    }

    public interface b extends kr0<a> {
        void requestData();
    }
}
