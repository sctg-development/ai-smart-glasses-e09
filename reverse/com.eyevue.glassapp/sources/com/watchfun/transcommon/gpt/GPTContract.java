package com.watchfun.transcommon.gpt;

import android.content.Context;
import com.watchfun.transcommon.bean.ai.ChatMessageDTO;
import defpackage.c;
import defpackage.kr0;
import defpackage.us0;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface GPTContract {

    public interface AiDialogueView extends us0 {
        void loadDataSuccess(String str);
    }

    public interface AiGPTAudioFilePresenter extends kr0<AiGPTAudioView> {
        void refreshData(File file, String str);
    }

    public interface AiGPTAudioView extends us0 {
        void loadRecListSuccess(String str, boolean z, boolean z2, boolean z3);
    }

    public interface AiGPTDialoguePresenter extends kr0<AiDialogueView> {
        void refreshData(List<c.b> list, ChatMessageDTO chatMessageDTO);
    }

    public interface AiGPTTextToAudioPresenter extends kr0<AiGPTTextToAudioView> {
        void refreshData(Context context, String str, String str2, String str3);
    }

    public interface AiGPTTextToAudioView extends us0 {
        void loadAudioListSuccess(File file);
    }
}
