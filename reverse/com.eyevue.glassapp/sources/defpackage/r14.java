package defpackage;

import com.eyevue.common.bean.SupportDeviceBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface r14 {

    public interface a extends kr0<b> {
        void refreshData();
    }

    public interface b extends us0 {
        void loadDeviceListError();

        void loadDeviceListSuccess(List<SupportDeviceBean> deviceList, boolean isCache);
    }
}
