package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ev4(foreignKeys = {@ne6(childColumns = {"work_spec_id"}, entity = rxh.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@en7({"work_spec_id"})}, primaryKeys = {"tag", "work_spec_id"})
@fpd({fpd.a.LIBRARY_GROUP})
public class uxh {

    @kya
    @fb2(name = "tag")
    public final String a;

    @kya
    @fb2(name = "work_spec_id")
    public final String b;

    public uxh(@kya String tag, @kya String workSpecId) {
        this.a = tag;
        this.b = workSpecId;
    }
}
