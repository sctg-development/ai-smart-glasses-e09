package defpackage;

import com.watchfun.transcommon.bean.callvideo.VideoTalkAppParamVO;
import com.watchfun.transcommon.bean.callvideo.VideoTalkBean;
import com.watchfun.transcommon.net.AiApiService;

/* JADX INFO: loaded from: classes5.dex */
public class xdh {
    public final AiApiService a;

    public class a extends wq0<VideoTalkAppParamVO> {
        public final /* synthetic */ xf3 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, boolean z, boolean z2, xf3 xf3Var) {
            super(str, z, z2);
            this.f = xf3Var;
        }

        @Override // defpackage.wq0
        public void onCompleted() {
        }

        @Override // defpackage.wq0
        public void onDisposable(p84 p84Var) {
            this.f.addNetDisposable(p84Var);
        }

        @Override // defpackage.wq0
        public void onFail(yy4.a aVar) {
            this.f.onLoadError(aVar.getCode(), aVar.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<VideoTalkAppParamVO> jp0Var, boolean z) {
            if (jp0Var.isSuccess()) {
                this.f.onLoadSuccess(jp0Var, z);
            } else {
                this.f.onLoadError(1002, jp0Var.getMsg());
            }
        }
    }

    public xdh() {
        gqd.clearCache();
        this.a = (AiApiService) gqd.getService(AiApiService.class, b10.g);
    }

    public void getVideoCallTalkPath(VideoTalkBean videoTalkBean, xf3<VideoTalkAppParamVO> xf3Var) {
        this.a.postCallVoiceTalk(videoTalkBean).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false, xf3Var));
    }
}
