package defpackage;

import com.eyevue.common.bean.ota.OtaBean;

/* JADX INFO: loaded from: classes4.dex */
public interface frb {

    public interface a extends kr0<b> {
        void requestData(String version, String customer);
    }

    public interface b extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(OtaBean userInfo, boolean isCache, boolean isRefresh);
    }
}
