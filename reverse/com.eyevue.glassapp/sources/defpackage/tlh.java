package defpackage;

import android.util.Log;
import com.watchfun.voicenotes.bean.SaveVoiceNoteReq;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.bean.UpdateNoteTitleReq;
import com.watchfun.voicenotes.bean.VoiceNoteLimitTimeResp;

/* JADX INFO: loaded from: classes6.dex */
public class tlh implements qlh.a {
    public qlh.b a;
    public slh b = new slh();

    public class a implements xf3<SaveVoiceNoteResp> {
        public a() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 p84Var) {
            if (tlh.this.a != null) {
                tlh.this.a.addNetDisposable(p84Var);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int i, String str) {
            Log.i("aaaaaaaa", "code =" + i);
            tlh.this.a.saveVoiceNoteFail();
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<SaveVoiceNoteResp> jp0Var, boolean z) {
            if (jp0Var != null) {
                if (jp0Var.getData() == null) {
                    tlh.this.a.saveVoiceNoteFail();
                } else if (tlh.this.a != null) {
                    tlh.this.a.saveVoiceNoteSuccess(jp0Var.getData());
                }
            }
        }
    }

    public class b implements xf3<Boolean> {
        public b() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 p84Var) {
            if (tlh.this.a != null) {
                tlh.this.a.addNetDisposable(p84Var);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int i, String str) {
            if (tlh.this.a != null) {
                tlh.this.a.updateNoteTitleFail();
            }
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<Boolean> jp0Var, boolean z) {
            if (jp0Var != null) {
                if (jp0Var.getCode() == 200) {
                    if (tlh.this.a != null) {
                        tlh.this.a.updateNoteTitleSuccess();
                    }
                } else if (tlh.this.a != null) {
                    tlh.this.a.updateNoteTitleFail();
                }
            }
        }
    }

    public class c implements xf3<VoiceNoteLimitTimeResp> {
        public c() {
        }

        @Override // defpackage.xf3
        public void addNetDisposable(p84 p84Var) {
            if (tlh.this.a != null) {
                tlh.this.a.addNetDisposable(p84Var);
            }
        }

        @Override // defpackage.xf3
        public void onLoadError(int i, String str) {
            Log.i("aaaaaaaa", "code =" + i);
            tlh.this.a.queryVoiceNodeLimitFail();
        }

        @Override // defpackage.xf3
        public void onLoadSuccess(jp0<VoiceNoteLimitTimeResp> jp0Var, boolean z) {
            if (jp0Var != null) {
                VoiceNoteLimitTimeResp data = jp0Var.getData();
                if (data == null) {
                    tlh.this.a.queryVoiceNodeLimitFail();
                } else if (tlh.this.a != null) {
                    tlh.this.a.queryVoiceNodeLimitTimeSuccess(data.isLimitTimeStatus(), data.getTotalDuration(), data.getRemainingDuration());
                }
            }
        }
    }

    public tlh(qlh.b bVar) {
        this.a = bVar;
    }

    @Override // qlh.a
    public void queryVoiceNodeLimitTime() {
        this.b.queryVoiceNodeLimitTime(new c());
    }

    @Override // qlh.a
    public void saveVoiceNote(SaveVoiceNoteReq saveVoiceNoteReq) {
        this.b.saveVoiceNote(saveVoiceNoteReq, new a());
    }

    @Override // qlh.a
    public void updateNoteTitle(UpdateNoteTitleReq updateNoteTitleReq) {
        this.b.updateNoteTitle(updateNoteTitleReq, new b());
    }
}
