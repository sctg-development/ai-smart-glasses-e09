package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class e7h {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            a = iArr;
            try {
                iArr[f.Set.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f.MergeSet.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f.Update.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.Argument.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[f.ArrayArgument.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class c {
        public static final String d = "__";
        public final b a;

        @l1b
        public final yg5 b;
        public final boolean c;

        public /* synthetic */ c(b bVar, yg5 yg5Var, boolean z, a aVar) {
            this(bVar, yg5Var, z);
        }

        private void validatePath() {
            if (this.b == null) {
                return;
            }
            for (int i = 0; i < this.b.length(); i++) {
                validatePathSegment(this.b.getSegment(i));
            }
        }

        private void validatePathSegment(String str) {
            if (str.isEmpty()) {
                throw createError("Document fields must not be empty");
            }
            if (isWrite() && str.startsWith(d) && str.endsWith(d)) {
                throw createError("Document fields cannot begin and end with \"__\"");
            }
        }

        public void addToFieldMask(yg5 yg5Var) {
            this.a.b(yg5Var);
        }

        public void addToFieldTransforms(yg5 yg5Var, gng gngVar) {
            this.a.c(yg5Var, gngVar);
        }

        public c childContext(String str) {
            yg5 yg5Var = this.b;
            c cVar = new c(this.a, yg5Var == null ? null : yg5Var.append(str), false);
            cVar.validatePathSegment(str);
            return cVar;
        }

        public RuntimeException createError(String str) {
            String str2;
            yg5 yg5Var = this.b;
            if (yg5Var == null || yg5Var.isEmpty()) {
                str2 = "";
            } else {
                str2 = " (found in field " + this.b.toString() + wja.d;
            }
            return new IllegalArgumentException("Invalid data. " + str + str2);
        }

        public f getDataSource() {
            return this.a.a;
        }

        @l1b
        public yg5 getPath() {
            return this.b;
        }

        public boolean isArrayElement() {
            return this.c;
        }

        public boolean isWrite() {
            int i = a.a[this.a.a.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                return true;
            }
            if (i == 4 || i == 5) {
                return false;
            }
            throw n80.fail("Unexpected case for UserDataSource: %s", this.a.a.name());
        }

        private c(b bVar, @l1b yg5 yg5Var, boolean z) {
            this.a = bVar;
            this.b = yg5Var;
            this.c = z;
        }

        public c childContext(yg5 yg5Var) {
            yg5 yg5Var2 = this.b;
            c cVar = new c(this.a, yg5Var2 == null ? null : yg5Var2.append(yg5Var), false);
            cVar.validatePath();
            return cVar;
        }

        public c childContext(int i) {
            return new c(this.a, null, true);
        }
    }

    public static class d {
        public final t3b a;

        @l1b
        public final qg5 b;
        public final List<dh5> c;

        public d(t3b t3bVar, @l1b qg5 qg5Var, List<dh5> list) {
            this.a = t3bVar;
            this.b = qg5Var;
            this.c = list;
        }

        public t3b getData() {
            return this.a;
        }

        @l1b
        public qg5 getFieldMask() {
            return this.b;
        }

        public List<dh5> getFieldTransforms() {
            return this.c;
        }

        public wqa toMutation(fb4 fb4Var, tpc tpcVar) {
            qg5 qg5Var = this.b;
            return qg5Var != null ? new v1c(fb4Var, this.a, qg5Var, tpcVar, this.c) : new pne(fb4Var, this.a, tpcVar, this.c);
        }
    }

    public static class e {
        public final t3b a;
        public final qg5 b;
        public final List<dh5> c;

        public e(t3b t3bVar, qg5 qg5Var, List<dh5> list) {
            this.a = t3bVar;
            this.b = qg5Var;
            this.c = list;
        }

        public t3b getData() {
            return this.a;
        }

        public qg5 getFieldMask() {
            return this.b;
        }

        public List<dh5> getFieldTransforms() {
            return this.c;
        }

        public wqa toMutation(fb4 fb4Var, tpc tpcVar) {
            return new v1c(fb4Var, this.a, this.b, tpcVar, this.c);
        }
    }

    public enum f {
        Set,
        MergeSet,
        Update,
        Argument,
        ArrayArgument
    }

    private e7h() {
    }

    public static class b {
        public final f a;
        public final Set<yg5> b = new HashSet();
        public final ArrayList<dh5> c = new ArrayList<>();

        public b(f fVar) {
            this.a = fVar;
        }

        public void b(yg5 yg5Var) {
            this.b.add(yg5Var);
        }

        public void c(yg5 yg5Var, gng gngVar) {
            this.c.add(new dh5(yg5Var, gngVar));
        }

        public boolean contains(yg5 yg5Var) {
            Iterator<yg5> it = this.b.iterator();
            while (it.hasNext()) {
                if (yg5Var.isPrefixOf(it.next())) {
                    return true;
                }
            }
            Iterator<dh5> it2 = this.c.iterator();
            while (it2.hasNext()) {
                if (yg5Var.isPrefixOf(it2.next().getFieldPath())) {
                    return true;
                }
            }
            return false;
        }

        public f getDataSource() {
            return this.a;
        }

        public List<dh5> getFieldTransforms() {
            return this.c;
        }

        public c rootContext() {
            return new c(this, yg5.c, false, null);
        }

        public d toMergeData(t3b t3bVar) {
            return new d(t3bVar, qg5.fromSet(this.b), Collections.unmodifiableList(this.c));
        }

        public d toSetData(t3b t3bVar) {
            return new d(t3bVar, null, Collections.unmodifiableList(this.c));
        }

        public e toUpdateData(t3b t3bVar) {
            return new e(t3bVar, qg5.fromSet(this.b), Collections.unmodifiableList(this.c));
        }

        public d toMergeData(t3b t3bVar, qg5 qg5Var) {
            ArrayList arrayList = new ArrayList();
            for (dh5 dh5Var : this.c) {
                if (qg5Var.covers(dh5Var.getFieldPath())) {
                    arrayList.add(dh5Var);
                }
            }
            return new d(t3bVar, qg5Var, Collections.unmodifiableList(arrayList));
        }
    }
}
