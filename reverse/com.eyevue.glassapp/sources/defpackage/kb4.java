package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class kb4 implements c1c {
    public static final Set<Class<? extends f41>> p = new LinkedHashSet(Arrays.asList(s41.class, f67.class, ff5.class, l97.class, p7g.class, iv8.class, an7.class));
    public static final Map<Class<? extends f41>, r41> q;
    public CharSequence a;
    public boolean d;
    public boolean h;
    public final List<r41> i;
    public final fq7 j;
    public final List<xy3> k;
    public final ta4 l;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final Map<String, ju8> m = new LinkedHashMap();
    public List<q41> n = new ArrayList();
    public Set<q41> o = new LinkedHashSet();

    public static class a implements ni9 {
        public final q41 a;

        public a(q41 q41Var) {
            this.a = q41Var;
        }

        @Override // defpackage.ni9
        public q41 getMatchedBlockParser() {
            return this.a;
        }

        @Override // defpackage.ni9
        public CharSequence getParagraphContent() {
            q41 q41Var = this.a;
            if (!(q41Var instanceof qwb)) {
                return null;
            }
            CharSequence contentString = ((qwb) q41Var).getContentString();
            if (contentString.length() == 0) {
                return null;
            }
            return contentString;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(s41.class, new t41.a());
        map.put(f67.class, new h67.a());
        map.put(ff5.class, new gf5.a());
        map.put(l97.class, new m97.b());
        map.put(p7g.class, new q7g.a());
        map.put(iv8.class, new jv8.a());
        map.put(an7.class, new bn7.a());
        q = Collections.unmodifiableMap(map);
    }

    public kb4(List<r41> list, fq7 fq7Var, List<xy3> list2) {
        this.i = list;
        this.j = fq7Var;
        this.k = list2;
        ta4 ta4Var = new ta4();
        this.l = ta4Var;
        activateBlockParser(ta4Var);
    }

    private void activateBlockParser(q41 q41Var) {
        this.n.add(q41Var);
        this.o.add(q41Var);
    }

    private <T extends q41> T addChild(T t) {
        while (!getActiveBlockParser().canContain(t.getBlock())) {
            finalize(getActiveBlockParser());
        }
        getActiveBlockParser().getBlock().appendChild(t.getBlock());
        activateBlockParser(t);
        return t;
    }

    private void addDefinitionsFrom(qwb qwbVar) {
        for (ju8 ju8Var : qwbVar.getDefinitions()) {
            qwbVar.getBlock().insertBefore(ju8Var);
            String label = ju8Var.getLabel();
            if (!this.m.containsKey(label)) {
                this.m.put(label, ju8Var);
            }
        }
    }

    private void addLine() {
        CharSequence charSequenceSubSequence;
        if (this.d) {
            int i = this.b + 1;
            CharSequence charSequence = this.a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i, charSequence.length());
            int iColumnsToNextTabStop = e1c.columnsToNextTabStop(this.c);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iColumnsToNextTabStop);
            for (int i2 = 0; i2 < iColumnsToNextTabStop; i2++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.a;
            charSequenceSubSequence = charSequence2.subSequence(this.b, charSequence2.length());
        }
        getActiveBlockParser().addLine(charSequenceSubSequence);
    }

    private void advance() {
        if (this.a.charAt(this.b) != '\t') {
            this.b++;
            this.c++;
        } else {
            this.b++;
            int i = this.c;
            this.c = i + e1c.columnsToNextTabStop(i);
        }
    }

    public static List<r41> calculateBlockParserFactories(List<r41> list, Set<Class<? extends f41>> set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator<Class<? extends f41>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(q.get(it.next()));
        }
        return arrayList;
    }

    private void deactivateBlockParser() {
        List<q41> list = this.n;
        list.remove(list.size() - 1);
    }

    private void finalize(q41 q41Var) {
        if (getActiveBlockParser() == q41Var) {
            deactivateBlockParser();
        }
        if (q41Var instanceof qwb) {
            addDefinitionsFrom((qwb) q41Var);
        }
        q41Var.closeBlock();
    }

    private ra4 finalizeAndProcess() {
        finalizeBlocks(this.n);
        processInlines();
        return this.l.getBlock();
    }

    private void finalizeBlocks(List<q41> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            finalize(list.get(size));
        }
    }

    private y41 findBlockStart(q41 q41Var) {
        a aVar = new a(q41Var);
        Iterator<r41> it = this.i.iterator();
        while (it.hasNext()) {
            x41 x41VarTryStart = it.next().tryStart(this, aVar);
            if (x41VarTryStart instanceof y41) {
                return (y41) x41VarTryStart;
            }
        }
        return null;
    }

    private void findNextNonSpace() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (i < length) {
            char cCharAt = this.a.charAt(i);
            if (cCharAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (cCharAt != ' ') {
                this.h = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    public static Set<Class<? extends f41>> getDefaultBlockParserTypes() {
        return p;
    }

    private void incorporateLine(CharSequence charSequence) {
        this.a = e1c.prepareLine(charSequence);
        this.b = 0;
        this.c = 0;
        this.d = false;
        List<q41> list = this.n;
        int i = 1;
        for (q41 q41Var : list.subList(1, list.size())) {
            findNextNonSpace();
            h41 h41VarTryContinue = q41Var.tryContinue(this);
            if (!(h41VarTryContinue instanceof i41)) {
                break;
            }
            i41 i41Var = (i41) h41VarTryContinue;
            if (i41Var.isFinalize()) {
                finalize(q41Var);
                return;
            }
            if (i41Var.getNewIndex() != -1) {
                setNewIndex(i41Var.getNewIndex());
            } else if (i41Var.getNewColumn() != -1) {
                setNewColumn(i41Var.getNewColumn());
            }
            i++;
        }
        List<q41> list2 = this.n;
        ArrayList arrayList = new ArrayList(list2.subList(i, list2.size()));
        q41 q41Var2 = this.n.get(i - 1);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zIsContainer = (q41Var2.getBlock() instanceof jwb) || q41Var2.isContainer();
        while (zIsContainer) {
            findNextNonSpace();
            if (isBlank() || (this.g < e1c.k && e1c.isLetter(this.a, this.e))) {
                setNewIndex(this.e);
                break;
            }
            y41 y41VarFindBlockStart = findBlockStart(q41Var2);
            if (y41VarFindBlockStart == null) {
                setNewIndex(this.e);
                break;
            }
            if (!zIsEmpty) {
                finalizeBlocks(arrayList);
                zIsEmpty = true;
            }
            if (y41VarFindBlockStart.getNewIndex() != -1) {
                setNewIndex(y41VarFindBlockStart.getNewIndex());
            } else if (y41VarFindBlockStart.getNewColumn() != -1) {
                setNewColumn(y41VarFindBlockStart.getNewColumn());
            }
            if (y41VarFindBlockStart.isReplaceActiveBlockParser()) {
                prepareActiveBlockParserForReplacement();
            }
            q41[] blockParsers = y41VarFindBlockStart.getBlockParsers();
            int length = blockParsers.length;
            int i2 = 0;
            while (i2 < length) {
                q41 q41Var3 = blockParsers[i2];
                q41 q41VarAddChild = addChild(q41Var3);
                i2++;
                zIsContainer = q41Var3.isContainer();
                q41Var2 = q41VarAddChild;
            }
        }
        if (!zIsEmpty && !isBlank() && getActiveBlockParser().canHaveLazyContinuationLines()) {
            addLine();
            return;
        }
        if (!zIsEmpty) {
            finalizeBlocks(arrayList);
        }
        if (!q41Var2.isContainer()) {
            addLine();
        } else {
            if (isBlank()) {
                return;
            }
            addChild(new qwb());
            addLine();
        }
    }

    private void prepareActiveBlockParserForReplacement() {
        q41 activeBlockParser = getActiveBlockParser();
        deactivateBlockParser();
        this.o.remove(activeBlockParser);
        if (activeBlockParser instanceof qwb) {
            addDefinitionsFrom((qwb) activeBlockParser);
        }
        activeBlockParser.getBlock().unlink();
    }

    private void processInlines() {
        cq7 cq7VarCreate = this.j.create(new eq7(this.k, this.m));
        Iterator<q41> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().parseInlines(cq7VarCreate);
        }
    }

    private void setNewColumn(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            } else {
                advance();
            }
        }
        if (i2 <= i) {
            this.d = false;
            return;
        }
        this.b--;
        this.c = i;
        this.d = true;
    }

    private void setNewIndex(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                advance();
            }
        }
        this.d = false;
    }

    @Override // defpackage.c1c
    public q41 getActiveBlockParser() {
        List<q41> list = this.n;
        return list.get(list.size() - 1);
    }

    @Override // defpackage.c1c
    public int getColumn() {
        return this.c;
    }

    @Override // defpackage.c1c
    public int getIndent() {
        return this.g;
    }

    @Override // defpackage.c1c
    public int getIndex() {
        return this.b;
    }

    @Override // defpackage.c1c
    public CharSequence getLine() {
        return this.a;
    }

    @Override // defpackage.c1c
    public int getNextNonSpaceIndex() {
        return this.e;
    }

    @Override // defpackage.c1c
    public boolean isBlank() {
        return this.h;
    }

    public ra4 parse(String str) {
        int i = 0;
        while (true) {
            int iFindLineBreak = e1c.findLineBreak(str, i);
            if (iFindLineBreak == -1) {
                break;
            }
            incorporateLine(str.substring(i, iFindLineBreak));
            i = iFindLineBreak + 1;
            if (i < str.length() && str.charAt(iFindLineBreak) == '\r' && str.charAt(i) == '\n') {
                i = iFindLineBreak + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            incorporateLine(str.substring(i));
        }
        return finalizeAndProcess();
    }

    public ra4 parse(Reader reader) throws IOException {
        BufferedReader bufferedReader;
        if (reader instanceof BufferedReader) {
            bufferedReader = (BufferedReader) reader;
        } else {
            bufferedReader = new BufferedReader(reader);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                incorporateLine(line);
            } else {
                return finalizeAndProcess();
            }
        }
    }
}
