package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class y41 extends x41 {
    public final q41[] a;
    public int b = -1;
    public int c = -1;
    public boolean d = false;

    public y41(q41... q41VarArr) {
        this.a = q41VarArr;
    }

    @Override // defpackage.x41
    public x41 atColumn(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.x41
    public x41 atIndex(int i) {
        this.b = i;
        return this;
    }

    public q41[] getBlockParsers() {
        return this.a;
    }

    public int getNewColumn() {
        return this.c;
    }

    public int getNewIndex() {
        return this.b;
    }

    public boolean isReplaceActiveBlockParser() {
        return this.d;
    }

    @Override // defpackage.x41
    public x41 replaceActiveBlockParser() {
        this.d = true;
        return this;
    }
}
