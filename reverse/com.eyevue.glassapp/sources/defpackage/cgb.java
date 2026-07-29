package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class cgb {
    public static final wfb<?, ?> a = new a();

    public class a implements wfb<Object, Object> {
        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply, reason: merged with bridge method [inline-methods] */
        public deb<Object> apply2(c4b<Object> c4bVar) {
            return c4bVar;
        }
    }

    private cgb() {
    }

    public static <T> wfb<T, T> identityTransformer() {
        return (wfb<T, T>) a;
    }

    public static <T> c4b<T> justOnNext(T t) {
        return c4b.never().startWithItem(t);
    }
}
