package defpackage;

import com.eyevue.common.bean.update.VersionData;

/* JADX INFO: loaded from: classes4.dex */
public interface g5h {

    public interface a extends kr0<b> {
        void refreshData();
    }

    public interface b extends us0 {
        void loadVersionSuccess(VersionData versionData, boolean isCache);
    }
}
