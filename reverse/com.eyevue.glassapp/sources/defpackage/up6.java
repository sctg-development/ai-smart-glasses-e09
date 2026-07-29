package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@ge3
public interface up6 {
    @e3d("DELETE FROM gptAiChat")
    void deleteAll();

    @e3d("DELETE FROM gptAiChat WHERE messageTime = :messageTime")
    void deleteSelectData(long j);

    @e3d("SELECT * FROM gptAiChat")
    List<sp6> getAll();

    @e3d("SELECT * FROM gptAiChat ORDER BY messageTime DESC LIMIT 50")
    List<sp6> getLatestTen();

    @wr7(onConflict = 1)
    void insert(sp6 sp6Var);
}
