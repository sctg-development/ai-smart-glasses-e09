package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k05 extends g13 implements Closeable, AutoCloseable {

    @dza
    public static final a c = new a(null);

    @l65
    public static final class a extends y0<g13, k05> {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k05 _init_$lambda$0(y03.b bVar) {
            if (bVar instanceof k05) {
                return (k05) bVar;
            }
            return null;
        }

        private a() {
            super(g13.b, new gm6() { // from class: j05
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return k05.a._init_$lambda$0((y03.b) obj);
                }
            });
        }
    }

    public abstract void close();

    @dza
    public abstract Executor getExecutor();
}
