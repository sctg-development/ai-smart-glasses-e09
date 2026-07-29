package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class rvc {
    public final List<pvc> a;
    public final Map<String, pvc> b;

    public static class b {
        public static final rvc a = new rvc();

        private b() {
        }
    }

    public static rvc getManager() {
        return b.a;
    }

    public Object createFrom(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra(k28.d);
        Bundle bundleExtra = intent.getBundleExtra(k28.e);
        if (stringExtra != null && stringExtra.length() != 0 && bundleExtra != null) {
            if (!this.b.containsKey(stringExtra)) {
                try {
                    this.b.put(stringExtra, (pvc) Class.forName(stringExtra).newInstance());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            pvc pvcVar = this.b.get(stringExtra);
            if (pvcVar == null) {
                return null;
            }
            try {
                return pvcVar.createFromBundle(bundleExtra);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public boolean writeTo(Intent intent, Object obj) {
        boolean z = false;
        if (intent == null || obj == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        j28 j28Var = (j28) obj.getClass().getAnnotation(j28.class);
        if (j28Var != null) {
            Class<? extends pvc> clsProcessor = j28Var.processor();
            String name = clsProcessor.getName();
            if (!this.b.containsKey(name)) {
                try {
                    this.b.put(name, clsProcessor.newInstance());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            pvc pvcVar = this.b.get(name);
            if (pvcVar != null) {
                try {
                    if (pvcVar.writeToBundle(bundle, obj)) {
                        intent.putExtra(k28.d, pvcVar.getClass().getName());
                        intent.putExtra(k28.e, bundle);
                        z = true;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (z) {
                return true;
            }
        }
        for (pvc pvcVar2 : this.a) {
            try {
                if (pvcVar2.writeToBundle(bundle, obj)) {
                    intent.putExtra(k28.d, pvcVar2.getClass().getName());
                    intent.putExtra(k28.e, bundle);
                    return true;
                }
                continue;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return z;
    }

    private rvc() {
        LinkedList<pvc> linkedList = new LinkedList(Arrays.asList(new skf(), new iu7(), new e91(), new md4(), new gt5(), new i89(), new cie(), new c0c()));
        this.a = linkedList;
        this.b = new HashMap();
        for (pvc pvcVar : linkedList) {
            this.b.put(pvcVar.getClass().getName(), pvcVar);
        }
    }
}
