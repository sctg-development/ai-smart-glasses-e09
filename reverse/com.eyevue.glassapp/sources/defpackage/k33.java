package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class k33 {
    public final String a;
    public final mi5 b;

    public k33(String str, mi5 mi5Var) {
        this.a = str;
        this.b = mi5Var;
    }

    private File getMarkerFile() {
        return this.b.getCommonFile(this.a);
    }

    public boolean create() {
        try {
            return getMarkerFile().createNewFile();
        } catch (IOException e) {
            w59.getLogger().e("Error creating marker: " + this.a, e);
            return false;
        }
    }

    public boolean isPresent() {
        return getMarkerFile().exists();
    }

    public boolean remove() {
        return getMarkerFile().delete();
    }
}
