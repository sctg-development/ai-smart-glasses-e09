package defpackage;

import android.content.Context;
import androidx.work.impl.background.systemalarm.a;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ytf implements a6e {
    public static final String b = u59.tagWithPrefix("SystemAlarmScheduler");
    public final Context a;

    public ytf(@kya Context context) {
        this.a = context.getApplicationContext();
    }

    private void scheduleWorkSpec(@kya rxh workSpec) {
        u59.get().debug(b, String.format("Scheduling work with workSpecId %s", workSpec.a), new Throwable[0]);
        this.a.startService(a.e(this.a, workSpec.a));
    }

    @Override // defpackage.a6e
    public void cancel(@kya String workSpecId) {
        this.a.startService(a.f(this.a, workSpecId));
    }

    @Override // defpackage.a6e
    public boolean hasLimitedSchedulingSlots() {
        return true;
    }

    @Override // defpackage.a6e
    public void schedule(@kya rxh... workSpecs) {
        for (rxh rxhVar : workSpecs) {
            scheduleWorkSpec(rxhVar);
        }
    }
}
