package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.a;
import androidx.media3.exoplayer.c;
import androidx.media3.exoplayer.s;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yda extends c implements Handler.Callback {
    public static final String s1 = "MetadataRenderer";
    public static final int t1 = 1;
    public final sda h1;
    public final xda i1;

    @l1b
    public final Handler j1;
    public final tda k1;
    public final boolean l1;

    @l1b
    public rda m1;
    public boolean n1;
    public boolean o1;
    public long p1;

    @l1b
    public ada q1;
    public long r1;

    public yda(xda xdaVar, @l1b Looper looper) {
        this(xdaVar, looper, sda.a);
    }

    private void decodeWrappedMetadata(ada adaVar, List<ada.a> list) {
        for (int i = 0; i < adaVar.length(); i++) {
            a wrappedMetadataFormat = adaVar.get(i).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.h1.supportsFormat(wrappedMetadataFormat)) {
                list.add(adaVar.get(i));
            } else {
                rda rdaVarCreateDecoder = this.h1.createDecoder(wrappedMetadataFormat);
                byte[] bArr = (byte[]) r80.checkNotNull(adaVar.get(i).getWrappedMetadataBytes());
                this.k1.clear();
                this.k1.ensureSpaceForWrite(bArr.length);
                ((ByteBuffer) x8h.castNonNull(this.k1.d)).put(bArr);
                this.k1.flip();
                ada adaVarDecode = rdaVarCreateDecoder.decode(this.k1);
                if (adaVarDecode != null) {
                    decodeWrappedMetadata(adaVarDecode, list);
                }
            }
        }
    }

    @xse
    private long getPresentationTimeUs(long j) {
        r80.checkState(j != ij1.b);
        r80.checkState(this.r1 != ij1.b);
        return j - this.r1;
    }

    private void invokeRenderer(ada adaVar) {
        Handler handler = this.j1;
        if (handler != null) {
            handler.obtainMessage(1, adaVar).sendToTarget();
        } else {
            invokeRendererInternal(adaVar);
        }
    }

    private void invokeRendererInternal(ada adaVar) {
        this.i1.onMetadata(adaVar);
    }

    private boolean outputMetadata(long j) {
        boolean z;
        ada adaVar = this.q1;
        if (adaVar == null || (!this.l1 && adaVar.b > getPresentationTimeUs(j))) {
            z = false;
        } else {
            invokeRenderer(this.q1);
            this.q1 = null;
            z = true;
        }
        if (this.n1 && this.q1 == null) {
            this.o1 = true;
        }
        return z;
    }

    private void readMetadata() {
        if (this.n1 || this.q1 != null) {
            return;
        }
        this.k1.clear();
        te6 te6VarE = e();
        int iY = y(te6VarE, this.k1, 0);
        if (iY != -4) {
            if (iY == -5) {
                this.p1 = ((a) r80.checkNotNull(te6VarE.b)).t;
                return;
            }
            return;
        }
        if (this.k1.isEndOfStream()) {
            this.n1 = true;
            return;
        }
        if (this.k1.f >= g()) {
            tda tdaVar = this.k1;
            tdaVar.N = this.p1;
            tdaVar.flip();
            ada adaVarDecode = ((rda) x8h.castNonNull(this.m1)).decode(this.k1);
            if (adaVarDecode != null) {
                ArrayList arrayList = new ArrayList(adaVarDecode.length());
                decodeWrappedMetadata(adaVarDecode, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.q1 = new ada(getPresentationTimeUs(this.k1.f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return s1;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        invokeRendererInternal((ada) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.o1;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        this.q1 = null;
        this.m1 = null;
        this.r1 = ij1.b;
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) {
        this.q1 = null;
        this.n1 = false;
        this.o1 = false;
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) {
        boolean zOutputMetadata = true;
        while (zOutputMetadata) {
            readMetadata();
            zOutputMetadata = outputMetadata(j);
        }
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsFormat(a aVar) {
        if (this.h1.supportsFormat(aVar)) {
            return s.create(aVar.P == 0 ? 4 : 2);
        }
        return s.create(0);
    }

    @Override // androidx.media3.exoplayer.c
    public void w(a[] aVarArr, long j, long j2, q8a.b bVar) {
        this.m1 = this.h1.createDecoder(aVarArr[0]);
        ada adaVar = this.q1;
        if (adaVar != null) {
            this.q1 = adaVar.copyWithPresentationTimeUs((adaVar.b + this.r1) - j2);
        }
        this.r1 = j2;
    }

    public yda(xda xdaVar, @l1b Looper looper, sda sdaVar) {
        this(xdaVar, looper, sdaVar, false);
    }

    public yda(xda xdaVar, @l1b Looper looper, sda sdaVar, boolean z) {
        super(5);
        this.i1 = (xda) r80.checkNotNull(xdaVar);
        this.j1 = looper == null ? null : x8h.createHandler(looper, this);
        this.h1 = (sda) r80.checkNotNull(sdaVar);
        this.l1 = z;
        this.k1 = new tda();
        this.r1 = ij1.b;
    }
}
