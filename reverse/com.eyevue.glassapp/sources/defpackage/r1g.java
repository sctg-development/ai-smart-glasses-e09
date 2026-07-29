package defpackage;

import com.airbnb.lottie.LottieAnimationView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class r1g {
    public final Map<String, String> a;

    @l1b
    public final LottieAnimationView b;

    @l1b
    public final xa9 c;
    public boolean d;

    @mkh
    public r1g() {
        this.a = new HashMap();
        this.d = true;
        this.b = null;
        this.c = null;
    }

    private void invalidate() {
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        xa9 xa9Var = this.c;
        if (xa9Var != null) {
            xa9Var.invalidateSelf();
        }
    }

    public String getText(String str, String str2) {
        return getText(str2);
    }

    @fpd({fpd.a.LIBRARY})
    public final String getTextInternal(String str, String str2) {
        if (this.d && this.a.containsKey(str2)) {
            return this.a.get(str2);
        }
        String text = getText(str, str2);
        if (this.d) {
            this.a.put(str2, text);
        }
        return text;
    }

    public void invalidateAllText() {
        this.a.clear();
        invalidate();
    }

    public void invalidateText(String str) {
        this.a.remove(str);
        invalidate();
    }

    public void setCacheText(boolean z) {
        this.d = z;
    }

    public void setText(String str, String str2) {
        this.a.put(str, str2);
        invalidate();
    }

    public String getText(String str) {
        return str;
    }

    public r1g(LottieAnimationView lottieAnimationView) {
        this.a = new HashMap();
        this.d = true;
        this.b = lottieAnimationView;
        this.c = null;
    }

    public r1g(xa9 xa9Var) {
        this.a = new HashMap();
        this.d = true;
        this.c = xa9Var;
        this.b = null;
    }
}
