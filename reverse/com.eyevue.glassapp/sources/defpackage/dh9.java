package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class dh9 implements ch9.a {
    public final Context a;
    public ch9.b d;
    public final List<lh9> b = new ArrayList(3);
    public TextView.BufferType c = TextView.BufferType.SPANNABLE;
    public boolean e = true;

    public dh9(@kya Context context) {
        this.a = context;
    }

    @kya
    private static List<lh9> preparePlugins(@kya List<lh9> list) {
        return new ffd(list).a();
    }

    @Override // ch9.a
    @kya
    public ch9.a bufferType(@kya TextView.BufferType bufferType) {
        this.c = bufferType;
        return this;
    }

    @Override // ch9.a
    @kya
    public ch9 build() {
        if (this.b.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<lh9> listPreparePlugins = preparePlugins(this.b);
        x0c.a aVar = new x0c.a();
        ph9.a aVarBuilderWithDefaults = ph9.builderWithDefaults(this.a);
        eh9.b bVar = new eh9.b();
        sh9.a aVar2 = new sh9.a();
        oh9.a aVar3 = new oh9.a();
        for (lh9 lh9Var : listPreparePlugins) {
            lh9Var.configureParser(aVar);
            lh9Var.configureTheme(aVarBuilderWithDefaults);
            lh9Var.configureConfiguration(bVar);
            lh9Var.configureVisitor(aVar2);
            lh9Var.configureSpansFactory(aVar3);
        }
        eh9 eh9VarBuild = bVar.build(aVarBuilderWithDefaults.build(), aVar3.build());
        return new kh9(this.c, this.d, aVar.build(), rh9.b(aVar2, eh9VarBuild), eh9VarBuild, Collections.unmodifiableList(listPreparePlugins), this.e);
    }

    @Override // ch9.a
    @kya
    public ch9.a fallbackToRawInputWhenEmpty(boolean z) {
        this.e = z;
        return this;
    }

    @Override // ch9.a
    @kya
    public ch9.a textSetter(@kya ch9.b bVar) {
        this.d = bVar;
        return this;
    }

    @Override // ch9.a
    @kya
    public ch9.a usePlugin(@kya lh9 lh9Var) {
        this.b.add(lh9Var);
        return this;
    }

    @Override // ch9.a
    @kya
    public ch9.a usePlugins(@kya Iterable<? extends lh9> iterable) {
        for (lh9 lh9Var : iterable) {
            lh9Var.getClass();
            this.b.add(lh9Var);
        }
        return this;
    }
}
