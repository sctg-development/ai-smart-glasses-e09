package defpackage;

import com.watchfun.transcommon.bean.photo.PhotoTransBean;

/* JADX INFO: loaded from: classes6.dex */
public interface aec {

    public interface a extends kr0<b> {
        void refreshData();
    }

    public interface b extends us0 {
        void loadFail();

        void onDisposable(p84 p84Var);

        void setDataSuccess(PhotoTransBean photoTransBean, boolean z);
    }
}
