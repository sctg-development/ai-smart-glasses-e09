package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gk2 implements jk2 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$processRegistrar$0(String str, oj2 oj2Var, wj2 wj2Var) {
        try {
            lo5.pushTrace(str);
            return oj2Var.getFactory().create(wj2Var);
        } finally {
            lo5.popTrace();
        }
    }

    @Override // defpackage.jk2
    public List<oj2<?>> processRegistrar(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final oj2<?> oj2VarWithFactory : componentRegistrar.getComponents()) {
            final String name = oj2VarWithFactory.getName();
            if (name != null) {
                oj2VarWithFactory = oj2VarWithFactory.withFactory(new dk2() { // from class: fk2
                    @Override // defpackage.dk2
                    public final Object create(wj2 wj2Var) {
                        return gk2.lambda$processRegistrar$0(name, oj2VarWithFactory, wj2Var);
                    }
                });
            }
            arrayList.add(oj2VarWithFactory);
        }
        return arrayList;
    }
}
