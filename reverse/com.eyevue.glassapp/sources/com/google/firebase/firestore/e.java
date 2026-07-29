package com.google.firebase.firestore;

import defpackage.bn2;
import defpackage.hg5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.zg5;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    public static class a extends e {
        public final List<e> a;
        public final bn2.a b;

        public a(@kya List<e> list, bn2.a aVar) {
            this.a = list;
            this.b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && Objects.equals(this.a, aVar.a);
        }

        public List<e> getFilters() {
            return this.a;
        }

        public bn2.a getOperator() {
            return this.b;
        }

        public int hashCode() {
            List<e> list = this.a;
            int iHashCode = (list != null ? list.hashCode() : 0) * 31;
            bn2.a aVar = this.b;
            return iHashCode + (aVar != null ? aVar.hashCode() : 0);
        }
    }

    public static class b extends e {
        public final zg5 a;
        public final hg5.b b;
        public final Object c;

        public b(zg5 zg5Var, hg5.b bVar, @l1b Object obj) {
            this.a = zg5Var;
            this.b = bVar;
            this.c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && Objects.equals(this.a, bVar.a) && Objects.equals(this.c, bVar.c);
        }

        public zg5 getField() {
            return this.a;
        }

        public hg5.b getOperator() {
            return this.b;
        }

        @l1b
        public Object getValue() {
            return this.c;
        }

        public int hashCode() {
            zg5 zg5Var = this.a;
            int iHashCode = (zg5Var != null ? zg5Var.hashCode() : 0) * 31;
            hg5.b bVar = this.b;
            int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
            Object obj = this.c;
            return iHashCode2 + (obj != null ? obj.hashCode() : 0);
        }
    }

    @kya
    public static e and(e... eVarArr) {
        return new a(Arrays.asList(eVarArr), bn2.a.AND);
    }

    @kya
    public static e arrayContains(@kya String str, @l1b Object obj) {
        return arrayContains(zg5.a(str), obj);
    }

    @kya
    public static e arrayContainsAny(@kya String str, @kya List<? extends Object> list) {
        return arrayContainsAny(zg5.a(str), list);
    }

    @kya
    public static e equalTo(@kya String str, @l1b Object obj) {
        return equalTo(zg5.a(str), obj);
    }

    @kya
    public static e greaterThan(@kya String str, @l1b Object obj) {
        return greaterThan(zg5.a(str), obj);
    }

    @kya
    public static e greaterThanOrEqualTo(@kya String str, @l1b Object obj) {
        return greaterThanOrEqualTo(zg5.a(str), obj);
    }

    @kya
    public static e inArray(@kya String str, @kya List<? extends Object> list) {
        return inArray(zg5.a(str), list);
    }

    @kya
    public static e lessThan(@kya String str, @l1b Object obj) {
        return lessThan(zg5.a(str), obj);
    }

    @kya
    public static e lessThanOrEqualTo(@kya String str, @l1b Object obj) {
        return lessThanOrEqualTo(zg5.a(str), obj);
    }

    @kya
    public static e notEqualTo(@kya String str, @l1b Object obj) {
        return notEqualTo(zg5.a(str), obj);
    }

    @kya
    public static e notInArray(@kya String str, @kya List<? extends Object> list) {
        return notInArray(zg5.a(str), list);
    }

    @kya
    public static e or(e... eVarArr) {
        return new a(Arrays.asList(eVarArr), bn2.a.OR);
    }

    @kya
    public static e arrayContains(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.ARRAY_CONTAINS, obj);
    }

    @kya
    public static e arrayContainsAny(@kya zg5 zg5Var, @kya List<? extends Object> list) {
        return new b(zg5Var, hg5.b.ARRAY_CONTAINS_ANY, list);
    }

    @kya
    public static e equalTo(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.EQUAL, obj);
    }

    @kya
    public static e greaterThan(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.GREATER_THAN, obj);
    }

    @kya
    public static e greaterThanOrEqualTo(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.GREATER_THAN_OR_EQUAL, obj);
    }

    @kya
    public static e inArray(@kya zg5 zg5Var, @kya List<? extends Object> list) {
        return new b(zg5Var, hg5.b.IN, list);
    }

    @kya
    public static e lessThan(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.LESS_THAN, obj);
    }

    @kya
    public static e lessThanOrEqualTo(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.LESS_THAN_OR_EQUAL, obj);
    }

    @kya
    public static e notEqualTo(@kya zg5 zg5Var, @l1b Object obj) {
        return new b(zg5Var, hg5.b.NOT_EQUAL, obj);
    }

    @kya
    public static e notInArray(@kya zg5 zg5Var, @kya List<? extends Object> list) {
        return new b(zg5Var, hg5.b.NOT_IN, list);
    }
}
