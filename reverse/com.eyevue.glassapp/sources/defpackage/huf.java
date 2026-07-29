package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ev4(foreignKeys = {@ne6(childColumns = {"work_spec_id"}, entity = rxh.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@fpd({fpd.a.LIBRARY_GROUP})
public class huf {

    @kya
    @jtc
    @fb2(name = "work_spec_id")
    public final String a;

    @fb2(name = "system_id")
    public final int b;

    public huf(@kya String workSpecId, int systemId) {
        this.a = workSpecId;
        this.b = systemId;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof huf)) {
            return false;
        }
        huf hufVar = (huf) o;
        if (this.b != hufVar.b) {
            return false;
        }
        return this.a.equals(hufVar.a);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }
}
