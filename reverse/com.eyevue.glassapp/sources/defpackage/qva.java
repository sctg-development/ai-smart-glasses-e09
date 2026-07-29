package defpackage;

import com.eyevue.common.bean.guid.NewGuidDataBean;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qva {
    public void getGuidList(boolean isNeedCache, boolean isSaveResultData, xf3<NewGuidDataBean> listener) {
        try {
            NewGuidDataBean newGuidDataBean = (NewGuidDataBean) e07.fromJson(new JSONObject(f9h.getFromAssets("guid_data.json")).optJSONObject("data").toString(), NewGuidDataBean.class);
            jp0<NewGuidDataBean> jp0Var = new jp0<>();
            jp0Var.setCode(200);
            jp0Var.setMsg(FirebaseAnalytics.d.H);
            jp0Var.setData(newGuidDataBean);
            if (jp0Var.isSuccess()) {
                listener.onLoadSuccess(jp0Var, false);
            } else {
                listener.onLoadError(1002, jp0Var.getMsg());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
