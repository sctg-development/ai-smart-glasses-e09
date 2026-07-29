package defpackage;

import androidx.work.b;

/* JADX INFO: loaded from: classes3.dex */
@ev4(foreignKeys = {@ne6(childColumns = {"work_spec_id"}, entity = rxh.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@fpd({fpd.a.LIBRARY_GROUP})
public class hxh {

    @kya
    @jtc
    @fb2(name = "work_spec_id")
    public final String a;

    @kya
    @fb2(name = "progress")
    public final b b;

    public hxh(@kya String workSpecId, @kya b progress) {
        this.a = workSpecId;
        this.b = progress;
    }
}
