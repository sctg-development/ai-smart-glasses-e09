package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qs3 implements mjd {
    public final q[] a;

    public static final class b implements mjd.a {
        public final pjd a;

        public class a implements gfh {
            public a() {
            }
        }

        /* JADX INFO: renamed from: qs3$b$b, reason: collision with other inner class name */
        public class C0618b implements gf0 {
            public C0618b() {
            }
        }

        public b(Context context) {
            this.a = new ts3(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$createRendererCapabilitiesList$0(k93 k93Var) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$createRendererCapabilitiesList$1(ada adaVar) {
        }

        @Override // mjd.a
        public qs3 createRendererCapabilitiesList() {
            return new qs3(this.a.createRenderers(x8h.createHandlerForCurrentOrMainLooper(), new a(), new C0618b(), new v5g() { // from class: rs3
                @Override // defpackage.v5g
                public final void onCues(k93 k93Var) {
                    qs3.b.lambda$createRendererCapabilitiesList$0(k93Var);
                }
            }, new xda() { // from class: ss3
                @Override // defpackage.xda
                public final void onMetadata(ada adaVar) {
                    qs3.b.lambda$createRendererCapabilitiesList$1(adaVar);
                }
            }));
        }

        public b(pjd pjdVar) {
            this.a = pjdVar;
        }
    }

    @Override // defpackage.mjd
    public s[] getRendererCapabilities() {
        s[] sVarArr = new s[this.a.length];
        int i = 0;
        while (true) {
            q[] qVarArr = this.a;
            if (i >= qVarArr.length) {
                return sVarArr;
            }
            sVarArr[i] = qVarArr[i].getCapabilities();
            i++;
        }
    }

    @Override // defpackage.mjd
    public void release() {
        for (q qVar : this.a) {
            qVar.release();
        }
    }

    @Override // defpackage.mjd
    public int size() {
        return this.a.length;
    }

    private qs3(q[] qVarArr) {
        this.a = (q[]) Arrays.copyOf(qVarArr, qVarArr.length);
        for (int i = 0; i < qVarArr.length; i++) {
            this.a[i].init(i, uic.d, v22.a);
        }
    }
}
