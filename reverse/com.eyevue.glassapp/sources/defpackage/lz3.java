package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
public interface lz3 {
    @e3d("SELECT work_spec_id FROM dependency WHERE prerequisite_id=:id")
    List<String> getDependentWorkIds(String id);

    @e3d("SELECT prerequisite_id FROM dependency WHERE work_spec_id=:id")
    List<String> getPrerequisites(String id);

    @e3d("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=:id AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)")
    boolean hasCompletedAllPrerequisites(String id);

    @e3d("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=:id")
    boolean hasDependents(String id);

    @wr7(onConflict = 5)
    void insertDependency(hz3 dependency);
}
