package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class mmc implements tje {
    public final boolean a;

    @dza
    public final String b;

    public mmc(boolean z, @dza String str) {
        t08.checkNotNullParameter(str, "discriminator");
        this.a = z;
        this.b = str;
    }

    private final void checkDiscriminatorCollisions(hhe hheVar, wb8<?> wb8Var) {
        int elementsCount = hheVar.getElementsCount();
        for (int i = 0; i < elementsCount; i++) {
            String elementName = hheVar.getElementName(i);
            if (t08.areEqual(elementName, this.b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + wb8Var + " has property '" + elementName + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    private final void checkKind(hhe hheVar, wb8<?> wb8Var) {
        whe kind = hheVar.getKind();
        if ((kind instanceof dmc) || t08.areEqual(kind, whe.a.a)) {
            throw new IllegalArgumentException("Serializer for " + wb8Var.getSimpleName() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (this.a) {
            return;
        }
        if (t08.areEqual(kind, knf.b.a) || t08.areEqual(kind, knf.c.a) || (kind instanceof ptc) || (kind instanceof whe.b)) {
            throw new IllegalArgumentException("Serializer for " + wb8Var.getSimpleName() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
        }
    }

    @Override // defpackage.tje
    public <T> void contextual(@dza wb8<T> wb8Var, @dza gm6<? super List<? extends tc8<?>>, ? extends tc8<?>> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(gm6Var, "provider");
    }

    @Override // defpackage.tje
    public <Base, Sub extends Base> void polymorphic(@dza wb8<Base> wb8Var, @dza wb8<Sub> wb8Var2, @dza tc8<Sub> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(wb8Var2, "actualClass");
        t08.checkNotNullParameter(tc8Var, "actualSerializer");
        hhe descriptor = tc8Var.getDescriptor();
        checkKind(descriptor, wb8Var2);
        if (this.a) {
            return;
        }
        checkDiscriminatorCollisions(descriptor, wb8Var2);
    }

    @Override // defpackage.tje
    @qz3(level = uz3.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @bkd(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
    public <Base> void polymorphicDefault(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
        tje.a.polymorphicDefault(this, wb8Var, gm6Var);
    }

    @Override // defpackage.tje
    public <Base> void polymorphicDefaultDeserializer(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "defaultDeserializerProvider");
    }

    @Override // defpackage.tje
    public <Base> void polymorphicDefaultSerializer(@dza wb8<Base> wb8Var, @dza gm6<? super Base, ? extends gie<? super Base>> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "defaultSerializerProvider");
    }

    @Override // defpackage.tje
    public <T> void contextual(@dza wb8<T> wb8Var, @dza tc8<T> tc8Var) {
        tje.a.contextual(this, wb8Var, tc8Var);
    }
}
