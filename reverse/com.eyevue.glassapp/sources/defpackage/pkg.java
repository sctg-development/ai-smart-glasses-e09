package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface pkg {
    @e3d("DELETE FROM transMachineAiPublic")
    void deleteAll();

    @e3d("DELETE FROM transMachineAiPublic WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM transMachineAiPublic WHERE result = :result AND messageTime = :messageTime")
    rkg findByResult(String result, long messageTime);

    @e3d("SELECT * FROM transMachineAiPublic")
    List<rkg> getAll();

    @e3d("SELECT * FROM transMachineAiPublic ORDER BY id DESC LIMIT 50")
    List<rkg> getLatestData();

    @e3d("SELECT * FROM transMachineAiPublic ORDER BY messageTime DESC LIMIT 1")
    List<rkg> getLatestOne();

    @wr7
    long insert(rkg message);

    @e3d("SELECT * FROM transMachineAiPublic WHERE messageTime = :messageTime")
    rkg queryByTime(long messageTime);

    @e3d("SELECT * FROM transMachineAiPublic WHERE voicePath = :voicePath")
    rkg queryByVoicePath(String voicePath);

    @t4h
    int update(rkg transMachineMessage);

    @e3d("UPDATE transMachineAiPublic SET transResult = :newTransResult , result = :text WHERE messageTime = :messageTime")
    void updateTransResultByMessageTime(long messageTime, String text, String newTransResult);

    @e3d("UPDATE transMachineAiPublic SET transResult = :newTransResult , voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE transMachineAiPublic SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);

    @e3d("UPDATE transMachineAiPublic SET voicePath = :voicePath  WHERE messageTime = :messageTime")
    void updateVoicePathByMessageTime(long messageTime, String voicePath);
}
