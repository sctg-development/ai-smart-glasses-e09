package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVertices.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vertices.kt\nandroidx/compose/ui/graphics/Vertices\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,76:1\n101#2,2:77\n33#2,6:79\n103#2:85\n*S KotlinDebug\n*F\n+ 1 Vertices.kt\nandroidx/compose/ui/graphics/Vertices\n*L\n42#1:77,2\n42#1:79,6\n42#1:85\n*E\n"})
public final class ndh {
    public final int a;

    @dza
    public final float[] b;

    @dza
    public final float[] c;

    @dza
    public final int[] d;

    @dza
    public final short[] e;

    public static final class a extends ah8 implements gm6<Integer, Boolean> {
        public final /* synthetic */ List<kib> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<kib> list) {
            super(1);
            this.a = list;
        }

        @dza
        public final Boolean invoke(int i) {
            return Boolean.valueOf(i < 0 || i >= this.a.size());
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public /* synthetic */ ndh(int i, List list, List list2, List list3, List list4, oo3 oo3Var) {
        this(i, list, list2, list3, list4);
    }

    private final int[] encodeColorList(List<e92> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = p92.m3839toArgb8_81llA(list.get(i).m1594unboximpl());
        }
        return iArr;
    }

    private final float[] encodePointList(List<kib> list) {
        int size = list.size() * 2;
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            long jM2909unboximpl = list.get(i / 2).m2909unboximpl();
            fArr[i] = i % 2 == 0 ? kib.m2899getXimpl(jM2909unboximpl) : kib.m2900getYimpl(jM2909unboximpl);
        }
        return fArr;
    }

    @dza
    public final int[] getColors() {
        return this.d;
    }

    @dza
    public final short[] getIndices() {
        return this.e;
    }

    @dza
    public final float[] getPositions() {
        return this.b;
    }

    @dza
    public final float[] getTextureCoordinates() {
        return this.c;
    }

    /* JADX INFO: renamed from: getVertexMode-c2xauaI, reason: not valid java name */
    public final int m3404getVertexModec2xauaI() {
        return this.a;
    }

    private ndh(int i, List<kib> list, List<kib> list2, List<e92> list3, List<Integer> list4) {
        this.a = i;
        a aVar = new a(list);
        if (list2.size() != list.size()) {
            throw new IllegalArgumentException("positions and textureCoordinates lengths must match.");
        }
        if (list3.size() != list.size()) {
            throw new IllegalArgumentException("positions and colors lengths must match.");
        }
        int size = list4.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (aVar.invoke(list4.get(i2)).booleanValue()) {
                throw new IllegalArgumentException("indices values must be valid indices in the positions list.");
            }
        }
        this.b = encodePointList(list);
        this.c = encodePointList(list2);
        this.d = encodeColorList(list3);
        int size2 = list4.size();
        short[] sArr = new short[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            sArr[i3] = (short) list4.get(i3).intValue();
        }
        this.e = sArr;
    }
}
