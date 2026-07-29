package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class kh9 extends ch9 {
    public final TextView.BufferType a;
    public final x0c b;
    public final rh9 c;
    public final eh9 d;
    public final List<lh9> e;

    @l1b
    public final ch9.b f;
    public final boolean g;

    public class a implements Runnable {
        public final /* synthetic */ TextView a;

        public a(TextView textView) {
            this.a = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = kh9.this.e.iterator();
            while (it.hasNext()) {
                ((lh9) it.next()).afterSetText(this.a);
            }
        }
    }

    public kh9(@kya TextView.BufferType bufferType, @l1b ch9.b bVar, @kya x0c x0cVar, @kya rh9 rh9Var, @kya eh9 eh9Var, @kya List<lh9> list, boolean z) {
        this.a = bufferType;
        this.f = bVar;
        this.b = x0cVar;
        this.c = rh9Var;
        this.d = eh9Var;
        this.e = list;
        this.g = z;
    }

    @Override // defpackage.ch9
    @kya
    public eh9 configuration() {
        return this.d;
    }

    @Override // defpackage.ch9
    @l1b
    public <P extends lh9> P getPlugin(@kya Class<P> cls) {
        P p = null;
        for (lh9 lh9Var : this.e) {
            if (cls.isAssignableFrom(lh9Var.getClass())) {
                p = (P) lh9Var;
            }
        }
        return p;
    }

    @Override // defpackage.ch9
    @kya
    public List<? extends lh9> getPlugins() {
        return Collections.unmodifiableList(this.e);
    }

    @Override // defpackage.ch9
    public boolean hasPlugin(@kya Class<? extends lh9> cls) {
        return getPlugin(cls) != null;
    }

    @Override // defpackage.ch9
    @kya
    public jxa parse(@kya String str) {
        Iterator<lh9> it = this.e.iterator();
        while (it.hasNext()) {
            str = it.next().processMarkdown(str);
        }
        return this.b.parse(str);
    }

    @Override // defpackage.ch9
    @kya
    public Spanned render(@kya jxa jxaVar) {
        Iterator<lh9> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().beforeRender(jxaVar);
        }
        qh9 qh9VarA = this.c.a();
        jxaVar.accept(qh9VarA);
        Iterator<lh9> it2 = this.e.iterator();
        while (it2.hasNext()) {
            it2.next().afterRender(jxaVar, qh9VarA);
        }
        return qh9VarA.builder().spannableStringBuilder();
    }

    @Override // defpackage.ch9
    @kya
    public <P extends lh9> P requirePlugin(@kya Class<P> cls) {
        P p = (P) getPlugin(cls);
        if (p != null) {
            return p;
        }
        throw new IllegalStateException(String.format(Locale.US, "Requested plugin `%s` is not registered with this Markwon instance", cls.getName()));
    }

    @Override // defpackage.ch9
    public void setMarkdown(@kya TextView textView, @kya String str) {
        setParsedMarkdown(textView, toMarkdown(str));
    }

    @Override // defpackage.ch9
    public void setParsedMarkdown(@kya TextView textView, @kya Spanned spanned) {
        Iterator<lh9> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().beforeSetText(textView, spanned);
        }
        ch9.b bVar = this.f;
        if (bVar != null) {
            bVar.setText(textView, spanned, this.a, new a(textView));
            return;
        }
        textView.setText(spanned, this.a);
        Iterator<lh9> it2 = this.e.iterator();
        while (it2.hasNext()) {
            it2.next().afterSetText(textView);
        }
    }

    @Override // defpackage.ch9
    @kya
    public Spanned toMarkdown(@kya String str) {
        Spanned spannedRender = render(parse(str));
        return (TextUtils.isEmpty(spannedRender) && this.g && !TextUtils.isEmpty(str)) ? new SpannableStringBuilder(str) : spannedRender;
    }
}
