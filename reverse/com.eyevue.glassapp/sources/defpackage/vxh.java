package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
public interface vxh {
    @e3d("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=:id")
    List<String> getTagsForWorkSpecId(String id);

    @e3d("SELECT work_spec_id FROM worktag WHERE tag=:tag")
    List<String> getWorkSpecIdsWithTag(String tag);

    @wr7(onConflict = 5)
    void insert(uxh workTag);
}
