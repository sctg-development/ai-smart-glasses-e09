package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ih9 extends hh9 {
    public final boolean a;
    public final Map<String, swf> b;

    public class a implements fh9.a<w97.b> {
        public final /* synthetic */ qh9 a;

        public a(qh9 qh9Var) {
            this.a = qh9Var;
        }

        @Override // fh9.a
        public void apply(@kya List<w97.b> list) {
            swf swfVarTagHandler;
            for (w97.b bVar : list) {
                if (bVar.isClosed() && (swfVarTagHandler = ih9.this.tagHandler(bVar.name())) != null) {
                    swfVarTagHandler.handle(this.a, ih9.this, bVar);
                }
            }
        }
    }

    public class b implements fh9.a<w97.a> {
        public final /* synthetic */ qh9 a;

        public b(qh9 qh9Var) {
            this.a = qh9Var;
        }

        @Override // fh9.a
        public void apply(@kya List<w97.a> list) {
            for (w97.a aVar : list) {
                if (aVar.isClosed()) {
                    swf swfVarTagHandler = ih9.this.tagHandler(aVar.name());
                    if (swfVarTagHandler != null) {
                        swfVarTagHandler.handle(this.a, ih9.this, aVar);
                    } else {
                        apply(aVar.children());
                    }
                }
            }
        }
    }

    public static class c {
        public final Map<String, swf> a = new HashMap(2);
        public boolean b;
        public boolean c;
        public boolean d;

        private void checkState() {
            if (this.d) {
                throw new IllegalStateException("Builder has been already built");
            }
        }

        public void a(@kya swf swfVar) {
            for (String str : swfVar.supportedTags()) {
                if (!this.a.containsKey(str)) {
                    this.a.put(str, swfVar);
                }
            }
        }

        public void b(@kya swf swfVar) {
            checkState();
            Iterator<String> it = swfVar.supportedTags().iterator();
            while (it.hasNext()) {
                this.a.put(it.next(), swfVar);
            }
        }

        @kya
        public hh9 build() {
            checkState();
            this.d = true;
            return this.a.size() > 0 ? new ih9(this.b, Collections.unmodifiableMap(this.a)) : new jh9();
        }

        public void c(boolean z) {
            checkState();
            this.b = z;
        }

        public boolean d() {
            return this.c;
        }

        @l1b
        public swf e(@kya String str) {
            checkState();
            return this.a.get(str);
        }

        public void excludeDefaults(boolean z) {
            checkState();
            this.c = z;
        }
    }

    public ih9(boolean z, @kya Map<String, swf> map) {
        this.a = z;
        this.b = map;
    }

    @Override // defpackage.hh9
    public void render(@kya qh9 qh9Var, @kya fh9 fh9Var) {
        int length = !this.a ? -1 : qh9Var.length();
        fh9Var.flushInlineTags(length, new a(qh9Var));
        fh9Var.flushBlockTags(length, new b(qh9Var));
        fh9Var.reset();
    }

    @Override // defpackage.hh9
    @l1b
    public swf tagHandler(@kya String str) {
        return this.b.get(str);
    }
}
