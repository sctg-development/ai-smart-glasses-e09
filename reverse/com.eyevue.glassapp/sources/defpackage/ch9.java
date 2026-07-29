package defpackage;

import android.content.Context;
import android.text.Spanned;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ch9 {

    public interface a {
        @kya
        a bufferType(@kya TextView.BufferType bufferType);

        @kya
        ch9 build();

        @kya
        a fallbackToRawInputWhenEmpty(boolean z);

        @kya
        a textSetter(@kya b bVar);

        @kya
        a usePlugin(@kya lh9 lh9Var);

        @kya
        a usePlugins(@kya Iterable<? extends lh9> iterable);
    }

    public interface b {
        void setText(@kya TextView textView, @kya Spanned spanned, @kya TextView.BufferType bufferType, @kya Runnable runnable);
    }

    @kya
    public static a builder(@kya Context context) {
        return new dh9(context).usePlugin(h03.create());
    }

    @kya
    public static a builderNoCore(@kya Context context) {
        return new dh9(context);
    }

    @kya
    public static ch9 create(@kya Context context) {
        return builder(context).usePlugin(h03.create()).build();
    }

    @kya
    public abstract eh9 configuration();

    @l1b
    public abstract <P extends lh9> P getPlugin(@kya Class<P> cls);

    @kya
    public abstract List<? extends lh9> getPlugins();

    public abstract boolean hasPlugin(@kya Class<? extends lh9> cls);

    @kya
    public abstract jxa parse(@kya String str);

    @kya
    public abstract Spanned render(@kya jxa jxaVar);

    @kya
    public abstract <P extends lh9> P requirePlugin(@kya Class<P> cls);

    public abstract void setMarkdown(@kya TextView textView, @kya String str);

    public abstract void setParsedMarkdown(@kya TextView textView, @kya Spanned spanned);

    @kya
    public abstract Spanned toMarkdown(@kya String str);
}
