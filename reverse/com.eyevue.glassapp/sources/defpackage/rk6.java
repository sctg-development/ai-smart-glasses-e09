package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface rk6 {
    @e3d("DELETE FROM freedomTalkAi")
    void deleteAll();

    @e3d("DELETE FROM freedomTalkAi WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM freedomTalkAi WHERE result = :result AND messageTime = :messageTime")
    tk6 findByResult(String result, long messageTime);

    @e3d("SELECT * FROM freedomTalkAi")
    List<tk6> getAll();

    @e3d("SELECT * FROM freedomTalkAi ORDER BY messageTime DESC LIMIT 50")
    List<tk6> getLatestTen();

    @wr7
    void insert(tk6 message);

    @e3d("UPDATE freedomTalkAi SET transResult = :newTransResult , voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE freedomTalkAi SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);
}
