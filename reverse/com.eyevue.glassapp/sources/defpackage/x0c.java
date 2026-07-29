package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class x0c {
    public final List<r41> a;
    public final List<xy3> b;
    public final fq7 c;
    public final List<unc> d;

    public static class a {
        public final List<r41> a = new ArrayList();
        public final List<xy3> b = new ArrayList();
        public final List<unc> c = new ArrayList();
        public Set<Class<? extends f41>> d = kb4.getDefaultBlockParserTypes();
        public fq7 e;

        /* JADX INFO: renamed from: x0c$a$a, reason: collision with other inner class name */
        public class C0766a implements fq7 {
            public C0766a() {
            }

            @Override // defpackage.fq7
            public cq7 create(dq7 dq7Var) {
                return new gq7(dq7Var);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public fq7 getInlineParserFactory() {
            fq7 fq7Var = this.e;
            return fq7Var != null ? fq7Var : new C0766a();
        }

        public x0c build() {
            return new x0c(this);
        }

        public a customBlockParserFactory(r41 r41Var) {
            if (r41Var == null) {
                throw new NullPointerException("blockParserFactory must not be null");
            }
            this.a.add(r41Var);
            return this;
        }

        public a customDelimiterProcessor(xy3 xy3Var) {
            if (xy3Var == null) {
                throw new NullPointerException("delimiterProcessor must not be null");
            }
            this.b.add(xy3Var);
            return this;
        }

        public a enabledBlockTypes(Set<Class<? extends f41>> set) {
            if (set == null) {
                throw new NullPointerException("enabledBlockTypes must not be null");
            }
            this.d = set;
            return this;
        }

        public a extensions(Iterable<? extends k75> iterable) {
            if (iterable == null) {
                throw new NullPointerException("extensions must not be null");
            }
            for (k75 k75Var : iterable) {
                if (k75Var instanceof c) {
                    ((c) k75Var).extend(this);
                }
            }
            return this;
        }

        public a inlineParserFactory(fq7 fq7Var) {
            this.e = fq7Var;
            return this;
        }

        public a postProcessor(unc uncVar) {
            if (uncVar == null) {
                throw new NullPointerException("postProcessor must not be null");
            }
            this.c.add(uncVar);
            return this;
        }
    }

    public interface c extends k75 {
        void extend(a aVar);
    }

    public static a builder() {
        return new a();
    }

    private kb4 createDocumentParser() {
        return new kb4(this.a, this.c, this.b);
    }

    private jxa postProcess(jxa jxaVar) {
        Iterator<unc> it = this.d.iterator();
        while (it.hasNext()) {
            jxaVar = it.next().process(jxaVar);
        }
        return jxaVar;
    }

    public jxa parse(String str) {
        if (str != null) {
            return postProcess(createDocumentParser().parse(str));
        }
        throw new NullPointerException("input must not be null");
    }

    public jxa parseReader(Reader reader) throws IOException {
        if (reader != null) {
            return postProcess(createDocumentParser().parse(reader));
        }
        throw new NullPointerException("input must not be null");
    }

    private x0c(a aVar) {
        this.a = kb4.calculateBlockParserFactories(aVar.a, aVar.d);
        fq7 inlineParserFactory = aVar.getInlineParserFactory();
        this.c = inlineParserFactory;
        this.d = aVar.c;
        List<xy3> list = aVar.b;
        this.b = list;
        inlineParserFactory.create(new eq7(list, Collections.emptyMap()));
    }
}
