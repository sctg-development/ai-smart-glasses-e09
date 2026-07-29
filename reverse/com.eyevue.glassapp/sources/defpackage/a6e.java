package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public interface a6e {
    public static final int h0 = 50;
    public static final int i0 = 200;

    void cancel(@kya String workSpecId);

    boolean hasLimitedSchedulingSlots();

    void schedule(@kya rxh... workSpecs);
}
