package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ev4
@fpd({fpd.a.LIBRARY_GROUP})
public class arc {

    @kya
    @jtc
    @fb2(name = "key")
    public String a;

    @l1b
    @fb2(name = "long_value")
    public Long b;

    public arc(@kya String key, boolean value) {
        this(key, value ? 1L : 0L);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof arc)) {
            return false;
        }
        arc arcVar = (arc) o;
        if (!this.a.equals(arcVar.a)) {
            return false;
        }
        Long l = this.b;
        Long l2 = arcVar.b;
        if (l != null) {
            return l.equals(l2);
        }
        return l2 == null;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public arc(@kya String key, long value) {
        this.a = key;
        this.b = Long.valueOf(value);
    }
}
