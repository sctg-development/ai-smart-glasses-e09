package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
public interface fxh {
    @e3d("SELECT name FROM workname WHERE work_spec_id=:workSpecId")
    @kya
    List<String> getNamesForWorkSpecId(@kya String workSpecId);

    @e3d("SELECT work_spec_id FROM workname WHERE name=:name")
    List<String> getWorkSpecIdsWithName(String name);

    @wr7(onConflict = 5)
    void insert(exh workName);
}
