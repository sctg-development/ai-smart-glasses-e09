package defpackage;

import com.eyevue.common.bean.ProjectInfoBean;

/* JADX INFO: loaded from: classes4.dex */
public interface ixc {

    public interface a extends kr0<b> {
        void requestData(String equipmentCode);
    }

    public interface b extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(ProjectInfoBean projectInfo, boolean isCache, boolean isRefresh);
    }
}
