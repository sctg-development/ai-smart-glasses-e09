package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ip3 implements yj4 {
    public final Object a = new Object();

    @k07("lock")
    public h1a.f b;

    @k07("lock")
    public wj4 c;

    @l1b
    public hg3.a d;

    @l1b
    public String e;

    @l1b
    public ez8 f;

    private wj4 createManager(h1a.f fVar) {
        hg3.a userAgent = this.d;
        if (userAgent == null) {
            userAgent = new iq3.b().setUserAgent(this.e);
        }
        Uri uri = fVar.c;
        nb7 nb7Var = new nb7(uri == null ? null : uri.toString(), fVar.h, userAgent);
        i3h<Map.Entry<String, String>> it = fVar.e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            nb7Var.setKeyRequestProperty(next.getKey(), next.getValue());
        }
        ep3.b useDrmSessionsForClearContent = new ep3.b().setUuidAndExoMediaDrmProvider(fVar.a, ck6.k).setMultiSession(fVar.f).setPlayClearSamplesWithoutKeys(fVar.g).setUseDrmSessionsForClearContent(y08.toArray(fVar.j));
        ez8 ez8Var = this.f;
        if (ez8Var != null) {
            useDrmSessionsForClearContent.setLoadErrorHandlingPolicy(ez8Var);
        }
        ep3 ep3VarBuild = useDrmSessionsForClearContent.build(nb7Var);
        ep3VarBuild.setMode(0, fVar.getKeySetId());
        return ep3VarBuild;
    }

    @Override // defpackage.yj4
    public wj4 get(h1a h1aVar) {
        wj4 wj4Var;
        r80.checkNotNull(h1aVar.b);
        h1a.f fVar = h1aVar.b.c;
        if (fVar == null) {
            return wj4.a;
        }
        synchronized (this.a) {
            try {
                if (!fVar.equals(this.b)) {
                    this.b = fVar;
                    this.c = createManager(fVar);
                }
                wj4Var = (wj4) r80.checkNotNull(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return wj4Var;
    }

    public void setDrmHttpDataSourceFactory(@l1b hg3.a aVar) {
        this.d = aVar;
    }

    public void setDrmLoadErrorHandlingPolicy(ez8 ez8Var) {
        this.f = ez8Var;
    }

    @Deprecated
    public void setDrmUserAgent(@l1b String str) {
        this.e = str;
    }
}
