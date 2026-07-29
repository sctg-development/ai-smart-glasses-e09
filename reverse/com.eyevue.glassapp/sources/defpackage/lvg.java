package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@l65
@p9f({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n1557#2:231\n1628#2,3:232\n37#3:235\n36#3,3:236\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n*L\n116#1:231\n116#1:232,3\n116#1:235\n116#1:236,3\n*E\n"})
public final class lvg implements TypeVariable<GenericDeclaration>, jug {

    @dza
    public final wc8 a;

    public lvg(@dza wc8 wc8Var) {
        t08.checkNotNullParameter(wc8Var, "typeParameter");
        this.a = wc8Var;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) obj;
            if (t08.areEqual(getName(), typeVariable.getName()) && t08.areEqual(getGenericDeclaration(), typeVariable.getGenericDeclaration())) {
                return true;
            }
        }
        return false;
    }

    @k1b
    public final <T extends Annotation> T getAnnotation(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "annotationClass");
        return null;
    }

    @dza
    public final Annotation[] getAnnotations() {
        return new Annotation[0];
    }

    @Override // java.lang.reflect.TypeVariable
    @dza
    public Type[] getBounds() {
        List<uc8> upperBounds = this.a.getUpperBounds();
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(qwg.computeJavaType((uc8) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @dza
    public final Annotation[] getDeclaredAnnotations() {
        return new Annotation[0];
    }

    @Override // java.lang.reflect.TypeVariable
    @dza
    public GenericDeclaration getGenericDeclaration() {
        throw new bza("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.a));
    }

    @Override // java.lang.reflect.TypeVariable
    @dza
    public String getName() {
        return this.a.getName();
    }

    @Override // java.lang.reflect.Type, defpackage.jug
    @dza
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    @dza
    public String toString() {
        return getTypeName();
    }
}
