package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class fh9 {

    public interface a<T> {
        void apply(@kya List<T> list);
    }

    public abstract void flushBlockTags(int i, @kya a<w97.a> aVar);

    public abstract void flushInlineTags(int i, @kya a<w97.b> aVar);

    public abstract <T extends Appendable & CharSequence> void processFragment(@kya T t, @kya String str);

    public abstract void reset();
}
