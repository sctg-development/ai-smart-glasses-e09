package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface gpa extends u89, jqa<Long> {

    public static final class a {
        @ok0(preferredPropertyName = "longValue")
        @dza
        @Deprecated
        public static Long getValue(@dza gpa gpaVar) {
            return Long.valueOf(gpa.access$getValue$jd(gpaVar));
        }

        @ok0(preferredPropertyName = "longValue")
        @Deprecated
        public static void setValue(@dza gpa gpaVar, long j) {
            gpa.super.setValue(j);
        }
    }

    static /* synthetic */ long access$getValue$jd(gpa gpaVar) {
        return super.getValue().longValue();
    }

    @Override // defpackage.u89
    long getLongValue();

    void setLongValue(long j);

    @Override // defpackage.jqa
    /* bridge */ /* synthetic */ default void setValue(Long l) {
        setValue(l.longValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.u89, defpackage.bff
    @ok0(preferredPropertyName = "longValue")
    @dza
    default Long getValue() {
        return Long.valueOf(getLongValue());
    }

    @ok0(preferredPropertyName = "longValue")
    default void setValue(long j) {
        setLongValue(j);
    }
}
