package defpackage;

import com.eyevue.common.bean.adconfig.AdConfigDataBean;
import com.eyevue.common.bean.adconfig.AdConfigInfoBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface a08 {

    public interface a extends kr0<b> {
        void requestData(int id);
    }

    public interface b extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(AdConfigInfoBean adConfigData, boolean isCache, boolean isRefresh);
    }

    public interface c extends kr0<d> {
        void requestData();
    }

    public interface d extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(List<AdConfigDataBean> adConfigData, boolean isCache, boolean isRefresh);
    }
}
