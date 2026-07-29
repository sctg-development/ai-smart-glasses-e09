package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/SerializedCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
public final class lie implements Externalizable {

    @dza
    public static final a c = new a(null);
    public static final int d = 0;
    public static final int e = 1;
    private static final long serialVersionUID = 0;

    @dza
    public Collection<?> a;
    public final int b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public lie(@dza Collection<?> collection, int i) {
        t08.checkNotNullParameter(collection, "collection");
        this.a = collection;
        this.b = i;
    }

    private final Object readResolve() {
        return this.a;
    }

    @Override // java.io.Externalizable
    public void readExternal(@dza ObjectInput objectInput) throws IOException {
        List listBuild;
        t08.checkNotNullParameter(objectInput, "input");
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b) + jo7.c);
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i2 + jo7.c);
        }
        int i3 = 0;
        if (i == 0) {
            List listCreateListBuilder = s82.createListBuilder(i2);
            while (i3 < i2) {
                listCreateListBuilder.add(objectInput.readObject());
                i3++;
            }
            listBuild = s82.build(listCreateListBuilder);
        } else {
            if (i != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i + jo7.c);
            }
            Set setCreateSetBuilder = une.createSetBuilder(i2);
            while (i3 < i2) {
                setCreateSetBuilder.add(objectInput.readObject());
                i3++;
            }
            listBuild = une.build(setCreateSetBuilder);
        }
        this.a = listBuild;
    }

    @Override // java.io.Externalizable
    public void writeExternal(@dza ObjectOutput objectOutput) throws IOException {
        t08.checkNotNullParameter(objectOutput, "output");
        objectOutput.writeByte(this.b);
        objectOutput.writeInt(this.a.size());
        Iterator<?> it = this.a.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public lie() {
        this(t82.emptyList(), 0);
    }
}
