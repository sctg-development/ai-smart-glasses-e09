package defpackage;

import com.watchfun.transcommon.bean.callvideo.VideoTalkAppParamVO;
import com.watchfun.transcommon.bean.callvideo.VideoTalkBean;

/* JADX INFO: loaded from: classes5.dex */
public interface wdh {

    public interface a extends kr0<b> {
        void refreshData(VideoTalkBean videoTalkBean);
    }

    public interface b extends us0 {
        void loadFail(int i, String str);

        void setDataSuccess(VideoTalkAppParamVO videoTalkAppParamVO, boolean z);
    }
}
