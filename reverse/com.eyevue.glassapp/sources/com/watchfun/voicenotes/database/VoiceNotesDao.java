package com.watchfun.voicenotes.database;

import defpackage.e3d;
import defpackage.ge3;
import defpackage.t4h;
import defpackage.wr7;
import defpackage.xx3;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface VoiceNotesDao {
    @xx3
    void deleteMeetInfo(VoiceNotesBean voiceNotesBean);

    @e3d("SELECT * FROM voicenotes WHERE id = :id")
    VoiceNotesBean findById(String str);

    @e3d("SELECT * FROM voicenotes WHERE mid = :mid")
    VoiceNotesBean findByMid(long j);

    @e3d("SELECT * FROM voicenotes")
    List<VoiceNotesBean> getAll();

    @wr7
    void saveMeetInfo(VoiceNotesBean voiceNotesBean);

    @t4h
    void updateMeetInfo(VoiceNotesBean voiceNotesBean);

    @e3d("UPDATE voicenotes SET recordTime = :recordTime ,recordPath = :mp3RecordPath  WHERE recordPath = :recordPath AND createTime=:createTime")
    void updateMeetingDataByRecordPath(String str, String str2, long j, String str3);

    @e3d("UPDATE voicenotes SET id = :id  WHERE recordPath = :recordPath AND createTime=:createTime")
    void updateMeetingDataByRecordPath(String str, String str2, String str3);
}
