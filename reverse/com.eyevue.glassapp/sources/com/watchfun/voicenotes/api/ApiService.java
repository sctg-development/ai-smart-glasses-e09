package com.watchfun.voicenotes.api;

import com.watchfun.voicenotes.bean.SaveVoiceNoteReq;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.bean.UpdateNoteTitleReq;
import com.watchfun.voicenotes.bean.VoiceNoteLimitTimeResp;
import defpackage.jp0;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes6.dex */
public interface ApiService {
    @GET(ApiPath.VOICE_NOTE_GET_LIMIT_TIME)
    Observable<jp0<VoiceNoteLimitTimeResp>> queryVoiceNodeLimitTime();

    @POST(ApiPath.SAVE_VOICE_NOTE)
    Observable<jp0<SaveVoiceNoteResp>> saveVoiceNote(@Body SaveVoiceNoteReq saveVoiceNoteReq);

    @POST(ApiPath.UPDATE_VOICE_NOTE_TITLE)
    Observable<jp0<Boolean>> updateVoiceNoteTitle(@Body UpdateNoteTitleReq updateNoteTitleReq);
}
