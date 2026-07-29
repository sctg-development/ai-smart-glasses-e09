package defpackage;

import androidx.lifecycle.q;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface ekg {
    @e3d("DELETE FROM transMachineMsg")
    void deleteAll();

    @e3d("DELETE FROM transMachineRecord")
    void deleteAllRecord();

    @e3d("DELETE FROM transMachineRecord WHERE id = :id")
    void deleteRecordById(long id);

    @e3d("DELETE FROM transMachineMsg WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("DELETE FROM transMachineRecord WHERE time = :time")
    void deleteSelectRecordData(long time);

    @e3d("SELECT * FROM transMachineMsg WHERE result = :result AND messageTime = :messageTime")
    nkg findByResult(String result, long messageTime);

    @e3d("SELECT * FROM transMachineMsg")
    List<nkg> getAll();

    @e3d("SELECT * FROM transMachineRecord ORDER BY time DESC")
    List<tkg> getAllRecord();

    @e3d("SELECT * FROM transMachineRecord ORDER BY time DESC")
    q<List<tkg>> getAllRecordLiveData();

    @e3d("SELECT * FROM transMachineMsg ORDER BY id DESC LIMIT 50")
    List<nkg> getLatestData();

    @e3d("SELECT * FROM transMachineMsg ORDER BY messageTime DESC LIMIT 1")
    List<nkg> getLatestOne();

    @e3d("SELECT * FROM transMachineMsg ORDER BY messageTime DESC LIMIT 50")
    List<nkg> getLatestTen();

    @e3d("SELECT * FROM transMachineRecord WHERE id =:id")
    tkg getRecordById(long id);

    @e3d("SELECT COUNT(*) FROM transMachineRecord WHERE date(time/1000, 'unixepoch') = date('now')")
    int getTodayRecordCount();

    @wr7
    long insert(nkg message);

    @wr7
    void insert(tkg record);

    @e3d("SELECT * FROM transMachineMsg WHERE voicePath = :voicePath")
    nkg queryByVoicePath(String voicePath);

    @e3d("UPDATE transMachineRecord SET name = :name ,sourceVoicePath =:mp3Path WHERE id = :id")
    void reRecordNameById(long id, String name, String mp3Path);

    @e3d("UPDATE transMachineRecord SET sourceVoicePath = :sourceVoicePath  WHERE id = :id")
    void updateSourceVoicePathById(long id, String sourceVoicePath);

    @e3d("UPDATE transMachineRecord SET sourceVoicePath = :sourceVoicePath  WHERE time = :time")
    void updateSourceVoicePathByTime(long time, String sourceVoicePath);

    @e3d("UPDATE transMachineMsg SET transResult = :newTransResult , result = :text WHERE messageTime = :messageTime")
    void updateTransResultByMessageTime(long messageTime, String text, String newTransResult);

    @e3d("UPDATE transMachineMsg SET transResult = :newTransResult , voiceName = :newVoiceName WHERE id = :id")
    void updateTransResultByResult(Integer id, String newTransResult, String newVoiceName);

    @e3d("UPDATE transMachineMsg SET voicePath = :voicePath  WHERE id = :id")
    void updateVoicePathById(long id, String voicePath);

    @e3d("UPDATE transMachineMsg SET voicePath = :voicePath  WHERE messageTime = :messageTime")
    void updateVoicePathByMessageTime(long messageTime, String voicePath);
}
