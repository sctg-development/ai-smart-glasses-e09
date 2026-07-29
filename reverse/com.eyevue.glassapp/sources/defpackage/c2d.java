package defpackage;

import com.eyevue.common.bean.authcode.CheckDeviceNameBean;

/* JADX INFO: loaded from: classes4.dex */
public interface c2d {

    public interface a extends kr0<b> {
        void requestData(String qrCode);
    }

    public interface b extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(CheckDeviceNameBean deviceNameVO, boolean isCache, boolean isRefresh);
    }

    public interface c extends kr0<d> {
        void requestData(String qrCode);
    }

    public interface d extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(String status, boolean isCache, boolean isRefresh);
    }
}
