package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
public final class kfh extends uwf {
    public static final int h = 7;
    public static final int i = 1;
    public static final int j = 5;
    public static final int k = 0;
    public static final int l = 1;
    public final o0c b;
    public final o0c c;
    public int d;
    public boolean e;
    public boolean f;
    public int g;

    public kfh(rgg rggVar) {
        super(rggVar);
        this.b = new o0c(wra.C);
        this.c = new o0c(4);
    }

    @Override // defpackage.uwf
    public boolean a(o0c o0cVar) throws uwf.a {
        int unsignedByte = o0cVar.readUnsignedByte();
        int i2 = (unsignedByte >> 4) & 15;
        int i3 = unsignedByte & 15;
        if (i3 == 7) {
            this.g = i2;
            return i2 != 5;
        }
        throw new uwf.a("Video format not supported: " + i3);
    }

    @Override // defpackage.uwf
    public boolean b(o0c o0cVar, long j2) throws b1c {
        int unsignedByte = o0cVar.readUnsignedByte();
        long int24 = j2 + (((long) o0cVar.readInt24()) * 1000);
        if (unsignedByte == 0 && !this.e) {
            o0c o0cVar2 = new o0c(new byte[o0cVar.bytesLeft()]);
            o0cVar.readBytes(o0cVar2.getData(), 0, o0cVar.bytesLeft());
            bl0 bl0Var = bl0.parse(o0cVar2);
            this.d = bl0Var.b;
            this.a.format(new a.b().setContainerMimeType(hfa.w).setSampleMimeType(hfa.j).setCodecs(bl0Var.l).setWidth(bl0Var.c).setHeight(bl0Var.d).setPixelWidthHeightRatio(bl0Var.k).setInitializationData(bl0Var.a).build());
            this.e = true;
            return false;
        }
        if (unsignedByte != 1 || !this.e) {
            return false;
        }
        int i2 = this.g == 1 ? 1 : 0;
        if (!this.f && i2 == 0) {
            return false;
        }
        byte[] data = this.c.getData();
        data[0] = 0;
        data[1] = 0;
        data[2] = 0;
        int i3 = 4 - this.d;
        int i4 = 0;
        while (o0cVar.bytesLeft() > 0) {
            o0cVar.readBytes(this.c.getData(), i3, this.d);
            this.c.setPosition(0);
            int unsignedIntToInt = this.c.readUnsignedIntToInt();
            this.b.setPosition(0);
            this.a.sampleData(this.b, 4);
            this.a.sampleData(o0cVar, unsignedIntToInt);
            i4 = i4 + 4 + unsignedIntToInt;
        }
        this.a.sampleMetadata(int24, i2, i4, 0, null);
        this.f = true;
        return true;
    }

    @Override // defpackage.uwf
    public void seek() {
        this.f = false;
    }
}
