package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ie5 {
    public final List<he5> a;

    public ie5(List<he5> list) {
        this.a = list;
    }

    public mpd result() {
        mpd mpdVar = new mpd();
        qud qudVarCreateListener = mpdVar.createListener();
        Iterator<he5> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                qudVarCreateListener.testFailure(it.next());
            } catch (Exception unused) {
                throw new RuntimeException("I can't believe this happened");
            }
        }
        return mpdVar;
    }
}
