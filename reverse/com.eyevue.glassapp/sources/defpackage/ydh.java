package defpackage;

import android.util.Log;
import com.watchfun.transcommon.bean.callvideo.VideoTalkAppParamVO;
import com.watchfun.transcommon.bean.callvideo.VideoTalkBean;

/* JADX INFO: loaded from: classes5.dex */
public class ydh implements wdh.a {
    public static final String d = "VideoCallTalkPathPresenter";
    public final wdh.b a;
    public final xdh b = new xdh();
    public VideoTalkBean c;

    public class a implements xf3<VideoTalkAppParamVO> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 p84Var) {
        }

        @Override // defpackage.xf3
        public void onLoadError(int i, String str) {
            Log.i("aaaaaaaa", "code =" + i + "--------msg =" + str);
            ydh.this.a.loadFail(i, str);
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<VideoTalkAppParamVO> jp0Var, boolean z) {
            if (jp0Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(" t =");
                sb.append(jp0Var);
                if (jp0Var.getData() == null) {
                    ydh.this.a.loadFail(jp0Var.getCode(), jp0Var.getMsg());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" t 222  =");
                sb2.append(jp0Var.getData());
                if (ydh.this.a == null || jp0Var.getData() == null) {
                    return;
                }
                ydh.this.a.setDataSuccess(jp0Var.getData(), false);
            }
        }
    }

    public ydh(wdh.b bVar) {
        this.a = bVar;
    }

    public void loadData(VideoTalkBean videoTalkBean) {
        this.b.getVideoCallTalkPath(videoTalkBean, new a());
    }

    @Override // wdh.a
    public void refreshData(VideoTalkBean videoTalkBean) {
        loadData(videoTalkBean);
    }
}
