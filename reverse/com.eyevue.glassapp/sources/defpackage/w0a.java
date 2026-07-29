package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class w0a extends IOException {
    public final qg3 a;
    public final Uri b;
    public final Map<String, List<String>> c;
    public final long d;

    public w0a(qg3 qg3Var, Uri uri, Map<String, List<String>> map, long j, Throwable th) {
        super(th);
        this.a = qg3Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
