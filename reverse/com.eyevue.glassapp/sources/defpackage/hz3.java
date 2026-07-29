package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ev4(foreignKeys = {@ne6(childColumns = {"work_spec_id"}, entity = rxh.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"}), @ne6(childColumns = {"prerequisite_id"}, entity = rxh.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@en7({"work_spec_id"}), @en7({"prerequisite_id"})}, primaryKeys = {"work_spec_id", "prerequisite_id"})
@fpd({fpd.a.LIBRARY_GROUP})
public class hz3 {

    @kya
    @fb2(name = "work_spec_id")
    public final String a;

    @kya
    @fb2(name = "prerequisite_id")
    public final String b;

    public hz3(@kya String workSpecId, @kya String prerequisiteId) {
        this.a = workSpecId;
        this.b = prerequisiteId;
    }
}
