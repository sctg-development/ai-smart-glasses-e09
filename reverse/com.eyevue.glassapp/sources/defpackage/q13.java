package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class q13 {
    @fb8(name = "isSchedulerWorker")
    public static final boolean isSchedulerWorker(@dza Thread thread) {
        return thread instanceof p13.c;
    }

    @fb8(name = "mayNotBlock")
    public static final boolean mayNotBlock(@dza Thread thread) {
        return (thread instanceof p13.c) && ((p13.c) thread).c == p13.d.CPU_ACQUIRED;
    }
}
