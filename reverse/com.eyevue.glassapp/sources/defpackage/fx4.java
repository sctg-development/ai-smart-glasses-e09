package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ma4("Use Escapers.nullEscaper() or another methods from the *Escapers classes")
@op4
public abstract class fx4 {
    public final bn6<String, String> a = new bn6() { // from class: ex4
        @Override // defpackage.bn6
        public final Object apply(Object obj) {
            return this.a.escape((String) obj);
        }
    };

    public final bn6<String, String> asFunction() {
        return this.a;
    }

    public abstract String escape(String string);
}
