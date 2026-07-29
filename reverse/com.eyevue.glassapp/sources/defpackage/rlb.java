package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class rlb extends RuntimeException {
    private static final long serialVersionUID = -6298857009889503852L;

    public rlb(String message, @iya Throwable e) {
        super(message, e == null ? new NullPointerException() : e);
    }

    public rlb(@iya Throwable e) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + e, e);
    }
}
