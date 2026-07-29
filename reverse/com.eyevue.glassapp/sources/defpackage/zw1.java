package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zw1 extends gke {
    public final List<gke> a;

    private zw1(gke... gkeVarArr) {
        for (gke gkeVar : gkeVarArr) {
            gkeVar.getClass();
        }
        this.a = Collections.unmodifiableList(new ArrayList(Arrays.asList(gkeVarArr)));
    }

    public static gke create(gke... gkeVarArr) {
        if (gkeVarArr.length != 0) {
            return new zw1(gkeVarArr);
        }
        throw new IllegalArgumentException("At least one credential is required");
    }

    public List<gke> getCredentialsList() {
        return this.a;
    }
}
