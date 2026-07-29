package defpackage;

import io.noties.markwon.core.spans.LinkSpan;

/* JADX INFO: loaded from: classes6.dex */
public class ou8 implements caf {
    @Override // defpackage.caf
    @l1b
    public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar) {
        return new LinkSpan(eh9Var.theme(), i03.e.require(jjdVar), eh9Var.linkResolver());
    }
}
