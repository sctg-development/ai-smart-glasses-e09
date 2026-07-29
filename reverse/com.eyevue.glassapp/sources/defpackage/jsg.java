package defpackage;

import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class jsg {
    public final String a;
    public final String b;
    public final StackTraceElement[] c;

    @l1b
    public final jsg d;

    private jsg(String str, String str2, StackTraceElement[] stackTraceElementArr, @l1b jsg jsgVar) {
        this.a = str;
        this.b = str2;
        this.c = stackTraceElementArr;
        this.d = jsgVar;
    }

    public static jsg makeTrimmedThrowableData(Throwable th, ldf ldfVar) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        jsg jsgVar = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            jsgVar = new jsg(th2.getLocalizedMessage(), th2.getClass().getName(), ldfVar.getTrimmedStackTrace(th2.getStackTrace()), jsgVar);
        }
        return jsgVar;
    }
}
