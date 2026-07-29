package org.apache.commons.compress.harmony.pack200;

import defpackage.j43;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import org.apache.commons.compress.harmony.pack200.MetadataBandGroup;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBandGroup extends BandSet {
    public static final int CONTEXT_CLASS = 0;
    public static final int CONTEXT_FIELD = 1;
    public static final int CONTEXT_METHOD = 2;
    public List<String> T;
    public IntList anno_N;
    public List<CPConstant<?>> caseD_KD;
    public List<CPConstant<?>> caseF_KF;
    public List<CPConstant<?>> caseI_KI;
    public List<CPConstant<?>> caseJ_KJ;
    public IntList casearray_N;
    public List<CPSignature> casec_RS;
    public List<CPUTF8> caseec_RU;
    public List<CPSignature> caseet_RS;
    public List<CPUTF8> cases_RU;
    private final int context;
    private final CpBands cpBands;
    public List<CPUTF8> name_RU;
    public List<CPUTF8> nestname_RU;
    public IntList nestpair_N;
    public List<CPSignature> nesttype_RS;
    private int numBackwardsCalls;
    public IntList pair_N;
    public IntList param_NB;
    private final String type;
    public List<CPSignature> type_RS;

    public MetadataBandGroup(String str, int i, CpBands cpBands, SegmentHeader segmentHeader, int i2) {
        super(i2, segmentHeader);
        this.numBackwardsCalls = 0;
        this.param_NB = new IntList();
        this.anno_N = new IntList();
        this.type_RS = new ArrayList();
        this.pair_N = new IntList();
        this.name_RU = new ArrayList();
        this.T = new ArrayList();
        this.caseI_KI = new ArrayList();
        this.caseD_KD = new ArrayList();
        this.caseF_KF = new ArrayList();
        this.caseJ_KJ = new ArrayList();
        this.casec_RS = new ArrayList();
        this.caseet_RS = new ArrayList();
        this.caseec_RU = new ArrayList();
        this.cases_RU = new ArrayList();
        this.casearray_N = new IntList();
        this.nesttype_RS = new ArrayList();
        this.nestpair_N = new IntList();
        this.nestname_RU = new ArrayList();
        this.type = str;
        this.cpBands = cpBands;
        this.context = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAnnotation$0(String str) {
        this.name_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAnnotation$1(String str) {
        this.nesttype_RS.add(this.cpBands.getCPSignature(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAnnotation$2(String str) {
        this.nestname_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$3(String str) {
        this.type_RS.add(this.cpBands.getCPSignature(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$4(String str) {
        this.name_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$5(String str) {
        this.nesttype_RS.add(this.cpBands.getCPSignature(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$6(String str) {
        this.nestname_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$tagListToArray$7(String str) {
        return str.charAt(0);
    }

    private String nextString(Iterator<Object> it) {
        return (String) it.next();
    }

    private void removeOnePair() {
        List<String> list = this.T;
        String strRemove = list.remove(list.size() - 1);
        strRemove.hashCode();
        int i = 0;
        switch (strRemove) {
            case "@":
                List<CPSignature> list2 = this.nesttype_RS;
                list2.remove(list2.size() - 1);
                IntList intList = this.nestpair_N;
                int iRemove = intList.remove(intList.size() - 1);
                this.numBackwardsCalls -= iRemove;
                while (i < iRemove) {
                    removeOnePair();
                    i++;
                }
                break;
            case "B":
            case "C":
            case "I":
            case "S":
            case "Z":
                List<CPConstant<?>> list3 = this.caseI_KI;
                list3.remove(list3.size() - 1);
                break;
            case "D":
                List<CPConstant<?>> list4 = this.caseD_KD;
                list4.remove(list4.size() - 1);
                break;
            case "F":
                List<CPConstant<?>> list5 = this.caseF_KF;
                list5.remove(list5.size() - 1);
                break;
            case "J":
                List<CPConstant<?>> list6 = this.caseJ_KJ;
                list6.remove(list6.size() - 1);
                break;
            case "[":
                IntList intList2 = this.casearray_N;
                int iRemove2 = intList2.remove(intList2.size() - 1);
                this.numBackwardsCalls -= iRemove2;
                while (i < iRemove2) {
                    removeOnePair();
                    i++;
                }
                break;
            case "e":
                List<CPSignature> list7 = this.caseet_RS;
                list7.remove(list7.size() - 1);
                this.caseec_RU.remove(this.caseet_RS.size() - 1);
                break;
            case "s":
                List<CPUTF8> list8 = this.cases_RU;
                list8.remove(list8.size() - 1);
                break;
        }
    }

    private int[] tagListToArray(List<String> list) {
        return list.stream().mapToInt(new ToIntFunction() { // from class: hda
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return MetadataBandGroup.lambda$tagListToArray$7((String) obj);
            }
        }).toArray();
    }

    public void addAnnotation(String str, List<String> list, List<String> list2, List<Object> list3, List<Integer> list4, List<String> list5, List<String> list6, List<Integer> list7) {
        this.type_RS.add(this.cpBands.getCPSignature(str));
        this.pair_N.add(list.size());
        list.forEach(new Consumer() { // from class: jda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addAnnotation$0((String) obj);
            }
        });
        Iterator<Object> it = list3.iterator();
        for (String str2 : list2) {
            this.T.add(str2);
            str2.hashCode();
            switch (str2) {
                case "B":
                case "C":
                case "I":
                case "S":
                case "Z":
                    this.caseI_KI.add(this.cpBands.getConstant(it.next()));
                    break;
                case "D":
                    this.caseD_KD.add(this.cpBands.getConstant(it.next()));
                    break;
                case "F":
                    this.caseF_KF.add(this.cpBands.getConstant(it.next()));
                    break;
                case "J":
                    this.caseJ_KJ.add(this.cpBands.getConstant(it.next()));
                    break;
                case "c":
                    this.casec_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    break;
                case "e":
                    this.caseet_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    this.caseec_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
                case "s":
                    this.cases_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
            }
        }
        Iterator<Integer> it2 = list4.iterator();
        while (it2.hasNext()) {
            int iIntValue = it2.next().intValue();
            this.casearray_N.add(iIntValue);
            this.numBackwardsCalls += iIntValue;
        }
        list5.forEach(new Consumer() { // from class: kda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addAnnotation$1((String) obj);
            }
        });
        list6.forEach(new Consumer() { // from class: lda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addAnnotation$2((String) obj);
            }
        });
        for (Integer num : list7) {
            this.nestpair_N.add(num.intValue());
            this.numBackwardsCalls += num.intValue();
        }
    }

    public void addParameterAnnotation(int i, int[] iArr, IntList intList, List<String> list, List<String> list2, List<String> list3, List<Object> list4, List<Integer> list5, List<String> list6, List<String> list7, List<Integer> list8) {
        this.param_NB.add(i);
        for (int i2 : iArr) {
            this.anno_N.add(i2);
        }
        this.pair_N.addAll(intList);
        list.forEach(new Consumer() { // from class: mda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addParameterAnnotation$3((String) obj);
            }
        });
        list2.forEach(new Consumer() { // from class: nda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addParameterAnnotation$4((String) obj);
            }
        });
        Iterator<Object> it = list4.iterator();
        for (String str : list3) {
            this.T.add(str);
            str.hashCode();
            switch (str) {
                case "B":
                case "C":
                case "I":
                case "S":
                case "Z":
                    this.caseI_KI.add(this.cpBands.getConstant(it.next()));
                    break;
                case "D":
                    this.caseD_KD.add(this.cpBands.getConstant(it.next()));
                    break;
                case "F":
                    this.caseF_KF.add(this.cpBands.getConstant(it.next()));
                    break;
                case "J":
                    this.caseJ_KJ.add(this.cpBands.getConstant(it.next()));
                    break;
                case "c":
                    this.casec_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    break;
                case "e":
                    this.caseet_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    this.caseec_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
                case "s":
                    this.cases_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
            }
        }
        Iterator<Integer> it2 = list5.iterator();
        while (it2.hasNext()) {
            int iIntValue = it2.next().intValue();
            this.casearray_N.add(iIntValue);
            this.numBackwardsCalls += iIntValue;
        }
        list6.forEach(new Consumer() { // from class: oda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addParameterAnnotation$5((String) obj);
            }
        });
        list7.forEach(new Consumer() { // from class: pda
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$addParameterAnnotation$6((String) obj);
            }
        });
        for (Integer num : list8) {
            this.nestpair_N.add(num.intValue());
            this.numBackwardsCalls += num.intValue();
        }
    }

    public boolean hasContent() {
        return this.type_RS.size() > 0;
    }

    public void incrementAnnoN() {
        IntList intList = this.anno_N;
        intList.increment(intList.size() - 1);
    }

    public void newEntryInAnnoN() {
        this.anno_N.add(1);
    }

    public int numBackwardsCalls() {
        return this.numBackwardsCalls;
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) throws Pack200Exception, IOException {
        String str;
        PackingUtils.log("Writing metadata band group...");
        if (hasContent()) {
            int i = this.context;
            if (i == 0) {
                str = "Class";
            } else {
                str = i == 1 ? "Field" : "Method";
            }
            if (!this.type.equals("AD")) {
                if (this.type.indexOf(80) != -1) {
                    byte[] bArrEncodeBandInt = encodeBandInt(str + j43.m + this.type + " param_NB", this.param_NB.toArray(), Codec.BYTE1);
                    outputStream.write(bArrEncodeBandInt);
                    PackingUtils.log("Wrote " + bArrEncodeBandInt.length + " bytes from " + str + j43.m + this.type + " anno_N[" + this.param_NB.size() + "]");
                }
                String str2 = str + j43.m + this.type + " anno_N";
                int[] array = this.anno_N.toArray();
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                byte[] bArrEncodeBandInt2 = encodeBandInt(str2, array, bHSDCodec);
                outputStream.write(bArrEncodeBandInt2);
                PackingUtils.log("Wrote " + bArrEncodeBandInt2.length + " bytes from " + str + j43.m + this.type + " anno_N[" + this.anno_N.size() + "]");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(j43.m);
                sb.append(this.type);
                sb.append(" type_RS");
                byte[] bArrEncodeBandInt3 = encodeBandInt(sb.toString(), cpEntryListToArray(this.type_RS), bHSDCodec);
                outputStream.write(bArrEncodeBandInt3);
                PackingUtils.log("Wrote " + bArrEncodeBandInt3.length + " bytes from " + str + j43.m + this.type + " type_RS[" + this.type_RS.size() + "]");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(j43.m);
                sb2.append(this.type);
                sb2.append(" pair_N");
                byte[] bArrEncodeBandInt4 = encodeBandInt(sb2.toString(), this.pair_N.toArray(), bHSDCodec);
                outputStream.write(bArrEncodeBandInt4);
                PackingUtils.log("Wrote " + bArrEncodeBandInt4.length + " bytes from " + str + j43.m + this.type + " pair_N[" + this.pair_N.size() + "]");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(j43.m);
                sb3.append(this.type);
                sb3.append(" name_RU");
                byte[] bArrEncodeBandInt5 = encodeBandInt(sb3.toString(), cpEntryListToArray(this.name_RU), bHSDCodec);
                outputStream.write(bArrEncodeBandInt5);
                PackingUtils.log("Wrote " + bArrEncodeBandInt5.length + " bytes from " + str + j43.m + this.type + " name_RU[" + this.name_RU.size() + "]");
            }
            byte[] bArrEncodeBandInt6 = encodeBandInt(str + j43.m + this.type + " T", tagListToArray(this.T), Codec.BYTE1);
            outputStream.write(bArrEncodeBandInt6);
            PackingUtils.log("Wrote " + bArrEncodeBandInt6.length + " bytes from " + str + j43.m + this.type + " T[" + this.T.size() + "]");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append(j43.m);
            sb4.append(this.type);
            sb4.append(" caseI_KI");
            String string = sb4.toString();
            int[] iArrCpEntryListToArray = cpEntryListToArray(this.caseI_KI);
            BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
            byte[] bArrEncodeBandInt7 = encodeBandInt(string, iArrCpEntryListToArray, bHSDCodec2);
            outputStream.write(bArrEncodeBandInt7);
            PackingUtils.log("Wrote " + bArrEncodeBandInt7.length + " bytes from " + str + j43.m + this.type + " caseI_KI[" + this.caseI_KI.size() + "]");
            StringBuilder sb5 = new StringBuilder();
            sb5.append(str);
            sb5.append(j43.m);
            sb5.append(this.type);
            sb5.append(" caseD_KD");
            byte[] bArrEncodeBandInt8 = encodeBandInt(sb5.toString(), cpEntryListToArray(this.caseD_KD), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt8);
            PackingUtils.log("Wrote " + bArrEncodeBandInt8.length + " bytes from " + str + j43.m + this.type + " caseD_KD[" + this.caseD_KD.size() + "]");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(j43.m);
            sb6.append(this.type);
            sb6.append(" caseF_KF");
            byte[] bArrEncodeBandInt9 = encodeBandInt(sb6.toString(), cpEntryListToArray(this.caseF_KF), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt9);
            PackingUtils.log("Wrote " + bArrEncodeBandInt9.length + " bytes from " + str + j43.m + this.type + " caseF_KF[" + this.caseF_KF.size() + "]");
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append(j43.m);
            sb7.append(this.type);
            sb7.append(" caseJ_KJ");
            byte[] bArrEncodeBandInt10 = encodeBandInt(sb7.toString(), cpEntryListToArray(this.caseJ_KJ), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt10);
            PackingUtils.log("Wrote " + bArrEncodeBandInt10.length + " bytes from " + str + j43.m + this.type + " caseJ_KJ[" + this.caseJ_KJ.size() + "]");
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            sb8.append(j43.m);
            sb8.append(this.type);
            sb8.append(" casec_RS");
            byte[] bArrEncodeBandInt11 = encodeBandInt(sb8.toString(), cpEntryListToArray(this.casec_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt11);
            PackingUtils.log("Wrote " + bArrEncodeBandInt11.length + " bytes from " + str + j43.m + this.type + " casec_RS[" + this.casec_RS.size() + "]");
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str);
            sb9.append(j43.m);
            sb9.append(this.type);
            sb9.append(" caseet_RS");
            byte[] bArrEncodeBandInt12 = encodeBandInt(sb9.toString(), cpEntryListToArray(this.caseet_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt12);
            PackingUtils.log("Wrote " + bArrEncodeBandInt12.length + " bytes from " + str + j43.m + this.type + " caseet_RS[" + this.caseet_RS.size() + "]");
            StringBuilder sb10 = new StringBuilder();
            sb10.append(str);
            sb10.append(j43.m);
            sb10.append(this.type);
            sb10.append(" caseec_RU");
            byte[] bArrEncodeBandInt13 = encodeBandInt(sb10.toString(), cpEntryListToArray(this.caseec_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt13);
            PackingUtils.log("Wrote " + bArrEncodeBandInt13.length + " bytes from " + str + j43.m + this.type + " caseec_RU[" + this.caseec_RU.size() + "]");
            StringBuilder sb11 = new StringBuilder();
            sb11.append(str);
            sb11.append(j43.m);
            sb11.append(this.type);
            sb11.append(" cases_RU");
            byte[] bArrEncodeBandInt14 = encodeBandInt(sb11.toString(), cpEntryListToArray(this.cases_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt14);
            PackingUtils.log("Wrote " + bArrEncodeBandInt14.length + " bytes from " + str + j43.m + this.type + " cases_RU[" + this.cases_RU.size() + "]");
            StringBuilder sb12 = new StringBuilder();
            sb12.append(str);
            sb12.append(j43.m);
            sb12.append(this.type);
            sb12.append(" casearray_N");
            byte[] bArrEncodeBandInt15 = encodeBandInt(sb12.toString(), this.casearray_N.toArray(), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt15);
            PackingUtils.log("Wrote " + bArrEncodeBandInt15.length + " bytes from " + str + j43.m + this.type + " casearray_N[" + this.casearray_N.size() + "]");
            StringBuilder sb13 = new StringBuilder();
            sb13.append(str);
            sb13.append(j43.m);
            sb13.append(this.type);
            sb13.append(" nesttype_RS");
            byte[] bArrEncodeBandInt16 = encodeBandInt(sb13.toString(), cpEntryListToArray(this.nesttype_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt16);
            PackingUtils.log("Wrote " + bArrEncodeBandInt16.length + " bytes from " + str + j43.m + this.type + " nesttype_RS[" + this.nesttype_RS.size() + "]");
            StringBuilder sb14 = new StringBuilder();
            sb14.append(str);
            sb14.append(j43.m);
            sb14.append(this.type);
            sb14.append(" nestpair_N");
            byte[] bArrEncodeBandInt17 = encodeBandInt(sb14.toString(), this.nestpair_N.toArray(), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt17);
            PackingUtils.log("Wrote " + bArrEncodeBandInt17.length + " bytes from " + str + j43.m + this.type + " nestpair_N[" + this.nestpair_N.size() + "]");
            StringBuilder sb15 = new StringBuilder();
            sb15.append(str);
            sb15.append(j43.m);
            sb15.append(this.type);
            sb15.append(" nestname_RU");
            byte[] bArrEncodeBandInt18 = encodeBandInt(sb15.toString(), cpEntryListToArray(this.nestname_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt18);
            PackingUtils.log("Wrote " + bArrEncodeBandInt18.length + " bytes from " + str + j43.m + this.type + " nestname_RU[" + this.nestname_RU.size() + "]");
        }
    }

    public void removeLatest() {
        IntList intList = this.anno_N;
        int iRemove = intList.remove(intList.size() - 1);
        for (int i = 0; i < iRemove; i++) {
            List<CPSignature> list = this.type_RS;
            list.remove(list.size() - 1);
            IntList intList2 = this.pair_N;
            int iRemove2 = intList2.remove(intList2.size() - 1);
            for (int i2 = 0; i2 < iRemove2; i2++) {
                removeOnePair();
            }
        }
    }
}
