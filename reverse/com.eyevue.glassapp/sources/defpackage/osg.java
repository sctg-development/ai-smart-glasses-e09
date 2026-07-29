package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class osg<A, B, C> implements tc8<msg<? extends A, ? extends B, ? extends C>> {

    @dza
    public final tc8<A> a;

    @dza
    public final tc8<B> b;

    @dza
    public final tc8<C> c;

    @dza
    public final hhe d;

    public osg(@dza tc8<A> tc8Var, @dza tc8<B> tc8Var2, @dza tc8<C> tc8Var3) {
        t08.checkNotNullParameter(tc8Var, "aSerializer");
        t08.checkNotNullParameter(tc8Var2, "bSerializer");
        t08.checkNotNullParameter(tc8Var3, "cSerializer");
        this.a = tc8Var;
        this.b = tc8Var2;
        this.c = tc8Var3;
        this.d = phe.buildClassSerialDescriptor("kotlin.Triple", new hhe[0], new gm6() { // from class: nsg
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return osg.descriptor$lambda$0(this.a, (az1) obj);
            }
        });
    }

    private final msg<A, B, C> decodeSequentially(vm2 vm2Var) {
        Object objDecodeSerializableElement$default = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 0, this.a, null, 8, null);
        Object objDecodeSerializableElement$default2 = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 1, this.b, null, 8, null);
        Object objDecodeSerializableElement$default3 = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 2, this.c, null, 8, null);
        vm2Var.endStructure(getDescriptor());
        return new msg<>(objDecodeSerializableElement$default, objDecodeSerializableElement$default2, objDecodeSerializableElement$default3);
    }

    private final msg<A, B, C> decodeStructure(vm2 vm2Var) {
        Object objDecodeSerializableElement$default = qtg.a;
        Object objDecodeSerializableElement$default2 = qtg.a;
        Object objDecodeSerializableElement$default3 = qtg.a;
        while (true) {
            int iDecodeElementIndex = vm2Var.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex == -1) {
                vm2Var.endStructure(getDescriptor());
                if (objDecodeSerializableElement$default == qtg.a) {
                    throw new fie("Element 'first' is missing");
                }
                if (objDecodeSerializableElement$default2 == qtg.a) {
                    throw new fie("Element 'second' is missing");
                }
                if (objDecodeSerializableElement$default3 != qtg.a) {
                    return new msg<>(objDecodeSerializableElement$default, objDecodeSerializableElement$default2, objDecodeSerializableElement$default3);
                }
                throw new fie("Element 'third' is missing");
            }
            if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement$default = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 0, this.a, null, 8, null);
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement$default2 = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 1, this.b, null, 8, null);
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new fie("Unexpected index " + iDecodeElementIndex);
                }
                objDecodeSerializableElement$default3 = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 2, this.c, null, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor$lambda$0(osg osgVar, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildClassSerialDescriptor");
        az1.element$default(az1Var, "first", osgVar.a.getDescriptor(), null, false, 12, null);
        az1.element$default(az1Var, "second", osgVar.b.getDescriptor(), null, false, 12, null);
        az1.element$default(az1Var, "third", osgVar.c.getDescriptor(), null, false, 12, null);
        return u1h.a;
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.d;
    }

    @Override // defpackage.t04
    @dza
    public msg<A, B, C> deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        vm2 vm2VarBeginStructure = vj3Var.beginStructure(getDescriptor());
        return vm2VarBeginStructure.decodeSequentially() ? decodeSequentially(vm2VarBeginStructure) : decodeStructure(vm2VarBeginStructure);
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza msg<? extends A, ? extends B, ? extends C> msgVar) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(msgVar, "value");
        ym2 ym2VarBeginStructure = et4Var.beginStructure(getDescriptor());
        ym2VarBeginStructure.encodeSerializableElement(getDescriptor(), 0, this.a, msgVar.getFirst());
        ym2VarBeginStructure.encodeSerializableElement(getDescriptor(), 1, this.b, msgVar.getSecond());
        ym2VarBeginStructure.encodeSerializableElement(getDescriptor(), 2, this.c, msgVar.getThird());
        ym2VarBeginStructure.endStructure(getDescriptor());
    }
}
