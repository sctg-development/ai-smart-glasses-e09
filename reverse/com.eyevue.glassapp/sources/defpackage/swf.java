package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public abstract class swf {
    public static void a(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97.a aVar) {
        for (w97.a aVar2 : aVar.children()) {
            if (aVar2.isClosed()) {
                swf swfVarTagHandler = hh9Var.tagHandler(aVar2.name());
                if (swfVarTagHandler != null) {
                    swfVarTagHandler.handle(qh9Var, hh9Var, aVar2);
                } else {
                    a(qh9Var, hh9Var, aVar2);
                }
            }
        }
    }

    public abstract void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var);

    @kya
    public abstract Collection<String> supportedTags();
}
