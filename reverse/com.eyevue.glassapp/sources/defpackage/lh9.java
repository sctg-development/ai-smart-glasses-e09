package defpackage;

import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public interface lh9 {

    public interface a<P extends lh9> {
        void apply(@kya P p);
    }

    public interface b {
        @kya
        <P extends lh9> P require(@kya Class<P> cls);

        <P extends lh9> void require(@kya Class<P> cls, @kya a<? super P> aVar);
    }

    void afterRender(@kya jxa jxaVar, @kya qh9 qh9Var);

    void afterSetText(@kya TextView textView);

    void beforeRender(@kya jxa jxaVar);

    void beforeSetText(@kya TextView textView, @kya Spanned spanned);

    void configure(@kya b bVar);

    void configureConfiguration(@kya eh9.b bVar);

    void configureParser(@kya x0c.a aVar);

    void configureSpansFactory(@kya nh9.a aVar);

    void configureTheme(@kya ph9.a aVar);

    void configureVisitor(@kya qh9.b bVar);

    @kya
    String processMarkdown(@kya String str);
}
