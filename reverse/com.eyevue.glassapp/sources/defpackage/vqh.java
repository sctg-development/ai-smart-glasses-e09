package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vqh implements xpf {
    public static final int c = 1;
    public static final int d = -1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final String i = "NOTE";
    public static final String j = "STYLE";
    public final o0c a = new o0c();
    public final qqh b = new qqh();

    private static int getNextEvent(o0c o0cVar) {
        int i2 = -1;
        int position = 0;
        while (i2 == -1) {
            position = o0cVar.getPosition();
            String line = o0cVar.readLine();
            if (line == null) {
                i2 = 0;
            } else if (j.equals(line)) {
                i2 = 2;
            } else {
                i2 = line.startsWith(i) ? 1 : 3;
            }
        }
        o0cVar.setPosition(position);
        return i2;
    }

    private static void skipComment(o0c o0cVar) {
        while (!TextUtils.isEmpty(o0cVar.readLine())) {
        }
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        sqh cue;
        this.a.reset(bArr, i3 + i2);
        this.a.setPosition(i2);
        ArrayList arrayList = new ArrayList();
        try {
            wqh.validateWebvttHeaderLine(this.a);
            while (!TextUtils.isEmpty(this.a.readLine())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int nextEvent = getNextEvent(this.a);
                if (nextEvent == 0) {
                    cr8.toCuesWithTiming(new yqh(arrayList2), bVar, qu2Var);
                    return;
                }
                if (nextEvent == 1) {
                    skipComment(this.a);
                } else if (nextEvent == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.a.readLine();
                    arrayList.addAll(this.b.parseBlock(this.a));
                } else if (nextEvent == 3 && (cue = tqh.parseCue(this.a, arrayList)) != null) {
                    arrayList2.add(cue);
                }
            }
        } catch (b1c e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
