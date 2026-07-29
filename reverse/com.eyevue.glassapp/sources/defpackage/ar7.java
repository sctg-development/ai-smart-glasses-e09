package defpackage;

import androidx.work.b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ar7 {
    public static final String a = u59.tagWithPrefix("InputMerger");

    @fpd({fpd.a.LIBRARY_GROUP})
    public static ar7 fromClassName(String className) {
        try {
            return (ar7) Class.forName(className).newInstance();
        } catch (Exception e) {
            u59.get().error(a, "Trouble instantiating + " + className, e);
            return null;
        }
    }

    @kya
    public abstract b merge(@kya List<b> inputs);
}
