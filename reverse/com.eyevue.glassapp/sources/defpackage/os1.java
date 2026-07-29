package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/5029")
@e9g
public abstract class os1 {

    public enum a {
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }

    public abstract void log(a aVar, String str);

    public abstract void log(a aVar, String str, Object... objArr);
}
