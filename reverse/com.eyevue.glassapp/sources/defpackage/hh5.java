package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class hh5 {
    public static final c a = new c();
    public static final e b = new e();

    public static class a extends hh5 {
        public final List<Object> c;

        public a(List<Object> list) {
            this.c = list;
        }

        @Override // defpackage.hh5
        public String a() {
            return "FieldValue.arrayRemove";
        }

        public List<Object> b() {
            return this.c;
        }
    }

    public static class b extends hh5 {
        public final List<Object> c;

        public b(List<Object> list) {
            this.c = list;
        }

        @Override // defpackage.hh5
        public String a() {
            return "FieldValue.arrayUnion";
        }

        public List<Object> b() {
            return this.c;
        }
    }

    public static class c extends hh5 {
        @Override // defpackage.hh5
        public String a() {
            return "FieldValue.delete";
        }
    }

    public static class d extends hh5 {
        public final Number c;

        public d(Number number) {
            this.c = number;
        }

        @Override // defpackage.hh5
        public String a() {
            return "FieldValue.increment";
        }

        public Number b() {
            return this.c;
        }
    }

    public static class e extends hh5 {
        @Override // defpackage.hh5
        public String a() {
            return "FieldValue.serverTimestamp";
        }
    }

    @kya
    public static hh5 arrayRemove(Object... objArr) {
        return new a(Arrays.asList(objArr));
    }

    @kya
    public static hh5 arrayUnion(Object... objArr) {
        return new b(Arrays.asList(objArr));
    }

    @kya
    public static hh5 delete() {
        return a;
    }

    @kya
    public static hh5 increment(long j) {
        return new d(Long.valueOf(j));
    }

    @kya
    public static hh5 serverTimestamp() {
        return b;
    }

    @kya
    public static ubh vector(@kya double[] dArr) {
        return new ubh(dArr);
    }

    public abstract String a();

    @kya
    public static hh5 increment(double d2) {
        return new d(Double.valueOf(d2));
    }
}
