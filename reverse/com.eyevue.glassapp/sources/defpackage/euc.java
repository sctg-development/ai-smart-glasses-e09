package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class euc {
    public mpd a;

    public euc(List<he5> list) {
        this(new ie5(list).result());
    }

    public static euc testResult(Class<?> cls) {
        return testResult(hld.aClass(cls));
    }

    public int failureCount() {
        return this.a.getFailures().size();
    }

    public String toString() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new o5g(new PrintStream(byteArrayOutputStream)).testRunFinished(this.a);
        return byteArrayOutputStream.toString();
    }

    private euc(mpd mpdVar) {
        this.a = mpdVar;
    }

    public static euc testResult(hld hldVar) {
        return new euc(new p58().run(hldVar));
    }
}
