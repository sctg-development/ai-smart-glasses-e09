package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import defpackage.ayh;
import defpackage.fpd;
import defpackage.kya;
import defpackage.qwh;
import defpackage.rxh;
import defpackage.u59;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class b {
    public static final String e = u59.tagWithPrefix("ConstraintsCmdHandler");
    public final Context a;
    public final int b;
    public final d c;
    public final qwh d;

    public b(@kya Context context, int startId, @kya d dispatcher) {
        this.a = context;
        this.b = startId;
        this.c = dispatcher;
        this.d = new qwh(context, dispatcher.c(), null);
    }

    @ayh
    public void a() {
        List<rxh> scheduledWork = this.c.d().getWorkDatabase().workSpecDao().getScheduledWork();
        ConstraintProxy.a(this.a, scheduledWork);
        this.d.replace(scheduledWork);
        ArrayList arrayList = new ArrayList(scheduledWork.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (rxh rxhVar : scheduledWork) {
            String str = rxhVar.a;
            if (jCurrentTimeMillis >= rxhVar.calculateNextRunTime() && (!rxhVar.hasConstraints() || this.d.areAllConstraintsMet(str))) {
                arrayList.add(rxhVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((rxh) it.next()).a;
            Intent intentB = a.b(this.a, str2);
            u59.get().debug(e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            d dVar = this.c;
            dVar.g(new d.b(dVar, intentB, this.b));
        }
        this.d.reset();
    }
}
