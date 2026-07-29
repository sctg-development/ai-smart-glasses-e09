package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ov8 implements cl0 {
    public final qk7<cl0> a;
    public final int b;

    private ov8(int i, qk7<cl0> qk7Var) {
        this.b = i;
        this.a = qk7Var;
    }

    @l1b
    private static cl0 createBox(int i, int i2, o0c o0cVar) {
        switch (i) {
            case dl0.D /* 1718776947 */:
                return mif.parseFrom(i2, o0cVar);
            case dl0.x /* 1751742049 */:
                return el0.parseFrom(o0cVar);
            case dl0.F /* 1752331379 */:
                return fl0.parseFrom(o0cVar);
            case dl0.E /* 1852994675 */:
                return rif.parseFrom(o0cVar);
            default:
                return null;
        }
    }

    public static ov8 parseFrom(int i, o0c o0cVar) {
        qk7.a aVar = new qk7.a();
        int iLimit = o0cVar.limit();
        int trackType = -2;
        while (o0cVar.bytesLeft() > 8) {
            int littleEndianInt = o0cVar.readLittleEndianInt();
            int position = o0cVar.getPosition() + o0cVar.readLittleEndianInt();
            o0cVar.setLimit(position);
            cl0 from = littleEndianInt == 1414744396 ? parseFrom(o0cVar.readLittleEndianInt(), o0cVar) : createBox(littleEndianInt, trackType, o0cVar);
            if (from != null) {
                if (from.getType() == 1752331379) {
                    trackType = ((fl0) from).getTrackType();
                }
                aVar.add(from);
            }
            o0cVar.setPosition(position);
            o0cVar.setLimit(iLimit);
        }
        return new ov8(i, aVar.build());
    }

    @l1b
    public <T extends cl0> T getChild(Class<T> cls) {
        i3h<cl0> it = this.a.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    @Override // defpackage.cl0
    public int getType() {
        return this.b;
    }
}
