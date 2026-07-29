package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public class twf extends swf {
    public final Collection<String> a;

    public twf(Collection<String> collection) {
        this.a = collection;
    }

    @kya
    public static twf create(@kya String str) {
        return new twf(Collections.singleton(str));
    }

    @Override // defpackage.swf
    public void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var) {
    }

    @Override // defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return this.a;
    }

    @kya
    public static twf create(@kya String... strArr) {
        return new twf(Arrays.asList(strArr));
    }
}
