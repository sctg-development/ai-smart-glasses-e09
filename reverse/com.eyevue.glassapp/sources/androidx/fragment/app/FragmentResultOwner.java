package androidx.fragment.app;

import android.os.Bundle;
import defpackage.js8;
import defpackage.kya;

/* JADX INFO: loaded from: classes3.dex */
public interface FragmentResultOwner {
    void clearFragmentResult(@kya String str);

    void clearFragmentResultListener(@kya String str);

    void setFragmentResult(@kya String str, @kya Bundle bundle);

    void setFragmentResultListener(@kya String str, @kya js8 js8Var, @kya FragmentResultListener fragmentResultListener);
}
