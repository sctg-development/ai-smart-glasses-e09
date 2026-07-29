package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class l8e {

    @dza
    public static final l8e a = new l8e();

    @dza
    @cb8
    public static final med b;

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        b = new med("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))") + ")[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");
    }

    private l8e() {
    }
}
