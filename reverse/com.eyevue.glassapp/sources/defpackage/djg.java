package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface djg {
    @e3d("DELETE FROM transFreelyNew")
    void deleteAll();

    @e3d("DELETE FROM transFreelyNew WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM transFreelyNew WHERE result = :result AND messageTime = :messageTime")
    jjg findByResult(String result, long messageTime);

    @e3d("SELECT * FROM transFreelyNew")
    List<jjg> getAll();

    @e3d("SELECT * FROM transFreelyNew ORDER BY messageTime DESC LIMIT 50")
    List<jjg> getLatestTen();

    @wr7
    void insert(jjg message);

    @e3d("UPDATE transFreelyNew SET transResult = :newTransResult, voiceName = :newVoiceName,voicePath= :voicePath WHERE messageTime = :messageTime")
    void updateByMessageTime(long messageTime, String newTransResult, String newVoiceName, String voicePath);

    @e3d("UPDATE transFreelyNew SET transResult = :newTransResult , result = :text WHERE messageTime = :messageTime")
    void updateTransResultByMessageTime(long messageTime, String text, String newTransResult);

    @e3d("UPDATE transFreelyNew SET transResult = :newTransResult , voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE transFreelyNew SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);
}
