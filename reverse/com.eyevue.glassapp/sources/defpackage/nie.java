package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class nie implements Externalizable {

    @dza
    public static final a b = new a(null);
    private static final long serialVersionUID = 0;

    @dza
    public Map<?, ?> a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public nie(@dza Map<?, ?> map) {
        t08.checkNotNullParameter(map, "map");
        this.a = map;
    }

    private final Object readResolve() {
        return this.a;
    }

    @Override // java.io.Externalizable
    public void readExternal(@dza ObjectInput objectInput) throws IOException {
        t08.checkNotNullParameter(objectInput, "input");
        byte b2 = objectInput.readByte();
        if (b2 != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b2));
        }
        int i = objectInput.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Illegal size value: " + i + jo7.c);
        }
        Map mapCreateMapBuilder = og9.createMapBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            mapCreateMapBuilder.put(objectInput.readObject(), objectInput.readObject());
        }
        this.a = og9.build(mapCreateMapBuilder);
    }

    @Override // java.io.Externalizable
    public void writeExternal(@dza ObjectOutput objectOutput) throws IOException {
        t08.checkNotNullParameter(objectOutput, "output");
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.a.size());
        for (Map.Entry<?, ?> entry : this.a.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }

    public nie() {
        this(pg9.emptyMap());
    }
}
