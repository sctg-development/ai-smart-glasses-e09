package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class wxe<T> extends oxe<Boolean> {
    public final n2f<T> a;
    public final Object b;
    public final hz0<Object, Object> c;

    public final class a implements l1f<T> {
        public final l1f<? super Boolean> a;

        public a(l1f<? super Boolean> observer) {
            this.a = observer;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T v) {
            try {
                wxe wxeVar = wxe.this;
                this.a.onSuccess(Boolean.valueOf(wxeVar.c.test(v, wxeVar.b)));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public wxe(n2f<T> source, Object value, hz0<Object, Object> comparer) {
        this.a = source;
        this.b = value;
        this.c = comparer;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super Boolean> observer) {
        this.a.subscribe(new a(observer));
    }
}
