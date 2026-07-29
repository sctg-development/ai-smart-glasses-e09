package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import com.arthenica.ffmpegkit.MediaInformation;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e43 {
    public static final jf3 a = new u78().configureWith(hh0.b).ignoreNullValues(true).build();

    public interface a<T> {
        T parse(@kya JsonReader jsonReader) throws IOException;
    }

    @kya
    private static t33.f.a parseApp(@kya JsonReader jsonReader) throws IOException {
        t33.f.a.AbstractC0666a abstractC0666aBuilder = t33.f.a.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "identifier":
                    abstractC0666aBuilder.setIdentifier(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0666aBuilder.setDevelopmentPlatform(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0666aBuilder.setDevelopmentPlatformVersion(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0666aBuilder.setVersion(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0666aBuilder.setInstallationUuid(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0666aBuilder.setDisplayVersion(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0666aBuilder.build();
    }

    @kya
    private static t33.a parseAppExitInfo(@kya JsonReader jsonReader) throws IOException {
        t33.a.b bVarBuilder = t33.a.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVarBuilder.setBuildIdMappingForArch(parseArray(jsonReader, new a() { // from class: w33
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseBuildIdMappingForArch(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    bVarBuilder.setPid(jsonReader.nextInt());
                    break;
                case "pss":
                    bVarBuilder.setPss(jsonReader.nextLong());
                    break;
                case "rss":
                    bVarBuilder.setRss(jsonReader.nextLong());
                    break;
                case "timestamp":
                    bVarBuilder.setTimestamp(jsonReader.nextLong());
                    break;
                case "processName":
                    bVarBuilder.setProcessName(jsonReader.nextString());
                    break;
                case "reasonCode":
                    bVarBuilder.setReasonCode(jsonReader.nextInt());
                    break;
                case "traceFile":
                    bVarBuilder.setTraceFile(jsonReader.nextString());
                    break;
                case "importance":
                    bVarBuilder.setImportance(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarBuilder.build();
    }

    @kya
    private static <T> List<T> parseArray(@kya JsonReader jsonReader, @kya a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.parse(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.a.AbstractC0664a parseBuildIdMappingForArch(@kya JsonReader jsonReader) throws IOException {
        t33.a.AbstractC0664a.AbstractC0665a abstractC0665aBuilder = t33.a.AbstractC0664a.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "libraryName":
                    abstractC0665aBuilder.setLibraryName(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC0665aBuilder.setArch(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC0665aBuilder.setBuildId(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0665aBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.d parseCustomAttribute(@kya JsonReader jsonReader) throws IOException {
        t33.d.a aVarBuilder = t33.d.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("key")) {
                aVarBuilder.setKey(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarBuilder.setValue(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.f.c parseDevice(@kya JsonReader jsonReader) throws IOException {
        t33.f.c.a aVarBuilder = t33.f.c.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "simulator":
                    aVarBuilder.setSimulator(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarBuilder.setManufacturer(jsonReader.nextString());
                    break;
                case "ram":
                    aVarBuilder.setRam(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarBuilder.setArch(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarBuilder.setDiskSpace(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarBuilder.setCores(jsonReader.nextInt());
                    break;
                case "model":
                    aVarBuilder.setModel(jsonReader.nextString());
                    break;
                case "state":
                    aVarBuilder.setState(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarBuilder.setModelClass(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.f.d parseEvent(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.b bVarBuilder = t33.f.d.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "device":
                    bVarBuilder.setDevice(parseEventDevice(jsonReader));
                    break;
                case "rollouts":
                    bVarBuilder.setRollouts(parseEventRolloutsState(jsonReader));
                    break;
                case "app":
                    bVarBuilder.setApp(parseEventApp(jsonReader));
                    break;
                case "log":
                    bVarBuilder.setLog(parseEventLog(jsonReader));
                    break;
                case "type":
                    bVarBuilder.setType(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarBuilder.setTimestamp(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarBuilder.build();
    }

    @kya
    private static t33.f.d.a parseEventApp(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.AbstractC0668a abstractC0668aBuilder = t33.f.d.a.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC0668aBuilder.setAppProcessDetails(parseArray(jsonReader, new a() { // from class: y33
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseProcessDetails(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC0668aBuilder.setBackground(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0668aBuilder.setExecution(parseEventExecution(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0668aBuilder.setInternalKeys(parseArray(jsonReader, new a() { // from class: x33
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseCustomAttribute(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0668aBuilder.setCustomAttributes(parseArray(jsonReader, new a() { // from class: x33
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseCustomAttribute(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0668aBuilder.setUiOrientation(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC0668aBuilder.setCurrentProcessDetails(parseProcessDetails(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0668aBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.f.d.a.b.AbstractC0669a parseEventBinaryImage(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.b.AbstractC0669a.AbstractC0670a abstractC0670aBuilder = t33.f.d.a.b.AbstractC0669a.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "name":
                    abstractC0670aBuilder.setName(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0670aBuilder.setSize(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0670aBuilder.setUuidFromUtf8Bytes(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0670aBuilder.setBaseAddress(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0670aBuilder.build();
    }

    @kya
    private static t33.f.d.c parseEventDevice(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.c.a aVarBuilder = t33.f.d.c.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "batteryLevel":
                    aVarBuilder.setBatteryLevel(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarBuilder.setBatteryVelocity(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarBuilder.setOrientation(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarBuilder.setDiskUsed(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarBuilder.setRamUsed(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarBuilder.setProximityOn(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.f.d.a.b parseEventExecution(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.b.AbstractC0671b abstractC0671bBuilder = t33.f.d.a.b.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0671bBuilder.setAppExitInfo(parseAppExitInfo(jsonReader));
                    break;
                case "threads":
                    abstractC0671bBuilder.setThreads(parseArray(jsonReader, new a() { // from class: a43
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseEventThread(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0671bBuilder.setSignal(parseEventSignal(jsonReader));
                    break;
                case "binaries":
                    abstractC0671bBuilder.setBinaries(parseArray(jsonReader, new a() { // from class: b43
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseEventBinaryImage(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0671bBuilder.setException(parseEventExecutionException(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0671bBuilder.build();
    }

    @kya
    private static t33.f.d.a.b.c parseEventExecutionException(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.b.c.AbstractC0672a abstractC0672aBuilder = t33.f.d.a.b.c.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0672aBuilder.setFrames(parseArray(jsonReader, new v33()));
                    break;
                case "reason":
                    abstractC0672aBuilder.setReason(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0672aBuilder.setType(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0672aBuilder.setCausedBy(parseEventExecutionException(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0672aBuilder.setOverflowCount(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0672aBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.f.d.a.b.e.AbstractC0676b parseEventFrame(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a abstractC0677aBuilder = t33.f.d.a.b.e.AbstractC0676b.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "offset":
                    abstractC0677aBuilder.setOffset(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0677aBuilder.setSymbol(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0677aBuilder.setPc(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0677aBuilder.setFile(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0677aBuilder.setImportance(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0677aBuilder.build();
    }

    @kya
    private static t33.f.d.AbstractC0679d parseEventLog(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.AbstractC0679d.a aVarBuilder = t33.f.d.AbstractC0679d.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                aVarBuilder.setContent(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.f.d.e parseEventRolloutsAssignment(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.e.a aVarBuilder = t33.f.d.e.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "parameterKey":
                    aVarBuilder.setParameterKey(jsonReader.nextString());
                    break;
                case "templateVersion":
                    aVarBuilder.setTemplateVersion(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    aVarBuilder.setRolloutVariant(parseRolloutAssignmentRolloutVariant(jsonReader));
                    break;
                case "parameterValue":
                    aVarBuilder.setParameterValue(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.f.d.AbstractC0680f parseEventRolloutsState(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.AbstractC0680f.a aVarBuilder = t33.f.d.AbstractC0680f.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("assignments")) {
                aVarBuilder.setRolloutAssignments(parseArray(jsonReader, new a() { // from class: d43
                    @Override // e43.a
                    public final Object parse(JsonReader jsonReader2) {
                        return e43.parseEventRolloutsAssignment(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.f.d.a.b.AbstractC0673d parseEventSignal(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.b.AbstractC0673d.AbstractC0674a abstractC0674aBuilder = t33.f.d.a.b.AbstractC0673d.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "address":
                    abstractC0674aBuilder.setAddress(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0674aBuilder.setCode(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0674aBuilder.setName(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0674aBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.f.d.a.b.e parseEventThread(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.b.e.AbstractC0675a abstractC0675aBuilder = t33.f.d.a.b.e.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0675aBuilder.setFrames(parseArray(jsonReader, new v33()));
                    break;
                case "name":
                    abstractC0675aBuilder.setName(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0675aBuilder.setImportance(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0675aBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.e.b parseFile(@kya JsonReader jsonReader) throws IOException {
        t33.e.b.a aVarBuilder = t33.e.b.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals(MediaInformation.KEY_FILENAME)) {
                aVarBuilder.setFilename(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarBuilder.setContents(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.e parseNdkPayload(@kya JsonReader jsonReader) throws IOException {
        t33.e.a aVarBuilder = t33.e.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("files")) {
                aVarBuilder.setFiles(parseArray(jsonReader, new a() { // from class: c43
                    @Override // e43.a
                    public final Object parse(JsonReader jsonReader2) {
                        return e43.parseFile(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarBuilder.setOrgId(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.f.e parseOs(@kya JsonReader jsonReader) throws IOException {
        t33.f.e.a aVarBuilder = t33.f.e.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildVersion":
                    aVarBuilder.setBuildVersion(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarBuilder.setJailbroken(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarBuilder.setVersion(jsonReader.nextString());
                    break;
                case "platform":
                    aVarBuilder.setPlatform(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static t33.f.d.a.c parseProcessDetails(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.a.c.AbstractC0678a abstractC0678aBuilder = t33.f.d.a.c.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "pid":
                    abstractC0678aBuilder.setPid(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC0678aBuilder.setProcessName(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC0678aBuilder.setDefaultProcess(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC0678aBuilder.setImportance(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0678aBuilder.build();
    }

    @kya
    private static t33 parseReport(@kya JsonReader jsonReader) throws IOException {
        t33.c cVarBuilder = t33.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "ndkPayload":
                    cVarBuilder.setNdkPayload(parseNdkPayload(jsonReader));
                    break;
                case "sdkVersion":
                    cVarBuilder.setSdkVersion(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    cVarBuilder.setAppQualitySessionId(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    cVarBuilder.setAppExitInfo(parseAppExitInfo(jsonReader));
                    break;
                case "buildVersion":
                    cVarBuilder.setBuildVersion(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    cVarBuilder.setFirebaseAuthenticationToken(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    cVarBuilder.setGmpAppId(jsonReader.nextString());
                    break;
                case "installationUuid":
                    cVarBuilder.setInstallationUuid(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    cVarBuilder.setFirebaseInstallationId(jsonReader.nextString());
                    break;
                case "platform":
                    cVarBuilder.setPlatform(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    cVarBuilder.setDisplayVersion(jsonReader.nextString());
                    break;
                case "session":
                    cVarBuilder.setSession(parseSession(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return cVarBuilder.build();
    }

    @kya
    private static t33.f.d.e.b parseRolloutAssignmentRolloutVariant(@kya JsonReader jsonReader) throws IOException {
        t33.f.d.e.b.a aVarBuilder = t33.f.d.e.b.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals(esd.b)) {
                aVarBuilder.setVariantId(jsonReader.nextString());
            } else if (strNextName.equals(esd.a)) {
                aVarBuilder.setRolloutId(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    private static t33.f parseSession(@kya JsonReader jsonReader) throws IOException {
        t33.f.b bVarBuilder = t33.f.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "startedAt":
                    bVarBuilder.setStartedAt(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    bVarBuilder.setAppQualitySessionId(jsonReader.nextString());
                    break;
                case "identifier":
                    bVarBuilder.setIdentifierFromUtf8Bytes(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarBuilder.setEndedAt(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarBuilder.setDevice(parseDevice(jsonReader));
                    break;
                case "events":
                    bVarBuilder.setEvents(parseArray(jsonReader, new a() { // from class: z33
                        @Override // e43.a
                        public final Object parse(JsonReader jsonReader2) {
                            return e43.parseEvent(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarBuilder.setOs(parseOs(jsonReader));
                    break;
                case "app":
                    bVarBuilder.setApp(parseApp(jsonReader));
                    break;
                case "user":
                    bVarBuilder.setUser(parseUser(jsonReader));
                    break;
                case "generator":
                    bVarBuilder.setGenerator(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarBuilder.setCrashed(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarBuilder.setGeneratorType(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarBuilder.build();
    }

    @kya
    private static t33.f.AbstractC0681f parseUser(@kya JsonReader jsonReader) throws IOException {
        t33.f.AbstractC0681f.a aVarBuilder = t33.f.AbstractC0681f.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                aVarBuilder.setIdentifier(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarBuilder.build();
    }

    @kya
    public t33.a applicationExitInfoFromJson(@kya String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                t33.a appExitInfo = parseAppExitInfo(jsonReader);
                jsonReader.close();
                return appExitInfo;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @kya
    public String applicationExitInfoToJson(@kya t33.a aVar) {
        return a.encode(aVar);
    }

    @kya
    public t33.f.d eventFromJson(@kya String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                t33.f.d event = parseEvent(jsonReader);
                jsonReader.close();
                return event;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @kya
    public String eventToJson(@kya t33.f.d dVar) {
        return a.encode(dVar);
    }

    @kya
    public t33 reportFromJson(@kya String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                t33 report = parseReport(jsonReader);
                jsonReader.close();
                return report;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @kya
    public String reportToJson(@kya t33 t33Var) {
        return a.encode(t33Var);
    }
}
