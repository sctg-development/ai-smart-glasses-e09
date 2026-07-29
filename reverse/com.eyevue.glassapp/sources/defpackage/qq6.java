package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
@l65
public final class qq6 implements GenericArrayType, jug {

    @dza
    public final Type a;

    public qq6(@dza Type type) {
        t08.checkNotNullParameter(type, "elementType");
        this.a = type;
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof GenericArrayType) && t08.areEqual(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    @dza
    public Type getGenericComponentType() {
        return this.a;
    }

    @Override // java.lang.reflect.Type, defpackage.jug
    @dza
    public String getTypeName() {
        return qwg.typeToString(this.a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    @dza
    public String toString() {
        return getTypeName();
    }
}
