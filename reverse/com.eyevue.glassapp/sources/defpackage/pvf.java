package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class pvf extends j0 {
    public final ovf a;
    public final List<CharSequence> b;
    public final List<rvf.a> c;
    public final List<String> d;
    public boolean e;

    public static class b extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            List separator;
            CharSequence line = c1cVar.getLine();
            CharSequence paragraphContent = ni9Var.getParagraphContent();
            if (paragraphContent != null && paragraphContent.toString().contains(if7.g) && !paragraphContent.toString().contains("\n") && (separator = pvf.parseSeparator(line.subSequence(c1cVar.getIndex(), line.length()))) != null && !separator.isEmpty()) {
                List listSplit = pvf.split(paragraphContent);
                if (separator.size() >= listSplit.size()) {
                    return x41.of(new pvf(separator, listSplit)).atIndex(c1cVar.getIndex()).replaceActiveBlockParser();
                }
            }
            return x41.none();
        }
    }

    private static rvf.a getAlignment(boolean z, boolean z2) {
        if (z && z2) {
            return rvf.a.CENTER;
        }
        if (z) {
            return rvf.a.LEFT;
        }
        if (z2) {
            return rvf.a.RIGHT;
        }
        return null;
    }

    private rvf parseCell(String str, int i, cq7 cq7Var) {
        rvf rvfVar = new rvf();
        if (i < this.c.size()) {
            rvfVar.setAlignment(this.c.get(i));
        }
        cq7Var.parse(str.trim(), rvfVar);
        return rvfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<rvf.a> parseSeparator(CharSequence charSequence) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt == '\t' || cCharAt == ' ') {
                i++;
            } else {
                boolean z3 = true;
                if (cCharAt == '-' || cCharAt == ':') {
                    if (i2 == 0 && !arrayList.isEmpty()) {
                        return null;
                    }
                    if (cCharAt == ':') {
                        i++;
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z4 = false;
                    while (i < charSequence.length() && charSequence.charAt(i) == '-') {
                        i++;
                        z4 = true;
                    }
                    if (!z4) {
                        return null;
                    }
                    if (i >= charSequence.length() || charSequence.charAt(i) != ':') {
                        z3 = false;
                    } else {
                        i++;
                    }
                    arrayList.add(getAlignment(z, z3));
                    i2 = 0;
                } else {
                    if (cCharAt != '|') {
                        return null;
                    }
                    i++;
                    i2++;
                    if (i2 > 1) {
                        return null;
                    }
                    z2 = true;
                }
            }
        }
        if (z2) {
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> split(CharSequence charSequence) {
        String strTrim = charSequence.toString().trim();
        if (strTrim.startsWith(if7.g)) {
            strTrim = strTrim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < strTrim.length()) {
            char cCharAt = strTrim.charAt(i);
            if (cCharAt == '\\') {
                int i2 = i + 1;
                if (i2 >= strTrim.length() || strTrim.charAt(i2) != '|') {
                    sb.append('\\');
                } else {
                    sb.append('|');
                    i = i2;
                }
            } else if (cCharAt != '|') {
                sb.append(cCharAt);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // defpackage.j0, defpackage.q41
    public void addLine(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean canHaveLazyContinuationLines() {
        return true;
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.j0, defpackage.q41
    public void parseInlines(cq7 cq7Var) {
        int size = this.d.size();
        ewf ewfVar = new ewf();
        this.a.appendChild(ewfVar);
        kwf kwfVar = new kwf();
        ewfVar.appendChild(kwfVar);
        for (int i = 0; i < size; i++) {
            rvf cell = parseCell(this.d.get(i), i, cq7Var);
            cell.setHeader(true);
            kwfVar.appendChild(cell);
        }
        Iterator<CharSequence> it = this.b.iterator();
        qvf qvfVar = null;
        while (it.hasNext()) {
            List<String> listSplit = split(it.next());
            kwf kwfVar2 = new kwf();
            int i2 = 0;
            while (i2 < size) {
                kwfVar2.appendChild(parseCell(i2 < listSplit.size() ? listSplit.get(i2) : "", i2, cq7Var));
                i2++;
            }
            if (qvfVar == null) {
                qvfVar = new qvf();
                this.a.appendChild(qvfVar);
            }
            qvfVar.appendChild(kwfVar2);
        }
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        return c1cVar.getLine().toString().contains(if7.g) ? h41.atIndex(c1cVar.getIndex()) : h41.none();
    }

    private pvf(List<rvf.a> list, List<String> list2) {
        this.a = new ovf();
        this.b = new ArrayList();
        this.e = true;
        this.c = list;
        this.d = list2;
    }
}
