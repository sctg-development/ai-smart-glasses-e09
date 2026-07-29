package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface xlg {
    @e3d("DELETE FROM twoEarTransAi")
    void deleteAll();

    @e3d("DELETE FROM twoEarTransAi WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM twoEarTransAi WHERE result = :result AND messageTime = :messageTime")
    zlg findByResult(String result, long messageTime);

    @e3d("SELECT * FROM twoEarTransAi")
    List<zlg> getAll();

    @e3d("SELECT * FROM twoEarTransAi ORDER BY messageTime DESC LIMIT 50")
    List<zlg> getLatestTen();

    @wr7
    void insert(zlg message);

    @e3d("UPDATE twoEarTransAi SET transResult = :newTransResult , result = :text WHERE messageTime = :messageTime")
    void updateTransResultByMessageTime(long messageTime, String text, String newTransResult);

    @e3d("UPDATE twoEarTransAi SET transResult = :newTransResult ,voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE twoEarTransAi SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);
}
