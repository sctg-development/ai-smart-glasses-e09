package defpackage;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes7.dex */
public class ndf implements xy3 {
    public final char a;
    public int b = 0;
    public LinkedList<xy3> c = new LinkedList<>();

    public ndf(char c) {
        this.a = c;
    }

    private xy3 findProcessor(int i) {
        for (xy3 xy3Var : this.c) {
            if (xy3Var.getMinLength() <= i) {
                return xy3Var;
            }
        }
        return this.c.getFirst();
    }

    public void a(xy3 xy3Var) {
        int minLength = xy3Var.getMinLength();
        ListIterator<xy3> listIterator = this.c.listIterator();
        while (listIterator.hasNext()) {
            int minLength2 = listIterator.next().getMinLength();
            if (minLength > minLength2) {
                listIterator.previous();
                listIterator.add(xy3Var);
                return;
            } else if (minLength == minLength2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + minLength);
            }
        }
        this.c.add(xy3Var);
        this.b = minLength;
    }

    @Override // defpackage.xy3
    public char getClosingCharacter() {
        return this.a;
    }

    @Override // defpackage.xy3
    public int getDelimiterUse(yy3 yy3Var, yy3 yy3Var2) {
        return findProcessor(yy3Var.length()).getDelimiterUse(yy3Var, yy3Var2);
    }

    @Override // defpackage.xy3
    public int getMinLength() {
        return this.b;
    }

    @Override // defpackage.xy3
    public char getOpeningCharacter() {
        return this.a;
    }

    @Override // defpackage.xy3
    public void process(y0g y0gVar, y0g y0gVar2, int i) {
        findProcessor(i).process(y0gVar, y0gVar2, i);
    }
}
