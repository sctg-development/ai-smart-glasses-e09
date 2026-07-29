package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class slb extends RuntimeException {
    private static final long serialVersionUID = -6298857009889503852L;

    public slb(String str, @hya Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public slb(@hya Throwable th) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th);
    }
}
