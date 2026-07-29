package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface mjg {
    @e3d("DELETE FROM transHeadSetAi")
    void deleteAll();

    @e3d("DELETE FROM transHeadSetAi WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM transHeadSetAi WHERE result = :result AND messageTime = :messageTime")
    ljg findByResult(String result, long messageTime);

    @e3d("SELECT * FROM transHeadSetAi")
    List<ljg> getAll();

    @e3d("SELECT * FROM transHeadSetAi ORDER BY messageTime DESC LIMIT 50")
    List<ljg> getLatestTen();

    @wr7
    void insert(ljg message);

    @e3d("UPDATE transHeadSetAi SET transResult = :newTransResult , result = :text WHERE messageTime = :messageTime")
    void updateTransResultByMessageTime(long messageTime, String text, String newTransResult);

    @e3d("UPDATE transHeadSetAi SET transResult = :newTransResult,voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE transHeadSetAi SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);
}
