package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
public class hwc {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 4;
    public static final int d = 6;
    public static final int e = 7;
    public static final byte[] f = {BuiltinOptions.ReadVariableOptions, BuiltinOptions.RandomOptions, BuiltinOptions.VarHandleOptions, 0};
    public static final byte[] g = {BuiltinOptions.ReadVariableOptions, BuiltinOptions.RandomOptions, BuiltinOptions.HashtableImportOptions, 0};

    private hwc() {
    }

    public static byte[] a(@kya InputStream inputStream, @kya byte[] bArr) throws IOException {
        if (Arrays.equals(bArr, jt4.d(inputStream, bArr.length))) {
            return jt4.d(inputStream, iwc.b.length);
        }
        throw jt4.c("Invalid magic");
    }

    @kya
    public static t24[] b(@kya InputStream inputStream, @kya byte[] bArr, @kya byte[] bArr2, t24[] t24VarArr) throws IOException {
        if (Arrays.equals(bArr, iwc.f)) {
            if (Arrays.equals(iwc.a, bArr2)) {
                throw jt4.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return c(inputStream, bArr, t24VarArr);
        }
        if (Arrays.equals(bArr, iwc.g)) {
            return d(inputStream, bArr2, t24VarArr);
        }
        throw jt4.c("Unsupported meta version");
    }

    @kya
    public static t24[] c(@kya InputStream inputStream, @kya byte[] bArr, t24[] t24VarArr) throws IOException {
        if (!Arrays.equals(bArr, iwc.f)) {
            throw jt4.c("Unsupported meta version");
        }
        int iJ = jt4.j(inputStream);
        byte[] bArrE = jt4.e(inputStream, (int) jt4.i(inputStream), (int) jt4.i(inputStream));
        if (inputStream.read() > 0) {
            throw jt4.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            t24[] metadataForNBody = readMetadataForNBody(byteArrayInputStream, iJ, t24VarArr);
            byteArrayInputStream.close();
            return metadataForNBody;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static int computeMethodFlags(@kya t24 t24Var) {
        Iterator<Map.Entry<Integer, Integer>> it = t24Var.i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    @kya
    private static byte[] createCompressibleBody(@kya t24[] t24VarArr, @kya byte[] bArr) throws IOException {
        int i = 0;
        int iK = 0;
        for (t24 t24Var : t24VarArr) {
            iK += jt4.k(generateDexKey(t24Var.a, t24Var.b, bArr)) + 16 + (t24Var.e * 2) + t24Var.f + getMethodBitmapStorageSize(t24Var.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, iwc.c)) {
            int length = t24VarArr.length;
            while (i < length) {
                t24 t24Var2 = t24VarArr[i];
                writeLineHeader(byteArrayOutputStream, t24Var2, generateDexKey(t24Var2.a, t24Var2.b, bArr));
                writeLineData(byteArrayOutputStream, t24Var2);
                i++;
            }
        } else {
            for (t24 t24Var3 : t24VarArr) {
                writeLineHeader(byteArrayOutputStream, t24Var3, generateDexKey(t24Var3.a, t24Var3.b, bArr));
            }
            int length2 = t24VarArr.length;
            while (i < length2) {
                writeLineData(byteArrayOutputStream, t24VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw jt4.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    private static yyh createCompressibleClassSection(@kya t24[] t24VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < t24VarArr.length; i2++) {
            try {
                t24 t24Var = t24VarArr[i2];
                jt4.p(byteArrayOutputStream, i2);
                jt4.p(byteArrayOutputStream, t24Var.e);
                i = i + 4 + (t24Var.e * 2);
                writeClasses(byteArrayOutputStream, t24Var);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            yyh yyhVar = new yyh(hi5.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return yyhVar;
        }
        throw jt4.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    private static yyh createCompressibleMethodsSection(@kya t24[] t24VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < t24VarArr.length; i2++) {
            try {
                t24 t24Var = t24VarArr[i2];
                int iComputeMethodFlags = computeMethodFlags(t24Var);
                byte[] bArrCreateMethodBitmapRegion = createMethodBitmapRegion(t24Var);
                byte[] bArrCreateMethodsWithInlineCaches = createMethodsWithInlineCaches(t24Var);
                jt4.p(byteArrayOutputStream, i2);
                int length = bArrCreateMethodBitmapRegion.length + 2 + bArrCreateMethodsWithInlineCaches.length;
                jt4.q(byteArrayOutputStream, length);
                jt4.p(byteArrayOutputStream, iComputeMethodFlags);
                byteArrayOutputStream.write(bArrCreateMethodBitmapRegion);
                byteArrayOutputStream.write(bArrCreateMethodsWithInlineCaches);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            yyh yyhVar = new yyh(hi5.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return yyhVar;
        }
        throw jt4.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    private static byte[] createMethodBitmapRegion(@kya t24 t24Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            writeMethodBitmap(byteArrayOutputStream, t24Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] createMethodsWithInlineCaches(@kya t24 t24Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            writeMethodsWithInlineCaches(byteArrayOutputStream, t24Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @kya
    public static t24[] d(@kya InputStream inputStream, @kya byte[] bArr, t24[] t24VarArr) throws IOException {
        int iH = jt4.h(inputStream);
        byte[] bArrE = jt4.e(inputStream, (int) jt4.i(inputStream), (int) jt4.i(inputStream));
        if (inputStream.read() > 0) {
            throw jt4.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            t24[] metadataV002Body = readMetadataV002Body(byteArrayInputStream, bArr, iH, t24VarArr);
            byteArrayInputStream.close();
            return metadataV002Body;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @kya
    public static t24[] e(@kya InputStream inputStream, @kya byte[] bArr, @kya String str) throws IOException {
        if (!Arrays.equals(bArr, iwc.b)) {
            throw jt4.c("Unsupported version");
        }
        int iJ = jt4.j(inputStream);
        byte[] bArrE = jt4.e(inputStream, (int) jt4.i(inputStream), (int) jt4.i(inputStream));
        if (inputStream.read() > 0) {
            throw jt4.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            t24[] uncompressedBody = readUncompressedBody(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return uncompressedBody;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @kya
    private static String enforceSeparator(@kya String str, @kya String str2) {
        if ("!".equals(str2)) {
            return str.replace(j9h.c, "!");
        }
        return j9h.c.equals(str2) ? str.replace("!", j9h.c) : str;
    }

    @kya
    private static String extractKey(@kya String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(j9h.c);
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static boolean f(@kya OutputStream outputStream, @kya byte[] bArr, @kya t24[] t24VarArr) throws IOException {
        if (Arrays.equals(bArr, iwc.a)) {
            writeProfileForS(outputStream, t24VarArr);
            return true;
        }
        if (Arrays.equals(bArr, iwc.b)) {
            writeProfileForP(outputStream, t24VarArr);
            return true;
        }
        if (Arrays.equals(bArr, iwc.d)) {
            writeProfileForO(outputStream, t24VarArr);
            return true;
        }
        if (Arrays.equals(bArr, iwc.c)) {
            writeProfileForO_MR1(outputStream, t24VarArr);
            return true;
        }
        if (!Arrays.equals(bArr, iwc.e)) {
            return false;
        }
        writeProfileForN(outputStream, t24VarArr);
        return true;
    }

    @l1b
    private static t24 findByDexName(@kya t24[] t24VarArr, @kya String str) {
        if (t24VarArr.length <= 0) {
            return null;
        }
        String strExtractKey = extractKey(str);
        for (int i = 0; i < t24VarArr.length; i++) {
            if (t24VarArr[i].b.equals(strExtractKey)) {
                return t24VarArr[i];
            }
        }
        return null;
    }

    public static void g(@kya OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f);
        outputStream.write(bArr);
    }

    @kya
    private static String generateDexKey(@kya String str, @kya String str2, @kya byte[] bArr) {
        String strA = iwc.a(bArr);
        if (str.length() <= 0) {
            return enforceSeparator(str2, strA);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(j9h.c)) {
            return enforceSeparator(str2, strA);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + iwc.a(bArr) + str2;
    }

    private static int getMethodBitmapStorageSize(int i) {
        return roundUpToByte(i * 2) / 8;
    }

    private static int methodFlagBitmapIndex(int i, int i2, int i3) {
        if (i == 1) {
            throw jt4.c("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw jt4.c("Unexpected flag: " + i);
    }

    private static int[] readClasses(@kya InputStream inputStream, int i) throws IOException {
        int[] iArr = new int[i];
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += jt4.h(inputStream);
            iArr[i2] = iH;
        }
        return iArr;
    }

    private static int readFlagsFromBitmap(@kya BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(methodFlagBitmapIndex(2, i, i2)) ? 2 : 0;
        return bitSet.get(methodFlagBitmapIndex(4, i, i2)) ? i3 | 4 : i3;
    }

    private static void readHotMethodRegion(@kya InputStream inputStream, @kya t24 t24Var) throws IOException {
        int iAvailable = inputStream.available() - t24Var.f;
        int iH = 0;
        while (inputStream.available() > iAvailable) {
            iH += jt4.h(inputStream);
            t24Var.i.put(Integer.valueOf(iH), 1);
            for (int iH2 = jt4.h(inputStream); iH2 > 0; iH2--) {
                skipInlineCache(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw jt4.c("Read too much data during profile line parse");
        }
    }

    @kya
    private static t24[] readMetadataForNBody(@kya InputStream inputStream, int i, t24[] t24VarArr) throws IOException {
        if (inputStream.available() == 0) {
            return new t24[0];
        }
        if (i != t24VarArr.length) {
            throw jt4.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = jt4.h(inputStream);
            iArr[i2] = jt4.h(inputStream);
            strArr[i2] = jt4.f(inputStream, iH);
        }
        for (int i3 = 0; i3 < i; i3++) {
            t24 t24Var = t24VarArr[i3];
            if (!t24Var.b.equals(strArr[i3])) {
                throw jt4.c("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            t24Var.e = i4;
            t24Var.h = readClasses(inputStream, i4);
        }
        return t24VarArr;
    }

    @kya
    private static t24[] readMetadataV002Body(@kya InputStream inputStream, @kya byte[] bArr, int i, t24[] t24VarArr) throws IOException {
        if (inputStream.available() == 0) {
            return new t24[0];
        }
        if (i != t24VarArr.length) {
            throw jt4.c("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            jt4.h(inputStream);
            String strF = jt4.f(inputStream, jt4.h(inputStream));
            long jI = jt4.i(inputStream);
            int iH = jt4.h(inputStream);
            t24 t24VarFindByDexName = findByDexName(t24VarArr, strF);
            if (t24VarFindByDexName == null) {
                throw jt4.c("Missing profile key: " + strF);
            }
            t24VarFindByDexName.d = jI;
            int[] classes = readClasses(inputStream, iH);
            if (Arrays.equals(bArr, iwc.e)) {
                t24VarFindByDexName.e = iH;
                t24VarFindByDexName.h = classes;
            }
        }
        return t24VarArr;
    }

    private static void readMethodBitmap(@kya InputStream inputStream, @kya t24 t24Var) throws IOException {
        BitSet bitSetValueOf = BitSet.valueOf(jt4.d(inputStream, jt4.a(t24Var.g * 2)));
        int i = 0;
        while (true) {
            int i2 = t24Var.g;
            if (i >= i2) {
                return;
            }
            int flagsFromBitmap = readFlagsFromBitmap(bitSetValueOf, i, i2);
            if (flagsFromBitmap != 0) {
                Integer num = t24Var.i.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                t24Var.i.put(Integer.valueOf(i), Integer.valueOf(flagsFromBitmap | num.intValue()));
            }
            i++;
        }
    }

    @kya
    private static t24[] readUncompressedBody(@kya InputStream inputStream, @kya String str, int i) throws IOException {
        if (inputStream.available() == 0) {
            return new t24[0];
        }
        t24[] t24VarArr = new t24[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = jt4.h(inputStream);
            int iH2 = jt4.h(inputStream);
            t24VarArr[i2] = new t24(str, jt4.f(inputStream, iH), jt4.i(inputStream), 0L, iH2, (int) jt4.i(inputStream), (int) jt4.i(inputStream), new int[iH2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            t24 t24Var = t24VarArr[i3];
            readHotMethodRegion(inputStream, t24Var);
            t24Var.h = readClasses(inputStream, t24Var.e);
            readMethodBitmap(inputStream, t24Var);
        }
        return t24VarArr;
    }

    private static int roundUpToByte(int i) {
        return (i + 7) & (-8);
    }

    private static void setMethodBitmapBit(@kya byte[] bArr, int i, int i2, @kya t24 t24Var) {
        int iMethodFlagBitmapIndex = methodFlagBitmapIndex(i, i2, t24Var.g);
        int i3 = iMethodFlagBitmapIndex / 8;
        bArr[i3] = (byte) ((1 << (iMethodFlagBitmapIndex % 8)) | bArr[i3]);
    }

    private static void skipInlineCache(@kya InputStream inputStream) throws IOException {
        jt4.h(inputStream);
        int iJ = jt4.j(inputStream);
        if (iJ == 6 || iJ == 7) {
            return;
        }
        while (iJ > 0) {
            jt4.j(inputStream);
            for (int iJ2 = jt4.j(inputStream); iJ2 > 0; iJ2--) {
                jt4.h(inputStream);
            }
            iJ--;
        }
    }

    private static void writeClasses(@kya OutputStream outputStream, @kya t24 t24Var) throws IOException {
        int[] iArr = t24Var.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            jt4.p(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    private static yyh writeDexFileSection(@kya t24[] t24VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            jt4.p(byteArrayOutputStream, t24VarArr.length);
            int i = 2;
            for (t24 t24Var : t24VarArr) {
                jt4.q(byteArrayOutputStream, t24Var.c);
                jt4.q(byteArrayOutputStream, t24Var.d);
                jt4.q(byteArrayOutputStream, t24Var.g);
                String strGenerateDexKey = generateDexKey(t24Var.a, t24Var.b, iwc.a);
                int iK = jt4.k(strGenerateDexKey);
                jt4.p(byteArrayOutputStream, iK);
                i = i + 14 + iK;
                jt4.n(byteArrayOutputStream, strGenerateDexKey);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                yyh yyhVar = new yyh(hi5.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return yyhVar;
            }
            throw jt4.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void writeLineData(@kya OutputStream outputStream, @kya t24 t24Var) throws IOException {
        writeMethodsWithInlineCaches(outputStream, t24Var);
        writeClasses(outputStream, t24Var);
        writeMethodBitmap(outputStream, t24Var);
    }

    private static void writeLineHeader(@kya OutputStream outputStream, @kya t24 t24Var, @kya String str) throws IOException {
        jt4.p(outputStream, jt4.k(str));
        jt4.p(outputStream, t24Var.e);
        jt4.q(outputStream, t24Var.f);
        jt4.q(outputStream, t24Var.c);
        jt4.q(outputStream, t24Var.g);
        jt4.n(outputStream, str);
    }

    private static void writeMethodBitmap(@kya OutputStream outputStream, @kya t24 t24Var) throws IOException {
        byte[] bArr = new byte[getMethodBitmapStorageSize(t24Var.g)];
        for (Map.Entry<Integer, Integer> entry : t24Var.i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                setMethodBitmapBit(bArr, 2, iIntValue, t24Var);
            }
            if ((iIntValue2 & 4) != 0) {
                setMethodBitmapBit(bArr, 4, iIntValue, t24Var);
            }
        }
        outputStream.write(bArr);
    }

    private static void writeMethodsWithInlineCaches(@kya OutputStream outputStream, @kya t24 t24Var) throws IOException {
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : t24Var.i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                jt4.p(outputStream, iIntValue - i);
                jt4.p(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    private static void writeProfileForN(@kya OutputStream outputStream, @kya t24[] t24VarArr) throws IOException {
        jt4.p(outputStream, t24VarArr.length);
        for (t24 t24Var : t24VarArr) {
            String strGenerateDexKey = generateDexKey(t24Var.a, t24Var.b, iwc.e);
            jt4.p(outputStream, jt4.k(strGenerateDexKey));
            jt4.p(outputStream, t24Var.i.size());
            jt4.p(outputStream, t24Var.h.length);
            jt4.q(outputStream, t24Var.c);
            jt4.n(outputStream, strGenerateDexKey);
            Iterator<Integer> it = t24Var.i.keySet().iterator();
            while (it.hasNext()) {
                jt4.p(outputStream, it.next().intValue());
            }
            for (int i : t24Var.h) {
                jt4.p(outputStream, i);
            }
        }
    }

    private static void writeProfileForO(@kya OutputStream outputStream, @kya t24[] t24VarArr) throws IOException {
        jt4.r(outputStream, t24VarArr.length);
        for (t24 t24Var : t24VarArr) {
            int size = t24Var.i.size() * 4;
            String strGenerateDexKey = generateDexKey(t24Var.a, t24Var.b, iwc.d);
            jt4.p(outputStream, jt4.k(strGenerateDexKey));
            jt4.p(outputStream, t24Var.h.length);
            jt4.q(outputStream, size);
            jt4.q(outputStream, t24Var.c);
            jt4.n(outputStream, strGenerateDexKey);
            Iterator<Integer> it = t24Var.i.keySet().iterator();
            while (it.hasNext()) {
                jt4.p(outputStream, it.next().intValue());
                jt4.p(outputStream, 0);
            }
            for (int i : t24Var.h) {
                jt4.p(outputStream, i);
            }
        }
    }

    private static void writeProfileForO_MR1(@kya OutputStream outputStream, @kya t24[] t24VarArr) throws IOException {
        byte[] bArrCreateCompressibleBody = createCompressibleBody(t24VarArr, iwc.c);
        jt4.r(outputStream, t24VarArr.length);
        jt4.m(outputStream, bArrCreateCompressibleBody);
    }

    private static void writeProfileForP(@kya OutputStream outputStream, @kya t24[] t24VarArr) throws IOException {
        byte[] bArrCreateCompressibleBody = createCompressibleBody(t24VarArr, iwc.b);
        jt4.r(outputStream, t24VarArr.length);
        jt4.m(outputStream, bArrCreateCompressibleBody);
    }

    private static void writeProfileForS(@kya OutputStream outputStream, @kya t24[] t24VarArr) throws IOException {
        writeProfileSections(outputStream, t24VarArr);
    }

    private static void writeProfileSections(@kya OutputStream outputStream, @kya t24[] t24VarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(writeDexFileSection(t24VarArr));
        arrayList.add(createCompressibleClassSection(t24VarArr));
        arrayList.add(createCompressibleMethodsSection(t24VarArr));
        long length2 = ((long) iwc.a.length) + ((long) f.length) + 4 + ((long) (arrayList.size() * 16));
        jt4.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            yyh yyhVar = (yyh) arrayList.get(i);
            jt4.q(outputStream, yyhVar.a.getValue());
            jt4.q(outputStream, length2);
            if (yyhVar.d) {
                byte[] bArr = yyhVar.c;
                long length3 = bArr.length;
                byte[] bArrB = jt4.b(bArr);
                arrayList2.add(bArrB);
                jt4.q(outputStream, bArrB.length);
                jt4.q(outputStream, length3);
                length = bArrB.length;
            } else {
                arrayList2.add(yyhVar.c);
                jt4.q(outputStream, yyhVar.c.length);
                jt4.q(outputStream, 0L);
                length = yyhVar.c.length;
            }
            length2 += (long) length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }
}
