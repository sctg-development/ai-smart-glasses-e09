package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface gn {

    public interface a {
        fn getAllocation();

        @l1b
        a next();
    }

    fn allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(fn fnVar);

    void release(a aVar);

    void trim();
}
