package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class bfa implements ldf {
    public final int a;
    public final ldf[] b;
    public final cfa c;

    public bfa(int i, ldf... ldfVarArr) {
        this.a = i;
        this.b = ldfVarArr;
        this.c = new cfa(i);
    }

    @Override // defpackage.ldf
    public StackTraceElement[] getTrimmedStackTrace(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] trimmedStackTrace = stackTraceElementArr;
        for (ldf ldfVar : this.b) {
            if (trimmedStackTrace.length <= this.a) {
                break;
            }
            trimmedStackTrace = ldfVar.getTrimmedStackTrace(stackTraceElementArr);
        }
        return trimmedStackTrace.length > this.a ? this.c.getTrimmedStackTrace(trimmedStackTrace) : trimmedStackTrace;
    }
}
