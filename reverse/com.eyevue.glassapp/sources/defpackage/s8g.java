package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class s8g implements y03.c<q8g<?>> {

    @dza
    public final ThreadLocal<?> a;

    public s8g(@dza ThreadLocal<?> threadLocal) {
        this.a = threadLocal;
    }

    private final ThreadLocal<?> component1() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ s8g copy$default(s8g s8gVar, ThreadLocal threadLocal, int i, Object obj) {
        if ((i & 1) != 0) {
            threadLocal = s8gVar.a;
        }
        return s8gVar.copy(threadLocal);
    }

    @dza
    public final s8g copy(@dza ThreadLocal<?> threadLocal) {
        return new s8g(threadLocal);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s8g) && t08.areEqual(this.a, ((s8g) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.a + ')';
    }
}
