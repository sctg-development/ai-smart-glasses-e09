package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public class tw4 extends tch {
    public List<Throwable> a = new ArrayList();

    public class a implements Callable<Object> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ oi9 c;

        public a(String str, Object obj, oi9 oi9Var) {
            this.a = str;
            this.b = obj;
            this.c = oi9Var;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            m80.assertThat(this.a, this.b, this.c);
            return this.b;
        }
    }

    @Override // defpackage.tch
    public void a() throws Exception {
        lna.assertEmpty(this.a);
    }

    public void addError(Throwable th) {
        this.a.add(th);
    }

    public <T> T checkSucceeds(Callable<T> callable) {
        try {
            return callable.call();
        } catch (Throwable th) {
            addError(th);
            return null;
        }
    }

    public <T> void checkThat(T t, oi9<T> oi9Var) {
        checkThat("", t, oi9Var);
    }

    public <T> void checkThat(String str, T t, oi9<T> oi9Var) {
        checkSucceeds(new a(str, t, oi9Var));
    }
}
