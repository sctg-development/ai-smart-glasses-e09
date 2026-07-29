package defpackage;

import com.watchfun.voicenotes.api.AiVoiceNoteApi;
import com.watchfun.voicenotes.api.ApiPath;
import com.watchfun.voicenotes.api.ApiService;
import com.watchfun.voicenotes.bean.SaveVoiceNoteReq;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.bean.UpdateNoteTitleReq;
import com.watchfun.voicenotes.bean.VoiceNoteLimitTimeResp;

/* JADX INFO: loaded from: classes6.dex */
public class slh {
    public final ApiService a = fqd.getApiService();

    public class a extends wq0<SaveVoiceNoteResp> {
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
            r59.dOnlyEvent("appName = " + ol.getInstance().getAppName() + " reqHost=" + AiVoiceNoteApi.BASE_URL + " reqUrl =" + ApiPath.SAVE_VOICE_NOTE + " reqProtol = https  resCode=" + aVar.getCode() + " resMsg=" + aVar.getMessage());
            this.f.onLoadError(aVar.getCode(), aVar.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<SaveVoiceNoteResp> jp0Var, boolean z) {
            r59.dOnlyEvent("appName = " + ol.getInstance().getAppName() + " reqHost=" + AiVoiceNoteApi.BASE_URL + " reqUrl =" + ApiPath.SAVE_VOICE_NOTE + " reqProtol = https  resCode=" + jp0Var.getCode() + " resMsg=" + jp0Var.getMsg());
            if (jp0Var.isSuccess()) {
                this.f.onLoadSuccess(jp0Var, z);
            } else {
                this.f.onLoadError(1002, jp0Var.getMsg());
            }
        }
    }

    public class b extends wq0<Boolean> {
        public final /* synthetic */ xf3 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z, boolean z2, xf3 xf3Var) {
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
            r59.dOnlyEvent("appName = " + ol.getInstance().getAppName() + " reqHost=" + AiVoiceNoteApi.BASE_URL + " reqUrl =" + ApiPath.UPDATE_VOICE_NOTE_TITLE + " reqProtol = https  resCode=" + aVar.getCode() + " resMsg=" + aVar.getMessage());
            this.f.onLoadError(aVar.getCode(), aVar.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<Boolean> jp0Var, boolean z) {
            r59.dOnlyEvent("appName = " + ol.getInstance().getAppName() + " reqHost=" + AiVoiceNoteApi.BASE_URL + " reqUrl =" + ApiPath.UPDATE_VOICE_NOTE_TITLE + " reqProtol = https  resCode=" + jp0Var.getCode() + " resMsg=" + jp0Var.getMsg());
            if (jp0Var.isSuccess()) {
                this.f.onLoadSuccess(jp0Var, z);
            } else {
                this.f.onLoadError(1002, jp0Var.getMsg());
            }
        }
    }

    public class c extends wq0<VoiceNoteLimitTimeResp> {
        public final /* synthetic */ xf3 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z, boolean z2, xf3 xf3Var) {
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
            r59.dOnlyEvent("appName = " + ol.getInstance().getAppName() + " reqHost=" + AiVoiceNoteApi.BASE_URL + " reqUrl =" + ApiPath.VOICE_NOTE_GET_LIMIT_TIME + " reqProtol = https  resCode=" + aVar.getCode() + " resMsg=" + aVar.getMessage());
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<VoiceNoteLimitTimeResp> jp0Var, boolean z) {
            r59.dOnlyEvent("appName = " + ol.getInstance().getAppName() + " reqHost=" + AiVoiceNoteApi.BASE_URL + " reqUrl =" + ApiPath.VOICE_NOTE_GET_LIMIT_TIME + " reqProtol = https  resCode=" + jp0Var.getCode() + " resMsg=" + jp0Var.getMsg());
            if (jp0Var.isSuccess()) {
                this.f.onLoadSuccess(jp0Var, z);
            } else {
                this.f.onLoadError(1002, jp0Var.getMsg());
            }
        }
    }

    public void queryVoiceNodeLimitTime(xf3<VoiceNoteLimitTimeResp> xf3Var) {
        this.a.queryVoiceNodeLimitTime().subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new c("", false, false, xf3Var));
    }

    public void saveVoiceNote(SaveVoiceNoteReq saveVoiceNoteReq, xf3<SaveVoiceNoteResp> xf3Var) {
        this.a.saveVoiceNote(saveVoiceNoteReq).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false, xf3Var));
    }

    public void updateNoteTitle(UpdateNoteTitleReq updateNoteTitleReq, xf3<Boolean> xf3Var) {
        this.a.updateVoiceNoteTitle(updateNoteTitleReq).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new b("", false, false, xf3Var));
    }
}
