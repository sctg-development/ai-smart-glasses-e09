package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ge3
public interface aca {
    @e3d("SELECT * FROM chatAiNew")
    List<tk> getAll();

    @e3d("SELECT * FROM chatAiNew ORDER BY messageTime DESC LIMIT 50")
    List<tk> getLatestTen();

    @wr7
    void insert(tk message);
}
