package defpackage;

import androidx.work.b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
@fpd({fpd.a.LIBRARY_GROUP})
public interface ixh {
    @e3d("DELETE from WorkProgress where work_spec_id=:workSpecId")
    void delete(@kya String workSpecId);

    @e3d("DELETE FROM WorkProgress")
    void deleteAll();

    @e3d("SELECT progress FROM WorkProgress WHERE work_spec_id=:workSpecId")
    @l1b
    b getProgressForWorkSpecId(@kya String workSpecId);

    @e3d("SELECT progress FROM WorkProgress WHERE work_spec_id IN (:workSpecIds)")
    @kya
    List<b> getProgressForWorkSpecIds(@kya List<String> workSpecIds);

    @wr7(onConflict = 1)
    void insert(@kya hxh progress);
}
