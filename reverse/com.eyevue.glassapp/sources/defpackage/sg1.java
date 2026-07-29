package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sg1 implements xwc {
    public final u85 a;

    @l1b
    public p85 b;

    @l1b
    public q85 c;

    public sg1(u85 u85Var) {
        this.a = u85Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$init$0(p85 p85Var) {
        return p85Var.getUnderlyingImplementation().getClass().getSimpleName();
    }

    @Override // defpackage.xwc
    public void disableSeekingOnMp3Streams() {
        p85 p85Var = this.b;
        if (p85Var == null) {
            return;
        }
        p85 underlyingImplementation = p85Var.getUnderlyingImplementation();
        if (underlyingImplementation instanceof jka) {
            ((jka) underlyingImplementation).disableSeeking();
        }
    }

    @Override // defpackage.xwc
    public long getCurrentInputPosition() {
        q85 q85Var = this.c;
        if (q85Var != null) {
            return q85Var.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // defpackage.xwc
    public void init(eg3 eg3Var, Uri uri, Map<String, List<String>> map, long j, long j2, r85 r85Var) throws IOException {
        np3 np3Var = new np3(eg3Var, j, j2);
        this.c = np3Var;
        if (this.b != null) {
            return;
        }
        p85[] p85VarArrCreateExtractors = this.a.createExtractors(uri, map);
        qk7.a aVarBuilderWithExpectedSize = qk7.builderWithExpectedSize(p85VarArrCreateExtractors.length);
        if (p85VarArrCreateExtractors.length == 1) {
            this.b = p85VarArrCreateExtractors[0];
        } else {
            for (p85 p85Var : p85VarArrCreateExtractors) {
                try {
                    if (p85Var.sniff(np3Var)) {
                        this.b = p85Var;
                        r80.checkState(true);
                        np3Var.resetPeekPosition();
                        break;
                    } else {
                        aVarBuilderWithExpectedSize.addAll((Iterable) p85Var.getSniffFailureDetails());
                        boolean z = this.b != null || np3Var.getPosition() == j;
                        r80.checkState(z);
                        np3Var.resetPeekPosition();
                    }
                } catch (EOFException unused) {
                    if (this.b != null || np3Var.getPosition() == j) {
                    }
                } catch (Throwable th) {
                    r80.checkState(this.b != null || np3Var.getPosition() == j);
                    np3Var.resetPeekPosition();
                    throw th;
                }
                r80.checkState(z);
                np3Var.resetPeekPosition();
            }
            if (this.b == null) {
                throw new q3h("None of the available extractors (" + g78.on(", ").join(dy8.transform(qk7.copyOf(p85VarArrCreateExtractors), new bn6() { // from class: rg1
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return sg1.lambda$init$0((p85) obj);
                    }
                })) + ") could read the stream.", (Uri) r80.checkNotNull(uri), aVarBuilderWithExpectedSize.build());
            }
        }
        this.b.init(r85Var);
    }

    @Override // defpackage.xwc
    public int read(jnc jncVar) throws IOException {
        return ((p85) r80.checkNotNull(this.b)).read((q85) r80.checkNotNull(this.c), jncVar);
    }

    @Override // defpackage.xwc
    public void release() {
        p85 p85Var = this.b;
        if (p85Var != null) {
            p85Var.release();
            this.b = null;
        }
        this.c = null;
    }

    @Override // defpackage.xwc
    public void seek(long j, long j2) {
        ((p85) r80.checkNotNull(this.b)).seek(j, j2);
    }
}
