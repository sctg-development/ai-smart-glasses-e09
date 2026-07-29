package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class o45 implements ad7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    public boolean isBanEq() {
        return this.e;
    }

    public boolean isGameMode() {
        return this.b;
    }

    public boolean isSupportAdaptiveANC() {
        return this.j;
    }

    public boolean isSupportAnc() {
        return this.g;
    }

    public boolean isSupportDevConfigure() {
        return this.k;
    }

    public boolean isSupportDoubleConnection() {
        return this.p;
    }

    public boolean isSupportExternalFlashTransfer() {
        return this.f;
    }

    public boolean isSupportHearingAssist() {
        return this.i;
    }

    public boolean isSupportMD5() {
        return this.a;
    }

    public boolean isSupportReadErrorMSg() {
        return this.h;
    }

    public boolean isSupportSceneDenoising() {
        return this.m;
    }

    public boolean isSupportSearchDevice() {
        return this.c;
    }

    public boolean isSupportSmartNoPick() {
        return this.l;
    }

    public boolean isSupportSoundCard() {
        return this.d;
    }

    public boolean isSupportVocalBooster() {
        return this.o;
    }

    public boolean isSupportWindNoiseDetection() {
        return this.n;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte b = byteBufferWrap.get();
        setSupportMD5(mj1.checkBitValue(b, 0));
        setGameMode(mj1.checkBitValue(b, 1));
        setSupportSearchDevice(mj1.checkBitValue(b, 2));
        setSupportSoundCard(mj1.checkBitValue(b, 3));
        setBanEq(mj1.checkBitValue(b, 4));
        setSupportExternalFlashTransfer(mj1.checkBitValue(b, 5));
        setSupportAnc(mj1.checkBitValue(b, 6));
        setSupportReadErrorMSg(mj1.checkBitValue(b, 7));
        if (byteBufferWrap.remaining() > 0) {
            byte b2 = byteBufferWrap.get();
            setSupportHearingAssist(mj1.checkBitValue(b2, 0));
            setSupportAdaptiveANC(mj1.checkBitValue(b2, 1));
            setSupportDevConfigure(mj1.checkBitValue(b2, 2));
            setSupportSmartNoPick(mj1.checkBitValue(b2, 3));
            setSupportSceneDenoising(mj1.checkBitValue(b2, 4));
            setSupportWindNoiseDetection(mj1.checkBitValue(b2, 5));
            setSupportVocalBooster(mj1.checkBitValue(b2, 6));
            setSupportDoubleConnection(mj1.checkBitValue(b2, 7));
        }
        return byteBufferWrap.position();
    }

    public o45 setBanEq(boolean z) {
        this.e = z;
        return this;
    }

    public o45 setGameMode(boolean z) {
        this.b = z;
        return this;
    }

    public o45 setSupportAdaptiveANC(boolean z) {
        this.j = z;
        return this;
    }

    public o45 setSupportAnc(boolean z) {
        this.g = z;
        return this;
    }

    public o45 setSupportDevConfigure(boolean z) {
        this.k = z;
        return this;
    }

    public o45 setSupportDoubleConnection(boolean z) {
        this.p = z;
        return this;
    }

    public o45 setSupportExternalFlashTransfer(boolean z) {
        this.f = z;
        return this;
    }

    public o45 setSupportHearingAssist(boolean z) {
        this.i = z;
        return this;
    }

    public o45 setSupportMD5(boolean z) {
        this.a = z;
        return this;
    }

    public o45 setSupportReadErrorMSg(boolean z) {
        this.h = z;
        return this;
    }

    public o45 setSupportSceneDenoising(boolean z) {
        this.m = z;
        return this;
    }

    public o45 setSupportSearchDevice(boolean z) {
        this.c = z;
        return this;
    }

    public o45 setSupportSmartNoPick(boolean z) {
        this.l = z;
        return this;
    }

    public o45 setSupportSoundCard(boolean z) {
        this.d = z;
        return this;
    }

    public o45 setSupportVocalBooster(boolean z) {
        this.o = z;
        return this;
    }

    public o45 setSupportWindNoiseDetection(boolean z) {
        this.n = z;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue((byte) 0, 0, this.a), 1, this.b), 2, this.c), 3, this.d), 4, this.e), 5, this.f), 6, this.g), 7, this.h));
        byteArrayOutputStream.write(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue((byte) 0, 0, this.i), 1, this.j), 2, this.k), 3, this.l), 4, this.m), 5, this.n), 6, this.o), 7, this.p));
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "ExpandFunc{isSupportMD5=" + this.a + ", isGameMode=" + this.b + ", isSupportSearchDevice=" + this.c + ", supportSoundCard=" + this.d + ", banEq=" + this.e + ", supportExternalFlashTransfer=" + this.f + ", supportAnc=" + this.g + ", supportReadErrorMSg=" + this.h + ", supportHearingAssist=" + this.i + ", supportAdaptiveANC=" + this.j + ", supportDevConfigure=" + this.k + '}';
    }
}
