package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes6.dex */
public abstract class al4 {

    public class a implements InvocationHandler {
        public final /* synthetic */ b a;
        public final /* synthetic */ StringBuilder b;
        public final /* synthetic */ c c;

        public a(b bVar, StringBuilder sb, c cVar) {
            this.a = bVar;
            this.b = sb;
            this.c = cVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            jxa jxaVar = (jxa) objArr[0];
            this.a.a(this.b);
            this.b.append(this.c.process(jxaVar));
            if (jxaVar.getFirstChild() == null) {
                this.b.append("\n");
                return null;
            }
            this.b.append(" [\n");
            this.a.c();
            al4.visitChildren((pkh) obj, jxaVar);
            this.a.b();
            this.a.a(this.b);
            this.b.append("]\n");
            return null;
        }
    }

    public static class b {
        public int a;

        private b() {
        }

        public void a(@kya StringBuilder sb) {
            for (int i = 0; i < this.a; i++) {
                sb.append(' ');
                sb.append(' ');
            }
        }

        public void b() {
            this.a--;
        }

        public void c() {
            this.a++;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public interface c {
        @kya
        String process(@kya jxa jxaVar);
    }

    public static class d implements c {
        private d() {
        }

        @Override // al4.c
        @kya
        public String process(@kya jxa jxaVar) {
            return jxaVar.toString();
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    private al4() {
    }

    @vv1
    @kya
    public static String dump(@kya jxa jxaVar) {
        return dump(jxaVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void visitChildren(@kya pkh pkhVar, @kya jxa jxaVar) {
        jxa firstChild = jxaVar.getFirstChild();
        while (firstChild != null) {
            jxa next = firstChild.getNext();
            firstChild.accept(pkhVar);
            firstChild = next;
        }
    }

    @vv1
    @kya
    public static String dump(@kya jxa jxaVar, @l1b c cVar) {
        a aVar = null;
        if (cVar == null) {
            cVar = new d(aVar);
        }
        b bVar = new b(aVar);
        StringBuilder sb = new StringBuilder();
        jxaVar.accept((pkh) Proxy.newProxyInstance(pkh.class.getClassLoader(), new Class[]{pkh.class}, new a(bVar, sb, cVar)));
        return sb.toString();
    }
}
