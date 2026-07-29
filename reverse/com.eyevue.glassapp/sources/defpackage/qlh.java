package defpackage;

import com.watchfun.voicenotes.bean.SaveVoiceNoteReq;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.bean.UpdateNoteTitleReq;

/* JADX INFO: loaded from: classes6.dex */
public interface qlh {

    public interface a extends kr0<b> {
        void queryVoiceNodeLimitTime();

        void saveVoiceNote(SaveVoiceNoteReq saveVoiceNoteReq);

        void updateNoteTitle(UpdateNoteTitleReq updateNoteTitleReq);
    }

    public interface b extends us0 {
        void queryVoiceNodeLimitFail();

        void queryVoiceNodeLimitTimeSuccess(boolean z, int i, int i2);

        void saveVoiceNoteFail();

        void saveVoiceNoteSuccess(SaveVoiceNoteResp saveVoiceNoteResp);

        void updateNoteTitleFail();

        void updateNoteTitleSuccess();
    }
}
