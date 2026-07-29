package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidAutofillType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillType.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillType_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
public final class qo {

    @dza
    public static final HashMap<xk0, String> a = pg9.hashMapOf(rtg.to(xk0.EmailAddress, o77.a), rtg.to(xk0.Username, o77.c), rtg.to(xk0.Password, "password"), rtg.to(xk0.NewUsername, o77.E), rtg.to(xk0.NewPassword, o77.F), rtg.to(xk0.PostalAddress, o77.f), rtg.to(xk0.PostalCode, o77.g), rtg.to(xk0.CreditCardNumber, o77.h), rtg.to(xk0.CreditCardSecurityCode, o77.i), rtg.to(xk0.CreditCardExpirationDate, o77.j), rtg.to(xk0.CreditCardExpirationMonth, o77.k), rtg.to(xk0.CreditCardExpirationYear, o77.l), rtg.to(xk0.CreditCardExpirationDay, o77.m), rtg.to(xk0.AddressCountry, o77.n), rtg.to(xk0.AddressRegion, o77.o), rtg.to(xk0.AddressLocality, o77.p), rtg.to(xk0.AddressStreet, o77.q), rtg.to(xk0.AddressAuxiliaryDetails, o77.r), rtg.to(xk0.PostalCodeExtended, o77.s), rtg.to(xk0.PersonFullName, o77.t), rtg.to(xk0.PersonFirstName, o77.u), rtg.to(xk0.PersonLastName, o77.v), rtg.to(xk0.PersonMiddleName, o77.w), rtg.to(xk0.PersonMiddleInitial, o77.x), rtg.to(xk0.PersonNamePrefix, o77.y), rtg.to(xk0.PersonNameSuffix, o77.z), rtg.to(xk0.PhoneNumber, o77.A), rtg.to(xk0.PhoneNumberDevice, o77.B), rtg.to(xk0.PhoneCountryCode, o77.C), rtg.to(xk0.PhoneNumberNational, o77.D), rtg.to(xk0.Gender, o77.G), rtg.to(xk0.BirthDateFull, o77.H), rtg.to(xk0.BirthDateDay, o77.I), rtg.to(xk0.BirthDateMonth, o77.J), rtg.to(xk0.BirthDateYear, o77.K), rtg.to(xk0.SmsOtpCode, o77.L));

    @o55
    private static /* synthetic */ void getAndroidAutofillTypes$annotations() {
    }

    @dza
    public static final String getAndroidType(@dza xk0 xk0Var) {
        String str = a.get(xk0Var);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }

    @o55
    public static /* synthetic */ void getAndroidType$annotations(xk0 xk0Var) {
    }
}
