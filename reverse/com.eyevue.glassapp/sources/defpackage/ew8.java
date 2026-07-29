package defpackage;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class ew8 extends swf {
    private static int currentBulletListLevel(@kya w97.a aVar) {
        int i = 0;
        while (true) {
            aVar = aVar.parent();
            if (aVar == null) {
                return i;
            }
            if ("ul".equals(aVar.name()) || "ol".equals(aVar.name())) {
                i++;
            }
        }
    }

    @Override // defpackage.swf
    public void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var) {
        if (w97Var.isBlock()) {
            w97.a asBlock = w97Var.getAsBlock();
            boolean zEquals = "ol".equals(asBlock.name());
            boolean zEquals2 = "ul".equals(asBlock.name());
            if (zEquals || zEquals2) {
                eh9 eh9VarConfiguration = qh9Var.configuration();
                jjd jjdVarRenderProps = qh9Var.renderProps();
                caf cafVar = eh9VarConfiguration.spansFactory().get(hw8.class);
                int iCurrentBulletListLevel = currentBulletListLevel(asBlock);
                int i = 1;
                for (w97.a aVar : asBlock.children()) {
                    swf.a(qh9Var, hh9Var, aVar);
                    if (cafVar != null && gh9.k.equals(aVar.name())) {
                        if (zEquals) {
                            i03.a.set(jjdVarRenderProps, i03.a.ORDERED);
                            i03.c.set(jjdVarRenderProps, Integer.valueOf(i));
                            i++;
                        } else {
                            i03.a.set(jjdVarRenderProps, i03.a.BULLET);
                            i03.b.set(jjdVarRenderProps, Integer.valueOf(iCurrentBulletListLevel));
                        }
                        jaf.setSpans(qh9Var.builder(), cafVar.getSpans(eh9VarConfiguration, jjdVarRenderProps), aVar.start(), aVar.end());
                    }
                }
            }
        }
    }

    @Override // defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Arrays.asList("ol", "ul");
    }
}
