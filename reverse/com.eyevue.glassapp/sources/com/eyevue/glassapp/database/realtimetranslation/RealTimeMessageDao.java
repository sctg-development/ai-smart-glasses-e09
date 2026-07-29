package com.eyevue.glassapp.database.realtimetranslation;

import defpackage.e3d;
import defpackage.ge3;
import defpackage.t4h;
import defpackage.wr7;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@ge3
public interface RealTimeMessageDao {
    @e3d("DELETE FROM realtimeMessageTb")
    void deleteAll();

    @e3d("DELETE FROM realtimeMessageTb WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM realtimeMessageTb WHERE result = :result AND messageTime = :messageTime")
    RealTimeMessageTb findByResult(String result, long messageTime);

    @e3d("SELECT * FROM realtimeMessageTb")
    List<RealTimeMessageTb> getAll();

    @e3d("SELECT * FROM realtimeMessageTb ORDER BY id DESC LIMIT 50")
    List<RealTimeMessageTb> getLatestData();

    @e3d("SELECT * FROM realtimeMessageTb ORDER BY messageTime DESC LIMIT 1")
    List<RealTimeMessageTb> getLatestOne();

    @wr7
    long insert(RealTimeMessageTb message);

    @e3d("SELECT * FROM realtimeMessageTb WHERE messageTime = :messageTime")
    RealTimeMessageTb queryByTime(long messageTime);

    @e3d("SELECT * FROM realtimeMessageTb WHERE voicePath = :voicePath")
    RealTimeMessageTb queryByVoicePath(String voicePath);

    @t4h
    int update(RealTimeMessageTb transMachineMessage);

    @e3d("UPDATE realtimeMessageTb SET transResult = :newTransResult , result = :text WHERE messageTime = :messageTime")
    void updateTransResultByMessageTime(long messageTime, String text, String newTransResult);

    @e3d("UPDATE realtimeMessageTb SET transResult = :newTransResult , voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE realtimeMessageTb SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);

    @e3d("UPDATE realtimeMessageTb SET voicePath = :voicePath  WHERE messageTime = :messageTime")
    void updateVoicePathByMessageTime(long messageTime, String voicePath);
}
