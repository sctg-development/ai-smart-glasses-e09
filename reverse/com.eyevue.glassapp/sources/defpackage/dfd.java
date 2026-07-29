package defpackage;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class dfd {
    public static final dfd b = new dfd();
    public HashMap<String, efd> a = new HashMap<>();

    public static dfd getInstance() {
        return b;
    }

    public String currentContent(String str) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            return efdVar.currentMotionScene();
        }
        return null;
    }

    public String currentLayoutInformation(String str) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            return efdVar.currentLayoutInformation();
        }
        return null;
    }

    public long getLastModified(String str) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            return efdVar.getLastModified();
        }
        return Long.MAX_VALUE;
    }

    public Set<String> getLayoutList() {
        return this.a.keySet();
    }

    public void register(String str, efd efdVar) {
        this.a.put(str, efdVar);
    }

    public void setDrawDebug(String str, int i) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            efdVar.setDrawDebug(i);
        }
    }

    public void setLayoutInformationMode(String str, int i) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            efdVar.setLayoutInformationMode(i);
        }
    }

    public void unregister(String str, efd efdVar) {
        this.a.remove(str);
    }

    public void updateContent(String str, String str2) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            efdVar.onNewMotionScene(str2);
        }
    }

    public void updateDimensions(String str, int i, int i2) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            efdVar.onDimensions(i, i2);
        }
    }

    public void updateProgress(String str, float f) {
        efd efdVar = this.a.get(str);
        if (efdVar != null) {
            efdVar.onProgress(f);
        }
    }
}
