package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
public interface iuf {
    @e3d("SELECT * FROM SystemIdInfo WHERE work_spec_id=:workSpecId")
    @l1b
    huf getSystemIdInfo(@kya String workSpecId);

    @e3d("SELECT DISTINCT work_spec_id FROM SystemIdInfo")
    @kya
    List<String> getWorkSpecIds();

    @wr7(onConflict = 1)
    void insertSystemIdInfo(@kya huf systemIdInfo);

    @e3d("DELETE FROM SystemIdInfo where work_spec_id=:workSpecId")
    void removeSystemIdInfo(@kya String workSpecId);
}
