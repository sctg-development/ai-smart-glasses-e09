package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@l65
public final class msh implements WildcardType, jug {

    @dza
    public static final a c = new a(null);

    @dza
    public static final msh d = new msh(null, null);

    @k1b
    public final Type a;

    @k1b
    public final Type b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final msh getSTAR() {
            return msh.d;
        }

        private a() {
        }
    }

    public msh(@k1b Type type, @k1b Type type2) {
        this.a = type;
        this.b = type2;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    @dza
    public Type[] getLowerBounds() {
        Type type = this.b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type, defpackage.jug
    @dza
    public String getTypeName() {
        if (this.b != null) {
            return "? super " + qwg.typeToString(this.b);
        }
        Type type = this.a;
        if (type == null || t08.areEqual(type, Object.class)) {
            return "?";
        }
        return "? extends " + qwg.typeToString(this.a);
    }

    @Override // java.lang.reflect.WildcardType
    @dza
    public Type[] getUpperBounds() {
        Type type = this.a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    @dza
    public String toString() {
        return getTypeName();
    }
}
