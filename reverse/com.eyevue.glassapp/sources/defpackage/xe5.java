package defpackage;

import com.eyevue.common.bean.feedback.FeedbackTypeBean;
import com.eyevue.common.bean.feedback.SaveFeedbackBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface xe5 {

    public interface a extends kr0<b> {
        void requestData(SaveFeedbackBean feedbackBean);
    }

    public interface b extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(String status, boolean isCache, boolean isRefresh);
    }

    public interface c extends kr0<d> {
        void requestData();
    }

    public interface d extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(List<FeedbackTypeBean> typeBean, boolean isCache, boolean isRefresh);
    }
}
