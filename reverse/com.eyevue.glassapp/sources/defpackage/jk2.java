package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface jk2 {
    public static final jk2 a = new jk2() { // from class: ik2
        @Override // defpackage.jk2
        public final List processRegistrar(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List<oj2<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
