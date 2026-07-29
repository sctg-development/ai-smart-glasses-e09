package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class sd8 {

    @dza
    public final KeyEvent a;

    private /* synthetic */ sd8(KeyEvent keyEvent) {
        this.a = keyEvent;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ sd8 m4324boximpl(KeyEvent keyEvent) {
        return new sd8(keyEvent);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static KeyEvent m4325constructorimpl(@dza KeyEvent keyEvent) {
        return keyEvent;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4326equalsimpl(KeyEvent keyEvent, Object obj) {
        return (obj instanceof sd8) && t08.areEqual(keyEvent, ((sd8) obj).m4330unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4327equalsimpl0(KeyEvent keyEvent, KeyEvent keyEvent2) {
        return t08.areEqual(keyEvent, keyEvent2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4328hashCodeimpl(KeyEvent keyEvent) {
        return keyEvent.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4329toStringimpl(KeyEvent keyEvent) {
        return "KeyEvent(nativeKeyEvent=" + keyEvent + ')';
    }

    public boolean equals(Object obj) {
        return m4326equalsimpl(this.a, obj);
    }

    @dza
    public final KeyEvent getNativeKeyEvent() {
        return this.a;
    }

    public int hashCode() {
        return m4328hashCodeimpl(this.a);
    }

    public String toString() {
        return m4329toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ KeyEvent m4330unboximpl() {
        return this.a;
    }
}
