package com.eyevue.glassapp.database.aichat;

import defpackage.e3d;
import defpackage.ge3;
import defpackage.wr7;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@ge3
public interface AiChatMessageDao {
    @e3d("DELETE FROM AiChat")
    void deleteAll();

    @e3d("DELETE FROM AiChat WHERE messageTime = :messageTime")
    void deleteSelectData(long messageTime);

    @e3d("SELECT * FROM AiChat")
    List<AiChatMessage> getAll();

    @e3d("SELECT * FROM AiChat ORDER BY messageTime DESC")
    List<AiChatMessage> getLatestTen();

    @wr7(onConflict = 1)
    void insert(AiChatMessage message);
}
