package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class v6c {
    public boolean a = false;
    public final Set<b> b = new c70();
    public final Map<String, ey9> c = new HashMap();
    public final Comparator<awb<String, Float>> d = new a();

    public class a implements Comparator<awb<String, Float>> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(awb<String, Float> awbVar, awb<String, Float> awbVar2) {
            float fFloatValue = awbVar.b.floatValue();
            float fFloatValue2 = awbVar2.b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public interface b {
        void onFrameRendered(float f);
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void addFrameListener(b bVar) {
        this.b.add(bVar);
    }

    public void clearRenderTimes() {
        this.c.clear();
    }

    public List<awb<String, Float>> getSortedRenderTimes() {
        if (!this.a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.c.size());
        for (Map.Entry<String, ey9> entry : this.c.entrySet()) {
            arrayList.add(new awb(entry.getKey(), Float.valueOf(entry.getValue().getMean())));
        }
        Collections.sort(arrayList, this.d);
        return arrayList;
    }

    public void logRenderTimes() {
        if (this.a) {
            List<awb<String, Float>> sortedRenderTimes = getSortedRenderTimes();
            for (int i = 0; i < sortedRenderTimes.size(); i++) {
                awb<String, Float> awbVar = sortedRenderTimes.get(i);
                String.format("\t\t%30s:%.2f", awbVar.a, awbVar.b);
            }
        }
    }

    public void recordRenderTime(String str, float f) {
        if (this.a) {
            ey9 ey9Var = this.c.get(str);
            if (ey9Var == null) {
                ey9Var = new ey9();
                this.c.put(str, ey9Var);
            }
            ey9Var.add(f);
            if (str.equals("__container")) {
                Iterator<b> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().onFrameRendered(f);
                }
            }
        }
    }

    public void removeFrameListener(b bVar) {
        this.b.remove(bVar);
    }
}
