package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@uy7
public abstract class t0<Element, Collection, Builder> implements tc8<Collection> {
    public /* synthetic */ t0(oo3 oo3Var) {
        this();
    }

    public static /* synthetic */ void readElement$default(t0 t0Var, vm2 vm2Var, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        t0Var.readElement(vm2Var, i, obj, z);
    }

    private final int readSize(vm2 vm2Var, Builder builder) {
        int iDecodeCollectionSize = vm2Var.decodeCollectionSize(getDescriptor());
        checkCapacity(builder, iDecodeCollectionSize);
        return iDecodeCollectionSize;
    }

    public abstract Builder builder();

    public abstract int builderSize(Builder builder);

    public abstract void checkCapacity(Builder builder, int i);

    @dza
    public abstract Iterator<Element> collectionIterator(Collection collection);

    public abstract int collectionSize(Collection collection);

    public Collection deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return merge(vj3Var, null);
    }

    @uy7
    public final Collection merge(@dza vj3 vj3Var, @k1b Collection collection) {
        Builder builder;
        t08.checkNotNullParameter(vj3Var, "decoder");
        if (collection == null || (builder = toBuilder(collection)) == null) {
            builder = builder();
        }
        int iBuilderSize = builderSize(builder);
        vm2 vm2VarBeginStructure = vj3Var.beginStructure(getDescriptor());
        if (!vm2VarBeginStructure.decodeSequentially()) {
            while (true) {
                int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex == -1) {
                    break;
                }
                readElement$default(this, vm2VarBeginStructure, iBuilderSize + iDecodeElementIndex, builder, false, 8, null);
            }
        } else {
            readAll(vm2VarBeginStructure, builder, iBuilderSize, readSize(vm2VarBeginStructure, builder));
        }
        vm2VarBeginStructure.endStructure(getDescriptor());
        return toResult(builder);
    }

    public abstract void readAll(@dza vm2 vm2Var, Builder builder, int i, int i2);

    public abstract void readElement(@dza vm2 vm2Var, int i, Builder builder, boolean z);

    @Override // defpackage.gie
    public abstract void serialize(@dza et4 et4Var, Collection collection);

    public abstract Builder toBuilder(Collection collection);

    public abstract Collection toResult(Builder builder);

    private t0() {
    }
}
