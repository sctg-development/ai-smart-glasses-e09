# 📋 Reverse Engineering du Protocole BLE et des Fonctions IA des Lunettes Eyevue
## Application : Eyevue Glass App (v1.0.65-gp)

**Auteur :** Ronan Le Meillat
**Date :** 16/07/2026
**Version :** 1.0
**Statut :** Document technique détaillé, vérifié directement contre le code source décompilé.

---

## 📚 Table des Matières
1. [Introduction](#1-introduction)
2. [Méthodologie](#2-méthodologie)
3. [UUIDs et Services BLE](#3-uuids-et-services-ble)
4. [Structure du Protocole de Communication](#4-structure-du-protocole-de-communication)
5. [Algorithme de CRC](#5-algorithme-de-crc)
6. [Commandes et Codes d'Opération](#6-commandes-et-codes-dopération)
7. [Structures de Données (Beans)](#7-structures-de-données-beans)
8. [Gestion de la Connexion BLE](#8-gestion-de-la-connexion-ble)
9. [Transfert de Fichiers et Mise à Jour OTA](#9-transfert-de-fichiers-et-mise-à-jour-ota)
10. [Assistant Vocal et Fonctions IA « Hi Luma »](#10-assistant-vocal-et-fonctions-ia--hi-luma-)
11. [Exemples de Communication Complets](#11-exemples-de-communication-complets)
12. [Séquences Typiques](#12-séquences-typiques)
13. [Conclusion et Recommandations](#13-conclusion-et-recommandations)
14. [📋 Tableau Complet des Commandes](#14--tableau-complet-des-commandes)
15. [🔬 Validation Terrain (Capture sur Matériel Réel)](#15--validation-terrain-capture-sur-matériel-réel)
16. [📚 Annexes](#16--annexes)

---

## 1. Introduction

### 1.1 Contexte
L'application Eyevue Glass App (version 1.0.65-gp) est une application Android conçue pour communiquer avec des lunettes connectées « Smart Glasses E09 » via Bluetooth Low Energy (BLE). Elle intègre un assistant vocal réveillable par une commande vocale (« Hi Luma ») permettant de prendre des photos, de les décrire, de passer des appels, de décrocher, de raccrocher, etc.

### 1.2 Objectif
Ce document présente les résultats d'un reverse engineering du protocole de communication BLE utilisé par l'application Eyevue Glass App, ainsi que des fonctions d'intelligence artificielle (assistant vocal, description de photos) qui s'appuient sur ce protocole. Chaque affirmation est étayée par des extraits de code source et des références précises aux fichiers analysés.

### 1.3 Portée
Ce document couvre les UUIDs, la structure du protocole, l'algorithme de CRC, les commandes et leurs paramètres, les structures de données (Beans), la gestion de la connexion BLE, le transfert de fichiers, la mise à jour OTA, l'assistant vocal et son architecture IA complète (backend cloud, protocole WebSocket, flux photo et vocal), et des exemples concrets de trames.

### 1.4 Fonctionnalités Clés de l'Assistant Vocal
D'après l'usage réel des lunettes et l'analyse du code (voir §10), l'assistant vocal permet :
- Prendre des photos et les décrire (capture BLE + description par un service d'IA cloud, §10.6)
- Répondre aux questions par la voix, en duplex (conversation continue, §10.7)
- Passer, décrocher et raccrocher des appels
- Contrôler la lecture de musique
- Répondre à des commandes vocales et à un mot de réveil (« wake word »)

---

## 2. Méthodologie

### 2.1 Outils Utilisés
- JADX : décompilation de l'APK en code Java
- Analyse manuelle : lecture et compréhension du code source
- Documentation systématique : chaque découverte est validée par le code

### 2.2 Convention de Référence
Chaque affirmation suit le format Affirmation / Source / Extrait de Code / Analyse. Les extraits de code sont recopiés **verbatim** depuis les sources décompilées sauf mention contraire explicite (auquel cas ils sont marqués « pseudo-code » ou « reconstruction »).

### 2.3 Périmètre de l'analyse
L'ensemble des fichiers du paquet `bluetooth/` a été lu intégralement, notamment `BlueConstant.java`, `Datagram.java`, `LeHeader.java`, `SppHeader.java`, `Command.java`, `FileDatagram.java`, `FileHeader.java`, les 21 classes de `bluetooth/beans/`, `BleCore.java`, `BluetoothCore.java`, `SendCommandViaBle.java`, `FunctionCore.java`, `ModBleResponse.java`, `ModResponse.java`, `ModUtils.java`, `DeviceCapability.java`, `DeviceCapabilityParser.java`, ainsi que la pile OTA (`bluetooth/ota/**`).

Pour la partie IA (§10), ont également été lus intégralement : `helper/AiWebSocketManager.java`, `services/EyevueAiService.java`, `view/ai/EyevueAiFragment.java`, `helper/stream/AiAudioManager.java`, `helper/stream/AiMp3NewPlayerThread.java`, `helper/stream/AudioHeaderExtractor.java`, les Beans `com/eyevue/common/bean/ai/*` et `AITransBean.java`, la base `database/aichat/*`, le SDK `com/iflytek/aikit/core/AiHelper.java` et la démo `com/platon/offlinesdk/ivw/IVWActivity.java`, ainsi que les constantes de configuration (`defpackage/f00.java`) et le client WebSocket vendorisé (`defpackage/lph.java`).

---

## 3. UUIDs et Services BLE

### 3.1 Service Principal et Caractéristiques

📌 **Affirmation** : Le protocole BLE des lunettes Eyevue utilise un service personnalisé avec l'UUID `0000aa12-0000-1000-8000-00805F9B34FB`.

📄 **Source** : [BlueConstant.java:26](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java)

💻 **Extrait de Code** :
```java
public static final UUID UUID_SERVICE = UUID.fromString("0000aa12-0000-1000-8000-00805F9B34FB");
```

🔍 **Analyse** : Cette constante définit le service BLE principal utilisé pour la communication avec les lunettes. C'est le service que l'application découvre lors de la connexion.

---

📌 **Affirmation** : Le service principal contient trois caractéristiques : écriture de commandes, notification de commandes, et notification photo.

📄 **Source** : [BlueConstant.java:27-29](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java)

💻 **Extrait de Code** :
```java
public static final UUID UUID_CMD_WRITE = UUID.fromString("0000aa13-0000-1000-8000-00805F9B34FB");
public static final UUID UUID_CMD_NOTIFY = UUID.fromString("0000aa14-0000-1000-8000-00805F9B34FB");
public static final UUID UUID_PHOTO_NOTIFY = UUID.fromString("0000aa15-0000-1000-8000-00805F9B34FB");
```

🔍 **Analyse** :
- `UUID_CMD_WRITE` : utilisée pour envoyer des commandes aux lunettes.
- `UUID_CMD_NOTIFY` : utilisée pour recevoir les réponses/notifications de commandes générales.
- `UUID_PHOTO_NOTIFY` : utilisée spécifiquement pour recevoir les données de transfert de fichiers (photos, mais aussi — voir §10 — les flux audio liés à l'assistant vocal, qui réutilisent les mêmes codes de commande).

---

📌 **Affirmation** : Le protocole utilise également le Client Characteristic Configuration UUID standard `00002902-0000-1000-8000-00805f9b34fb` pour configurer les notifications.

📄 **Source** : [BlueConstant.java:30](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java)

💻 **Extrait de Code** :
```java
public static final UUID UUID_2902 = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
```

🔍 **Analyse** : UUID standard BLE pour activer/désactiver les notifications sur une caractéristique.

---

### 3.2 UUIDs de Profils Standards

📌 **Affirmation** : L'application référence également les profils Bluetooth classiques SPP, HFP et A2DP.

📄 **Source** : [BlueConstant.java:31-33](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java)

💻 **Extrait de Code** :
```java
public static final UUID UUID_SPP = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");
public static final UUID UUID_HFP = UUID.fromString("0000111e-0000-1000-8000-00805f9b34fb");
public static final UUID UUID_A2DP = UUID.fromString("0000110b-0000-1000-8000-00805f9b34fb");
```

🔍 **Analyse** :
- SPP (Serial Port Profile) : communication série Bluetooth classique.
- HFP (Hands-Free Profile) : appels téléphoniques (mains libres).
- A2DP (Advanced Audio Distribution Profile) : streaming audio (musique).

---

### 3.3 Configuration BLE — Constantes de `BlueConstant.java`

📌 **Affirmation** : La taille maximale du MTU est de 509 octets, avec un minimum de 20 octets. Ces bornes sont utilisées côté pile OTA classique (`bluetooth/ota/ble/BleManager.java`) ; `BleCore.java`, lui, négocie un MTU fixe de 512 octets (voir §8.5).

📄 **Source** : [BlueConstant.java:8-9](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java)

💻 **Extrait de Code** :
```java
public static final int BLE_MTU_MAX = 509;
public static final int BLE_MTU_MIN = 20;
```

🔍 **Analyse** : Ces bornes sont utilisées pour clamper le MTU négocié via `BluetoothUtil.formatBleMtu()`.

---

📌 **Affirmation** : `BlueConstant.java` regroupe l'ensemble des constantes de configuration BLE : timeouts, filtres de scan, et types de protocole/scan.

📄 **Source** : [BlueConstant.java:1-34](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java) (fichier entier, 34 lignes)

💻 **Extrait de Code** (fichier complet) :
```java
public class BlueConstant {
    public static final int ALL_FILTER = 1;
    public static final int BLE_MTU_MAX = 509;
    public static final int BLE_MTU_MIN = 20;
    public static final byte CMD_BATTERY = 23;
    public static final byte CMD_WIFI = 37;
    public static final int CONNECT_BLE_OR_SPP_TIMEOUT = 30000;
    public static final int CONNECT_TIMEOUT = 40000;
    public static final int DEFAULT_SEND_CMD_TIMEOUT = 2000;
    public static final int FLAG_FILTER = 2;
    public static final int HASH_FILTER = 3;
    public static final int NONE_FILTER = 0;
    public static final int PAIR_OR_UNPAIR_TIMEOUT = 30000;
    public static final int PROTOCOL_TYPE_BLE = 0;
    public static final int PROTOCOL_TYPE_SPP = 1;
    public static final int RETRY_TIMES = 5;
    public static final int SCAN_TIMEOUT = 8000;
    public static final int SCAN_TYPE_BLE = 0;
    public static final int SCAN_TYPE_CLASSIC = 1;
    public static final String TAG = BlueConstant.class.toString();
    // + les 8 UUID déjà cités en §3.1/3.2
}
```

🔍 **Analyse** :
- `CONNECT_BLE_OR_SPP_TIMEOUT = 30000` et `CONNECT_TIMEOUT = 40000` sont deux constantes de timeout distinctes. En pratique (voir §8.2), c'est une troisième constante encore différente (`BleCore.CONNECT_TIMEOUT = 30000`, dans une autre classe) qui pilote réellement le timeout de connexion GATT.
- `PAIR_OR_UNPAIR_TIMEOUT = 30000` : délai pour les opérations d'appairage/désappairage classique.
- `CMD_BATTERY = 23` et `CMD_WIFI = 37` dupliquent, en `byte`, les valeurs de `Command.GET_BATTERY = 23` et `Command.APP_RECEIVE_WIFI_INFO = 37` (voir §6) — probablement des raccourcis historiques, non référencés ailleurs dans le code lu.
- `ALL_FILTER` / `FLAG_FILTER` / `HASH_FILTER` / `NONE_FILTER` et `SCAN_TYPE_BLE` / `SCAN_TYPE_CLASSIC` / `PROTOCOL_TYPE_BLE` / `PROTOCOL_TYPE_SPP` : modes de filtrage/scan pour la découverte d'appareils, relevant de la couche de scan plutôt que du protocole applicatif.

---

📌 **Affirmation** : Le timeout par défaut pour l'envoi d'une commande est de 2 secondes ; `BlueConstant.RETRY_TIMES` (5) et `BleCore.MAX_WRITE_RETRY_COUNT` (3, voir §8.4) sont deux compteurs de retry distincts, à deux niveaux différents de la pile.

📄 **Source** : [BlueConstant.java:14,21](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java)

💻 **Extrait de Code** :
```java
public static final int DEFAULT_SEND_CMD_TIMEOUT = 2000;
public static final int RETRY_TIMES = 5;
```

🔍 **Analyse** : Ces deux compteurs ne sont jamais réconciliés explicitement dans le code — l'un régit le niveau applicatif (commande), l'autre le niveau GATT (écriture de caractéristique, §8.4).

## 4. Structure du Protocole de Communication

### 4.1 Format des Trames BLE (canal App → Lunettes)

📌 **Affirmation** : Les trames émises par l'application vers les lunettes utilisent un format structuré : SOF (2 octets) + Longueur (2 octets) + Command ID (1 octet) + Payload (n octets) + CRC (1 octet).

📄 **Source** : [Datagram.java:28-41](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
public List<Integer> convertLeHeaderToBytes() {
    ArrayList arrayList = new ArrayList();
    arrayList.add(171);
    arrayList.add(85);
    arrayList.add(Integer.valueOf((this.leHeader.len >> 8) & 255));
    arrayList.add(Integer.valueOf(this.leHeader.len & 255));
    arrayList.add(Integer.valueOf(this.leHeader.commandId));
    List<Integer> list = this.leHeader.payload;
    if (list != null) {
        arrayList.addAll(list);
    }
    arrayList.add(Integer.valueOf(getBytesCrc() & 255));
    return arrayList;
}
```

🔍 **Analyse** :
- **SOF** : 2 octets, `171, 85` = `0xAB 0x55`.
- **Length** : 2 octets (big-endian), longueur de `commandId + payload + crc`.
- **Command ID** : 1 octet.
- **Payload** : n octets.
- **CRC** : 1 octet (voir §5).

---

### 4.2 Valeurs SOF (Start of Frame)

📌 **Affirmation** : Le protocole définit deux constantes SOF pour le canal BLE : `SOF_APP_BLE = 43861` (0xAB 0x55, App→Lunettes) et `SOF_BLE_APP = 44117` (0xAC 0x55, Lunettes→App).

📄 **Source** : [Datagram.java:12-13](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
private static final int SOF_APP_BLE = 43861;
private static final int SOF_BLE_APP = 44117;
```

🔍 **Analyse** :
```
44117 en hexadécimal = 0xAC55
172 << 8 | 85 = 44032 + 85 = 44117
```
Le SOF du canal Lunettes→App est donc `0xAC 0x55` (octets 172, 85) — un octet de poids fort supérieur d'une unité à celui du canal App→Lunettes (`0xAB`=171), avec le même octet de poids faible `0x55`. `SOF_APP_BLE` (ligne 12) n'est en réalité jamais référencé par son nom dans le reste de la classe : les octets `171, 85` sont codés en dur directement dans `convertLeHeaderToBytes()` (lignes 30-31). Seul `SOF_BLE_APP` est utilisé, dans la condition de `recoverBytesToDatagram()` (§4.4).

---

📌 **Affirmation** : Le protocole supporte également un mode SPP (Serial Port Profile) avec un SOF différent : `0x52 0x58` (21080), et un suffixe de trame `0x58 0x52`.

📄 **Source** : [Datagram.java:14,43-58](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
private static final int SOF_SPP = 21080;

public List<Integer> convertSppHeaderToBytes() {
    ArrayList arrayList = new ArrayList();
    arrayList.add(82);
    arrayList.add(88);
    arrayList.add(Integer.valueOf((this.sppHeader.len >> 8) & 255));
    arrayList.add(Integer.valueOf(this.sppHeader.len & 255));
    arrayList.add(Integer.valueOf(this.sppHeader.commandId));
    List<Integer> list = this.sppHeader.payload;
    if (list != null) {
        arrayList.addAll(list);
    }
    arrayList.add(Integer.valueOf(getBytesCrc() & 255));
    arrayList.add(88);
    arrayList.add(82);
    return arrayList;
}
```

🔍 **Analyse** :
- SOF SPP : `0x52 0x58` (21080).
- Suffixe de fin de trame : `0x58 0x52`.
- `getBytesCrc()` (voir §5) calcule le CRC à partir de `this.leHeader.commandId` et `this.leHeader.payload` — pas des champs `this.sppHeader` que `convertSppHeaderToBytes()` vient pourtant d'assembler juste au-dessus. Si seul `sppHeader` est renseigné (cas d'usage normal pour une trame SPP), le CRC ajouté à la trame est calculé sur un `commandId`/`payload` par défaut (0 / `null`), donc incohérent avec le contenu réel de la trame SPP envoyée.

---

📌 **Affirmation** : Des constantes additionnelles existent dans `Datagram.java` pour distinguer les canaux et détecter la fin de trame SPP, mais elles sont inutilisées.

📄 **Source** : [Datagram.java:9-11](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
private static final int CHANNEL_BLE = 2;
private static final int CHANNEL_SPP = 1;
private static final int EOF_SPP = 22610;
```

🔍 **Analyse** : `EOF_SPP = 22610 = 0x5852`, soit exactement les octets `0x58, 0x52` codés en dur dans `convertSppHeaderToBytes()` (lignes 55-56) — mais la constante elle-même n'est jamais utilisée nommément. `CHANNEL_BLE`/`CHANNEL_SPP` ne sont référencés nulle part ailleurs dans le fichier lu : ce sont des vestiges de code mort.

---

### 4.3 Structures d'en-tête : `LeHeader` et `SppHeader`

📌 **Affirmation** : `LeHeader` contient les champs `payload` (List\<Integer\>), `len` (int), `commandId` (int) et `crc` (int), avec `len = payload.size() + 2`.

📄 **Source** : [LeHeader.java:1-32](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/LeHeader.java) (fichier entier)

💻 **Extrait de Code** (verbatim, fichier complet) :
```java
public class LeHeader {
    public List<Integer> payload;
    public int len = 0;
    public int commandId = 0;
    public int crc = 0;

    private String getHex(int decimal) {
        if (decimal < 0) {
            return NotificationCompat.CATEGORY_ERROR;
        }
        return "0x" + Integer.toHexString(decimal);
    }

    public void setPayload(List<Integer> payload) {
        this.len = payload.size() + 2;
        this.payload = payload;
    }

    public String toString() {
        return "LeHeader{\nlen=" + this.len + "\n, commandId=" + getHex(this.commandId)
            + "\n, payload=" + Arrays.toString(HexConvert.convertList2Array(this.payload))
            + "\n, crc=" + getHex(this.crc) + "\n}";
    }
}
```

🔍 **Analyse** : `len` inclut le `commandId` (1 octet) et le `crc` (1 octet), soit `payload.size() + 2`. La méthode `getHex()` formate un entier en chaîne hexadécimale préfixée `0x`, ou renvoie la chaîne `"error"` (constante Android `NotificationCompat.CATEGORY_ERROR`) si la valeur est négative — utilisée uniquement par `toString()` à des fins de journalisation.

---

📌 **Affirmation** : `SppHeader.java` a une structure quasi identique à `LeHeader.java` (mêmes champs, même formule de `len`).

📄 **Source** : [SppHeader.java:1-16](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/SppHeader.java) (fichier entier)

💻 **Extrait de Code** (verbatim, fichier complet) :
```java
public class SppHeader {
    public List<Integer> payload;
    public int len = 0;
    public int commandId = 0;
    public int crc = 0;

    public void setPayload(List<Integer> payload) {
        this.len = payload.size() + 2;
        this.payload = payload;
    }
}
```

🔍 **Analyse** : Structure identique à `LeHeader`, sans la méthode `getHex()`/`toString()`. Le `Datagram` maintient une instance de chacune (`leHeader` et `sppHeader`) simultanément (voir §4.4), ce qui explique le CRC croisé décrit en §4.2.

---

### 4.4 Parsing des Trames Reçues

📌 **Affirmation** : `recoverBytesToDatagram()` lit le SOF pour déterminer s'il s'agit d'une trame BLE ou SPP, puis extrait longueur, commandId, payload et CRC en fonction du canal détecté.

📄 **Source** : [Datagram.java:69-86](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
public Datagram recoverBytesToDatagram(List<Integer> bytes) {
    Datagram datagram = new Datagram();
    int iIntValue = (bytes.get(0).intValue() << 8) | bytes.get(1).intValue();
    if (iIntValue == SOF_BLE_APP) {
        datagram.leHeader.len = (bytes.get(2).intValue() << 8) | bytes.get(3).intValue();
        datagram.leHeader.commandId = bytes.get(4).intValue();
        datagram.leHeader.payload = bytes.subList(5, bytes.size() - 1);
        datagram.leHeader.crc = bytes.get(bytes.size() - 1).intValue();
    } else if (iIntValue == 21080) {
        datagram.sppHeader.len = (bytes.get(2).intValue() << 8) | bytes.get(3).intValue();
        datagram.sppHeader.commandId = bytes.get(4).intValue();
        datagram.sppHeader.payload = bytes.subList(5, bytes.size() - 1);
        datagram.sppHeader.crc = bytes.get(bytes.size() - 1).intValue();
        bytes.get(bytes.size() - 2).intValue();
        bytes.get(bytes.size() - 1).intValue();
    }
    return datagram;
}
```

🔍 **Analyse** :
- Lit les 2 premiers octets comme SOF ; si SOF = `SOF_BLE_APP` (`0xAC55`), parse comme trame BLE : `len` (octets 2-3), `commandId` (octet 4), `payload` (octets 5 à `size-2`), `crc` = dernier octet.
- Si SOF = `21080` (`0x5258`), parse comme trame SPP.
- Les deux dernières lignes de la branche SPP (`bytes.get(size-2)` et `bytes.get(size-1)`) sont des appels sans effet : leurs résultats ne sont affectés à rien (probablement un artefact de décompilation d'un code qui, en source Java d'origine, validait le suffixe `0x58 0x52`). Par ailleurs, `sppHeader.crc` est lu comme le tout dernier octet de la trame, qui — compte tenu du format `[...,CRC,0x58,0x52]` produit par `convertSppHeaderToBytes()` — correspond en réalité au dernier octet du suffixe de fin (`0x52`), et non au vrai CRC (situé 2 octets plus tôt, à `size-3`).

---

## 5. Algorithme de CRC

### 5.1 Calcul du CRC (canal BLE / `Datagram`)

📌 **Affirmation** : Le CRC utilisé n'est pas un CRC polynomial mais une simple somme des octets (commandId + payload) modulo 256.

📄 **Source** : [Datagram.java:60-67](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
public int getBytesCrc() {
    List<Integer> listConvertHeaderToCrcBytes = convertHeaderToCrcBytes();
    int iIntValue = 0;
    for (int i = 0; i < listConvertHeaderToCrcBytes.size(); i++) {
        iIntValue += listConvertHeaderToCrcBytes.get(i).intValue();
    }
    return iIntValue & 255;
}
```

🔍 **Analyse** : Somme de tous les octets de `commandId + payload`, masquée avec `0xFF`. Ceci n'est valable, comme détaillé en §4.2, que pour les trames dont le CRC est calculé via `leHeader`.

---

📌 **Affirmation** : `convertHeaderToCrcBytes()` retourne `[commandId] + payload` — jamais le SOF ni la longueur.

📄 **Source** : [Datagram.java:18-26](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java)

💻 **Extrait de Code** (verbatim) :
```java
public List<Integer> convertHeaderToCrcBytes() {
    ArrayList arrayList = new ArrayList();
    arrayList.add(Integer.valueOf(this.leHeader.commandId));
    List<Integer> list = this.leHeader.payload;
    if (list != null) {
        arrayList.addAll(list);
    }
    return arrayList;
}
```

🔍 **Analyse** : Le CRC ne couvre que `commandId` + `payload` du `leHeader` exclusivement, jamais `sppHeader`.

---

### 5.2 Exemple de Calcul de CRC

📌 **Affirmation** : Pour `GET_BATTERY` (0x17) sans payload, le CRC vaut 0x17.

💻 **Exemple** :
```
Commande : GET_BATTERY (0x17 = 23)
Payload : vide
CRC = 23 & 0xFF = 23 (0x17)

Trame complète : [0xAB, 0x55, 0x00, 0x02, 0x17, 0x17]
  - SOF : 0xAB 0x55
  - Length : 0x0002 (commandId + crc)
  - Command ID : 0x17
  - CRC : 0x17
```

🔍 **Analyse** : Exemple arithmétiquement correct et confirmé par le code de `getBytesCrc()`.

---

### 5.3 Implémentation de Référence (reconstruction, pas un extrait du binaire)

💻 **Code de Référence** :
```java
public static byte calculateCrc(int commandId, byte[] payload) {
    int crc = commandId;
    if (payload != null) {
        for (byte b : payload) {
            crc += (b & 0xFF);
        }
    }
    return (byte) (crc & 0xFF);
}
```

🔍 **Analyse** : Reproduit l'algorithme du canal BLE (`leHeader`). Ce n'est pas un extrait du code décompilé mais une réimplémentation de référence.

---

### 5.4 Le CRC du transfert de fichiers (`FileDatagram`) est différent

📌 **Affirmation** : `FileDatagram` utilise un schéma de CRC propre, qui n'a rien à voir avec celui de `Datagram` : il porte sur le SOF et l'adresse, jamais sur un `commandId`.

📄 **Source** : [FileDatagram.java:16-28](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/FileDatagram.java)

💻 **Extrait de Code** (verbatim) :
```java
public List<Integer> convertHeaderToCrcBytes() {
    ArrayList arrayList = new ArrayList();
    arrayList.add(82);
    arrayList.add(88);
    arrayList.add(Integer.valueOf((this.fileHeader.address >> 24) & 255));
    arrayList.add(Integer.valueOf((this.fileHeader.address >> 16) & 255));
    arrayList.add(Integer.valueOf((this.fileHeader.address >> 8) & 255));
    arrayList.add(Integer.valueOf(this.fileHeader.address & 255));
    arrayList.add(Integer.valueOf(this.fileHeader.len & 255));
    this.fileHeader.crc = getBytesCrc();
    arrayList.add(Integer.valueOf(this.fileHeader.crc & 255));
    return arrayList;
}
```

🔍 **Analyse** : `CRC1` (`getBytesCrc()`) est la somme de `[0x52, 0x58, adresse (4 octets), len (1 octet)]` masquée sur 8 bits — donc, contrairement au CRC du §5.1, il couvre le SOF et ne couvre ni `commandId` ni `payload`. Un second CRC, `CRC2` (`getBytesCrc2()`, voir §9), porte uniquement sur le payload et est masqué sur 16 bits. Voir §9.1 pour le détail complet de ce format, propre au transfert de fichiers.

## 6. Commandes et Codes d'Opération

### 6.1 Organisation des Commandes

📌 **Affirmation** : Toutes les commandes sont des constantes `int` statiques de la classe `Command.java` (65 constantes), et ses paramètres dans la classe interne `Command.Param` (89 constantes).

📄 **Source** : [Command.java:1-162](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java) (fichier entier)

💻 **Extrait de Code** (échantillon verbatim) :
```java
public class Command {
    public static final int ACTION_SYNC = 69;
    public static final int AI_SET_VOLUME = 50;
    public static final int APP_CANCEL_AI_VOICE = 81;
    public static final int APP_CANCEL_VOICE_RECOGNITION = 73;
    public static final int APP_GET_DEVICE_STATUS = 72;
    public static final int APP_LIVE = 103;
    // ... 65 constantes au total dans la classe principale
    public static class Param { /* 89 constantes, voir §14.2 */ }
}
```

🔍 **Analyse** : Toutes les constantes sont déclarées `int` (32 bits), pas `byte`. Le tableau exhaustif des 65 commandes et 89 paramètres se trouve en **§14** (Tableau Complet des Commandes) : c'est la table de référence de ce document pour les valeurs hexadécimales. Les vraies collisions de valeurs du fichier sont : **151** (`PHOTO_START` = `APP_PULL_HIGH_QUALITY_STATUS` = `APP_RECEIVE_VOICE_DATA_START`), **152** (`PHOTO_TRANS` = `APP_RECEIVE_THUMBNAIL_DATA_START`) et **153** (`PHOTO_END` = `APP_RECEIVE_VOICE_DATA_END`) — documentées plus loin (§6.2.8, §10, §12.2).

---

### 6.2 Catégories de Commandes

#### 6.2.1 Commandes de Base

📌 **Affirmation** : Les commandes de base contrôlent la luminosité, le temps d'enregistrement et le microphone.

📄 **Source** : [Command.java:27,54,47](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int BRIGHTNESS = 1;      // 0x01
public static final int RECORD_TIME = 2;     // 0x02
public static final int MIC_SETTING = 3;     // 0x03
```

🔍 **Analyse** : Ces commandes contrôlent les paramètres de base des lunettes.

---

📌 **Affirmation** : `WEAR_DETECT` (0x04) détecte le port des lunettes.

📄 **Source** : [Command.java:67](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int WEAR_DETECT = 4;     // 0x04
```

🔍 **Analyse** : Utilisée pour activer/désactiver la détection de port ; la réponse associée est parsée par `WearBean` (§7.19), en comparant l'octet reçu à `Command.Param.WEAR_DETECT_ON` (49), pas à un littéral `1`.

---

#### 6.2.2 Commandes de Contrôle (Gestes, Reconnaissance)

📌 **Affirmation** : Les commandes de contrôle incluent la commande vocale, la reconnaissance photo et les gestes.

📄 **Source** : [Command.java:66,33,35,36,38,39,40](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int VOICE_COMMAND = 6;              // 0x06
public static final int DEVICE_PHOTO_RECOGNITION = 10;  // 0x0A
public static final int GESTURE_CLICK = 9;              // 0x09
public static final int GESTURE_DOUBLE_CLICK = 16;      // 0x10
public static final int GESTURE_SWIPE_BACK = 8;         // 0x08
public static final int GESTURE_SWIPE_FRONT = 7;        // 0x07
public static final int GESTURE_TRIPLE_CLICK = 17;      // 0x11
```

🔍 **Analyse** : Ces commandes permettent de contrôler les fonctionnalités interactives des lunettes. `DEVICE_PHOTO_RECOGNITION` (0x0A) est la commande qui déclenche la reconnaissance/description d'image par l'assistant IA (voir §10.6).

---

#### 6.2.3 Commandes Principales

📌 **Affirmation** : `GET_BATTERY` (0x17) récupère le niveau de batterie ; `TAKE_PHOTO` (0x22) prend une photo ; `RECORD_VIDEO` (0x23) enregistre une vidéo.

📄 **Source** : [Command.java:41,64,55](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int GET_BATTERY = 23;    // 0x17
public static final int TAKE_PHOTO = 34;     // 0x22
public static final int RECORD_VIDEO = 35;   // 0x23
```

🔍 **Analyse** : `TAKE_PHOTO` prend en paramètre `TAKE_PHOTO_THUMBNAIL` (48/0x30) ou `TAKE_PHOTO_HIGH_QUALITY` (49/0x31) — cette dernière valeur est systématiquement utilisée par le flux de description IA (§10.6).

---

#### 6.2.4 Commandes de Contrôle Multimédia

📌 **Affirmation** : `CONTROL_MUSIC` = 49 (0x31) contrôle la lecture (pause/play) ; `SWITCH_MUSIC` = 48 (0x30) change de piste ; `CONTROL_CALL` = 51 (0x33) gère les appels.

📄 **Source** : [Command.java:30,63,29](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** (verbatim) :
```java
public static final int CONTROL_MUSIC = 49;   // 0x31
public static final int SWITCH_MUSIC = 48;    // 0x30
public static final int CONTROL_CALL = 51;    // 0x33
```

🔍 **Analyse** : `CONTROL_MUSIC` prend `CONTROL_MUSIC_PAUSE` (0) / `CONTROL_MUSIC_PLAY` (1) ; `SWITCH_MUSIC` prend `SWITCH_MUSIC_PREV` (0) / `SWITCH_MUSIC_NEXT` (1) — le paramètre « piste précédente/suivante » (`MUSIC_PREV`=51, `MUSIC_NEXT`=52, voir §14.2) appartient à la famille `SWITCH_MUSIC`, pas à `CONTROL_MUSIC`. `CONTROL_CALL` prend `CONTROL_CALL_HANGUP` (0) / `CONTROL_CALL_ANSWER` (1).

---

#### 6.2.5 Commandes de Récupération de Données

📌 **Affirmation** : `APP_PULL_PHOTO` (0x36 = 54) déclenche le transfert d'une photo depuis les lunettes.

📄 **Source** : [Command.java:12](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int APP_PULL_PHOTO = 54;  // 0x36
```

🔍 **Analyse** : Commande pour transférer les photos depuis les lunettes vers l'application (voir §9 pour le mécanisme de transfert).

---

#### 6.2.6 Commandes de Synchronisation

📌 **Affirmation** : `ACTION_SYNC` (0x45 = 69) synchronise l'état des lunettes avec l'application ; `TIME` (0x59 = 89) synchronise l'heure.

📄 **Source** : [Command.java:5,65](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int ACTION_SYNC = 69;    // 0x45
public static final int TIME = 89;           // 0x59
```

🔍 **Analyse** : `ACTION_SYNC` n'est pas une simple commande générique — sa réponse est décodée par `SyncValueBean` (§7.16) qui expose 10 booléens d'état (prise de photo/vidéo/audio en cours, geste hoché/secoué, port des lunettes, lecture musicale, import ISP). La famille de 14 paramètres `Command.Param.ACTION_SYNC_*` (§14.2) lui est associée.

---

#### 6.2.7 Commandes WiFi et OTA

📌 **Affirmation** : `WIFI_OTA` (0x63 = 99) démarre une procédure de mise à jour ; `APP_LIVE` (0x67 = 103) démarre un streaming en direct.

📄 **Source** : [Command.java:68,10](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int WIFI_OTA = 99;      // 0x63
public static final int APP_LIVE = 103;     // 0x67
```

🔍 **Analyse** : Voir §9.4 — la mise à jour OTA du firmware ne transite pas en pratique par le protocole BLE `FileDatagram` décrit en §9.1, mais par une requête HTTP directe sur le réseau WiFi ouvert par les lunettes ; `WIFI_OTA` ne fait que déclencher ce mode et transmettre les identifiants WiFi.

---

#### 6.2.8 Commandes de Réception / Notifications

📌 **Affirmation** : `APP_RECEIVE_BATTERY` (0x53 = 83) est la notification spontanée de niveau de batterie ; `APP_RECEIVE_DEVICE_INFO` (0x55 = 85) contient les informations du firmware.

📄 **Source** : [Command.java:15,16](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int APP_RECEIVE_BATTERY = 83;      // 0x53
public static final int APP_RECEIVE_DEVICE_INFO = 85;  // 0x55
```

🔍 **Analyse** : Il existe deux encodages différents du niveau de batterie selon le contexte, avec deux Beans différents (§7.2 et §7.13) :
- Réponse à la requête explicite `GET_BATTERY` (commandId **23**) → parsée par `BatteryBean`, encodage BCD par nibble.
- Notification spontanée poussée par les lunettes sous le commandId `APP_RECEIVE_BATTERY` = 83 → parsée par `ReciveBatteryBean`, encodage brut différent, avec l'ordre `isCharging`/`value` inversé par rapport à `BatteryBean`.

## 7. Structures de Données (Beans)

Vingt et une classes « Bean » existent dans `bluetooth/beans/`, chacune associée à une ou plusieurs commandes du §6/§14 ; les correspondances ci-dessous sont établies à partir de la lecture complète de `ModBleResponse.java` (le routeur de réponses, lignes 264-488) et `SendCommandViaBle.java`.

### 7.1 Classe de Base `BaseBytesBean`

📌 **Affirmation** : Toutes les Beans héritent de `BaseBytesBean`, qui fournit `convertBytes()` et `recoverByBytes()` par défaut.

📄 **Source** : [BaseBytesBean.java:7-14](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/BaseBytesBean.java)

💻 **Extrait de Code** :
```java
public class BaseBytesBean {
    public List<Integer> convertBytes() {
        return new ArrayList();
    }

    public BaseBytesBean recoverByBytes(List<Integer> byteList) {
        return new BaseBytesBean();
    }
}
```

🔍 **Analyse** : Chaque sous-classe redéfinit tout ou partie de ces deux méthodes selon qu'elle sert à émettre (`convertBytes`), recevoir (`recoverByBytes`), ou les deux.

---

### 7.2 `BatteryBean` (réponse à `GET_BATTERY`)

📌 **Affirmation** : `BatteryBean` décode le niveau de batterie en BCD par nibble : `value = ((byte0 & 0x0F) * 10) + (byte1 & 0x0F)`.

📄 **Source** : [BatteryBean.java:7-30](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/BatteryBean.java) (fichier entier)

💻 **Extrait de Code** (verbatim) :
```java
public class BatteryBean extends BaseBytesBean {
    public boolean isCharging = false;
    public int value;

    public BatteryBean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        BatteryBean batteryBean = new BatteryBean();
        byte[] bArrConvertList2Array = HexConvert.convertList2Array(byteList);
        if (bArrConvertList2Array.length >= 2) {
            batteryBean.value = ((bArrConvertList2Array[0] & 15) * 10) + (bArrConvertList2Array[1] & 15);
        }
        if (bArrConvertList2Array.length >= 3) {
            batteryBean.isCharging = byteList.get(2).intValue() == 1;
        }
        return batteryBean;
    }
}
```

🔍 **Analyse** : Exemple : `byte0=0x02, byte1=0x05` → `(2×10)+5 = 25%`. `isCharging` = octet 2 == 1. Utilisée uniquement pour la réponse au commandId `23` (`GET_BATTERY`) — ce n'est pas cette classe qui décode `APP_RECEIVE_BATTERY` (83), voir §7.13.

---

### 7.3 `DeviceValueBean`

📌 **Affirmation** : `DeviceValueBean` stocke les versions logicielles du firmware : `btVersion`, `deviceVersion`, `ispVersion`.

📄 **Source** : [DeviceValueBean.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/DeviceValueBean.java)

🔍 **Analyse** : Cette classe ne définit pas `convertBytes()` (elle hérite du défaut vide de `BaseBytesBean`), seule `recoverByBytes()` est surchargée. Les champs sont déclarés dans l'ordre `btVersion, deviceVersion, ispVersion`. Le parsing lit au moins 7 octets : `btVersion = b0+"."+b1+"."+b2`, `ispVersion = b3+"."+b4+"."+b5`, `deviceVersion = b6`.

---

### 7.4 `CommonBean` et `Common2Bean`

📌 **Affirmation** : `CommonBean` transmet un octet ; `Common2Bean` en transmet deux.

📄 **Source** : [CommonBean.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/CommonBean.java), [Common2Bean.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/Common2Bean.java)

💻 **Extrait de Code** (verbatim, `CommonBean.java`) :
```java
public class CommonBean extends BaseBytesBean {
    public int value;

    public List<Integer> convertBytes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.value));
        return arrayList;
    }

    public CommonBean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        CommonBean commonBean = new CommonBean();
        commonBean.value = byteList.get(0).intValue();
        return commonBean;
    }
}
```

💻 **Extrait de Code** (verbatim, `Common2Bean.java`) :
```java
public class Common2Bean extends BaseBytesBean {
    public int value1 = 0;
    public int value2 = 0;

    public List<Integer> convertBytes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.value1));
        arrayList.add(Integer.valueOf(this.value2));
        return arrayList;
    }

    public Common2Bean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        Common2Bean common2Bean = new Common2Bean();
        common2Bean.value1 = byteList.get(0).intValue();
        common2Bean.value2 = byteList.get(1).intValue();
        return common2Bean;
    }
}
```

🔍 **Analyse** : `recoverByBytes` retourne `null` sur liste vide. Pour `Common2Bean`, aucune vérification n'existe qu'il y a bien un deuxième élément avant `byteList.get(1)` : un payload d'un seul octet provoque une `IndexOutOfBoundsException` — une fragilité réelle du binaire, à traiter avec une garde explicite dans toute réimplémentation.

---

### 7.5 `WifiCmdBean`

📌 **Affirmation** : `WifiCmdBean` transmet le SSID du réseau WiFi, décodé en UTF-8.

📄 **Source** : [WifiCmdBean.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/WifiCmdBean.java)

🔍 **Analyse** : Confirmé. Comme pour `DeviceValueBean`, cette classe ne définit pas `convertBytes()` (hérite du défaut vide).

---

### 7.6 `PhotoValueBean`

📌 **Affirmation** : `PhotoValueBean` transporte les données binaires brutes d'une photo (`byte[] value`).

📄 **Source** : [PhotoValueBean.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/PhotoValueBean.java)

🔍 **Analyse** : Confirmé. Pas de `convertBytes()`, seule `recoverByBytes()` existe (copie brute via `HexConvert.convertList2Array`).

---

### 7.7 `CommonValue2Bean`

📄 **Source** : [CommonValue2Bean.java:15-25](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/CommonValue2Bean.java)

🔍 **Analyse** : Un seul champ `int value`, mais encodé sur 2 octets big-endian : `value = byte1 | (byte0 << 8)`, retourne `null` si moins de 2 octets. Pas de `convertBytes()`. Utilisée dans `ModBleResponse.java:266` pour le commandId `2` (`RECORD_TIME`, exposé via `onVideoTime`) et `ModBleResponse.java:323` pour les commandId `64`/`66` (`APP_PULL_THUMBNAIL_COUNT` / `APP_RECEIVE_THUMBNAIL_COUNT`, exposés via `onThumbnailCount`).

---

### 7.8 `CustomerCmdBean`

📄 **Source** : [CustomerCmdBean.java:12-58](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/CustomerCmdBean.java)

🔍 **Analyse** : Deux champs `String project` et `String customer`. Requiert ≥ 8 octets : les 4 premiers → `project`, les 4 suivants → `customer`, chacun passé par `filterNullBytes()` (qui retire le padding `0x00`) avant décodage UTF-8. Utilisée pour le commandId `100` (`CUSTOMER_PID_VID`) dans `ModBleResponse.java:418` ; le code vérifie ensuite `project.contains("T")` pour positionner un indicateur interne (`ModBleResponse.java:424-428`).

---

### 7.9 `DirectionValueBean`

📄 **Source** : [DirectionValueBean.java:16-26](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/DirectionValueBean.java)

🔍 **Analyse** : Un champ `byte direction`, lu tel quel depuis l'octet 0. Utilisée pour le commandId `97` (`SET_CAPTURE_DIRECTION`) dans `ModBleResponse.java:410`, exposée via `onDirection`.

---

### 7.10 `IspStateBean`

📄 **Source** : [IspStateBean.java:16-26](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/IspStateBean.java)

🔍 **Analyse** : Un champ `byte state`, lu tel quel depuis l'octet 0. Utilisée pour le commandId `84` (`ISP_WORK_STATE`) dans `ModBleResponse.java:393`, exposée via `onIspWorkState`. Les valeurs possibles sont probablement `Command.Param.ISP_TAKE_PHOTO`(0)/`ISP_TAKE_VIDEO`(1)/`ISP_TAKE_AUDIO`(2)/`ISP_IMPORTING`(3), les seules constantes `ISP_*` du fichier `Command.java`.

---

### 7.11 `IspVersionBean` (émission uniquement)

📄 **Source** : [IspVersionBean.java:10-19](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/IspVersionBean.java)

🔍 **Analyse** : Un champ `String value`. Contrairement à toutes les autres Beans, celle-ci n'a pas de `recoverByBytes()` — uniquement `convertStringToBytes()`, qui découpe `value` sur les points (`.`) et émet chaque composant numérique (0-255) sur un octet. Utilisée par `SendCommandViaBle.sendIspVersion()` (`SendCommandViaBle.java:224-235`) pour construire le payload du commandId `101` (`SEND_ISP_VERSION`).

---

### 7.12 `OpusCmdBean` (audio de l'assistant vocal)

📄 **Source** : [OpusCmdBean.java:7-24](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/OpusCmdBean.java) (fichier entier)

💻 **Extrait de Code** (verbatim) :
```java
public class OpusCmdBean extends BaseBytesBean {
    public byte[] opusBytes;

    public OpusCmdBean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        OpusCmdBean opusCmdBean = new OpusCmdBean();
        opusCmdBean.opusBytes = HexConvert.convertList2Array(byteList);
        return opusCmdBean;
    }
}
```

🔍 **Analyse** : Copie brute du payload en `byte[]`. Utilisée pour le commandId `70` (`APP_RECEIVE_VOICE_DATA`) dans `ModBleResponse.java:365`, exposée via `onPcmData` — c'est le flux audio (Opus) capté par le micro des lunettes et remonté par BLE. Il est ensuite décodé en PCM et relayé vers le backend IA cloud — voir le détail complet du pipeline en §10.4-10.7.

---

### 7.13 `ReciveBatteryBean` (encodage distinct de `BatteryBean`)

📄 **Source** : [ReciveBatteryBean.java:7-31](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/ReciveBatteryBean.java) (fichier entier)

💻 **Extrait de Code** (verbatim) :
```java
public class ReciveBatteryBean extends BaseBytesBean {
    public boolean isCharging = false;
    public int value;

    public ReciveBatteryBean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        ReciveBatteryBean reciveBatteryBean = new ReciveBatteryBean();
        byte[] bArrConvertList2Array = HexConvert.convertList2Array(byteList);
        if (bArrConvertList2Array.length >= 2) {
            int i = bArrConvertList2Array[1] & 255;
            boolean z = byteList.get(0).intValue() == 1;
            reciveBatteryBean.value = i;
            reciveBatteryBean.isCharging = z;
        }
        return reciveBatteryBean;
    }
}
```

🔍 **Analyse** : Mêmes noms de champs que `BatteryBean` (`value`, `isCharging`) mais un encodage totalement différent : ici, `isCharging` est lu depuis l'octet 0 et `value` depuis l'octet 1 en valeur brute 0-255 (pas de BCD par nibble). Utilisée pour le commandId `83` (`APP_RECEIVE_BATTERY`, notification spontanée) dans `ModBleResponse.java:385`.

---

### 7.14 `SupportFunctionBean` (drapeaux de capacités matérielles)

📄 **Source** : [SupportFunctionBean.java:11-57](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/SupportFunctionBean.java), [DeviceCapability.java:7-20](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/DeviceCapability.java)

💻 **Extrait de Code** (verbatim, champs + enum des capacités) :
```java
public class SupportFunctionBean extends BaseBytesBean {
    public boolean supportLive;                              // bit 0
    public boolean supportQuickVolume;                        // bit 1
    public boolean supportPhotoWatermark;                      // bit 2
    public boolean supportWearDetectionDynamic;                // bit 3
    public boolean supportWearDetection;                       // bit 4
    public boolean supportStabilizationDynamic;                // bit 5
    public boolean supportStabilization;                       // bit 6
    public boolean supportAiWakeWord;                          // bit 7  <-- voir §10
    public boolean supportLocalOfflineVoice;                   // bit 8  <-- voir §10
    public boolean supportDynamicLanguageSwitch;                // bit 9
    public boolean supportScreenOrientationDynamic;             // bit 10
    public boolean supportScreenOrientation;                    // bit 11
    public boolean supportIndependentFactoryResetButton;        // bit 12
}
```

🔍 **Analyse** : Requiert exactement 4 octets ; `DeviceCapabilityParser.parseCapabilities()` construit un masque 32 bits big-endian (`b0<<24 | b1<<16 | b2<<8 | b3`) et teste les bits 0 à 12 contre l'enum `DeviceCapability` (chaque valeur porte une description en chinois, ex. bit 7 = « 是否支持AI唤醒词开关控制 » = « active/désactive le contrôle du mot de réveil IA »). Utilisée pour le commandId `149` (`GET_SUPPORT_FUNCTION`) dans `ModBleResponse.java:447`. C'est la preuve la plus directe, côté BLE, que le mot de réveil est une capacité matérielle des lunettes elles-mêmes — voir §10.1.

---

### 7.15 `SupportSoundBean` (probable code mort)

📄 **Source** : [SupportSoundBean.java:16-26](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/SupportSoundBean.java)

🔍 **Analyse** : Un champ `boolean support` (octet 0 == 1). Aucune instanciation trouvée ailleurs dans l'arborescence décompilée en dehors de sa propre définition.

---

### 7.16 `SyncValueBean` (payload de `ACTION_SYNC`)

📄 **Source** : [SyncValueBean.java:28-47](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/SyncValueBean.java)

🔍 **Analyse** : 10 booléens : `isTakePhoto, isTakeAudio, isTakeVideo, isVolumeUp, isVolumeDown, isNod, isShakeHand, isPlayMusic, isWear` (octets 0-8, chacun `== 1`), plus `isImport` (octet 9, seulement si ≥ 10 octets). Utilisée pour le commandId `69` (`ACTION_SYNC`) dans `ModBleResponse.java:330-363`, qui distribue ces 10 booléens vers 6 listeners différents.

---

### 7.17 `VoiceAssistantBean` (état de l'assistant vocal)

📄 **Source** : [VoiceAssistantBean.java:7-29](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/VoiceAssistantBean.java) (fichier entier)

💻 **Extrait de Code** (verbatim) :
```java
public class VoiceAssistantBean extends BaseBytesBean {
    public boolean isAiWakeUp;
    public boolean isLocalOfflineSpeech;

    public VoiceAssistantBean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        VoiceAssistantBean voiceAssistantBean = new VoiceAssistantBean();
        byte b = HexConvert.convertList2Array(byteList)[0];
        voiceAssistantBean.isLocalOfflineSpeech = (b & 1) == 0;
        voiceAssistantBean.isAiWakeUp = (b & 2) == 0;
        return voiceAssistantBean;
    }
}
```

🔍 **Analyse** : Les deux bits sont inversés par rapport à ce qu'on attendrait intuitivement : `(b & 1) == 0` signifie que le bit à 0 indique la fonctionnalité active (le message de log associé, côté appelant, parle explicitement d'un « état de désactivation vocale »). Utilisée pour le commandId `113` (`GET_VOICE_ASSISTANT_STATUS`).

---

### 7.18 `VolumeValueBean`

📄 **Source** : [VolumeValueBean.java:17-28](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/VolumeValueBean.java)

🔍 **Analyse** : Trois champs `systemVolume`, `mediaVolume`, `callVolume`, un octet brut chacun, requiert ≥ 3 octets. Utilisée pour le commandId `105` (`APP_RECEIVE_SOUND`, `Command.java:17`) dans `ModBleResponse.java:432`.

---

### 7.19 `WearBean`

📄 **Source** : [WearBean.java:8-28](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/WearBean.java) (fichier entier)

💻 **Extrait de Code** (verbatim) :
```java
public class WearBean extends BaseBytesBean {
    public boolean isWear;

    public WearBean recoverByBytes(List<Integer> byteList) {
        if (byteList.isEmpty()) {
            return null;
        }
        WearBean wearBean = new WearBean();
        byte[] bArrConvertList2Array = HexConvert.convertList2Array(byteList);
        if (bArrConvertList2Array.length > 0) {
            wearBean.isWear = bArrConvertList2Array[0] == Command.Param.WEAR_DETECT_ON;
        }
        return wearBean;
    }
}
```

🔍 **Analyse** : Compare l'octet reçu à `Command.Param.WEAR_DETECT_ON` (49), pas à un littéral `1`. Utilisée pour le commandId `4` (`WEAR_DETECT`) dans `ModBleResponse.java:274`.

---

### 7.20 `WifiOtaResultBean`

📄 **Source** : [WifiOtaResultBean.java:16-23](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/beans/WifiOtaResultBean.java)

🔍 **Analyse** : Un champ `boolean isSuccess`, comparé à `Command.Param.WIFI_OTA_SUCCESS` (1). Contrairement à toutes les autres Beans ci-dessus, aucune garde `isEmpty()` ne protège `byteList.get(0)` ici — un payload vide provoquerait une exception. Utilisée pour le commandId `150` (`WIFI_OTA_RESULT`) dans `ModBleResponse.java:465`.

## 8. Gestion de la Connexion BLE

### 8.1 Classe `BleCore`

📌 **Affirmation** : `BleCore` étend `BluetoothCore` et déclare quatre constantes de configuration.

📄 **Source** : [BleCore.java:43-47](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

💻 **Extrait de Code** (verbatim) :
```java
public class BleCore extends BluetoothCore {
    private static final long CONNECT_TIMEOUT = 30000;
    private static final int MAX_WRITE_RETRY_COUNT = 3;
    private static final long WRITE_INTERVAL_MS = 50;
    private static final long WRITE_RETRY_DELAY_MS = 100;
```

🔍 **Analyse** : Ces quatre constantes sont déclarées mais jamais référencées par leur nom ailleurs dans le fichier : le code utilise des littéraux codés en dur à la place (`30000L` en ligne 415, `100L` en ligne 301, `50` en ligne 379, `>= 3` en ligne 293). Elles documentent l'intention du code mais ne le pilotent pas directement.

---

### 8.2 Connexion (`connect`) et cycle de vie GATT

📌 **Affirmation** : `connect(String address)` établit la connexion GATT ; le callback `gattCallback` gère la suite de la séquence.

📄 **Source** : [BleCore.java:398-416](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse (comportement réel)** :
- `connect()` vérifie d'abord que l'adresse cible diffère de la connexion en cours et qu'aucune connexion/tentative n'est déjà active ; sinon elle vide la file d'attente (`clearSendQueue()`) et invalide `mCmdWriteChar`.
- L'appel `connectGatt(mContext, false, gattCallback, 2)` (mode `TRANSPORT_LE`) est systématique.
- Un timeout dédié (`connectTimeOutRun`, un `Runnable` distinct de celui du scan) est armé pour 30 000 ms (`BleCore.java:414-415`).
- Le callback GATT complet est implémenté par une classe interne anonyme (`AnonymousClass1`, `BleCore.java:539-716`).

📌 **Affirmation** : `onConnectionStateChange` ne fait que déclencher la découverte des services ; il ne marque pas la connexion comme établie.

📄 **Source** : [BleCore.java:603-619](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse** : Sur `newState == 2` (STATE_CONNECTED), le seul effet est `gatt.discoverServices()`. `isConnected` n'est levé que bien plus tard, dans `onMtuChanged`, et seulement sous condition.

📌 **Affirmation** : `onServicesDiscovered` ne configure rien directement — il planifie deux actions différées.

📄 **Source** : [BleCore.java:686-709, 549-559](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse** : `onServicesDiscovered` appelle `runOnUiThreadDelayed(..., 1000L)` pour `setupCharacteristics(gatt)` (configuration des caractéristiques, §8.3), puis un second délai de `3000L` pour négocier MTU/PHY et la priorité de connexion (`requestConnectionPriority(1)`, `requestMtu(512)`).

📌 **Affirmation** : `onMtuChanged` est le véritable point de bascule « connexion établie », avec un appairage OS automatique.

📄 **Source** : [BleCore.java:640-670](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse** :
1. Le code ne s'exécute que si un flag interne `hasSendMtuOperation` est vrai.
2. Il vérifie `isCmdNotify && isPhotoNotify` (les deux notifications doivent déjà être actives, voir §8.3).
3. Si les deux sont vraies : appelle `connectionCallback.onConnected()`, positionne `isConnecting=false` / `isConnected=true`, publie un évènement sur un bus d'évènements, puis déclenche lui-même l'appairage OS via `BluetoothUtil.createBond(gatt.getDevice(), 1)` (`BleCore.java:658`).
4. Si l'une des deux notifications a échoué : appelle `disconnect()` au lieu de continuer.
5. Ce n'est qu'à la fin que `mMtu` est mémorisé.

`onPhyUpdate` (négociation PHY 2M, `BleCore.java:672-684`) fait également partie de ce cycle.

---

### 8.3 Activation des Notifications

📌 **Affirmation** : les deux caractéristiques de notification sont activées par deux méthodes distinctes, à des moments différents.

📄 **Source** : [BleCore.java:304-322 (`setupCharacteristics`), 252-259 (`lambda$setupCharacteristics$2`)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse** : `setupCharacteristics(gatt)` active `UUID_CMD_NOTIFY`, puis planifie 500 ms plus tard (`runOnUiThreadDelayed(..., 500L)`, ligne 315-320) l'activation de `UUID_PHOTO_NOTIFY` via une méthode séparée. `isCmdNotify`/`isPhotoNotify` sont positionnés de façon asynchrone, dans `onDescriptorWrite` (`BleCore.java:627-638`), et uniquement `if (status == 0)` — c'est-à-dire seulement si l'écriture du descriptor a réellement réussi.

---

### 8.4 Envoi des Commandes (file d'attente, retries, cadence)

📌 **Affirmation** : les commandes transitent par une `Queue<PendingWrite>` avec gestion de retry et de cadence.

📄 **Source** : [BleCore.java:64 (déclaration de la queue), 484-496 (`sendData`), 241-250 (`lambda$sendData$1`), 325-334 (`startNextWrite`), 354-372 (`writeCurrentData`), 287-302 (`retryOrDropCurrentWrite`), 374-383 (`writeNextIfIdle`), 526-536 (`writeData` bas niveau)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse (comportement réel)** :
- L'entrée réelle est `sendData(byte[] data)`, qui clone le tableau et le poste sur le `Handler` du thread principal.
- `lambda$sendData$1` vérifie `isWriteReady()` avant d'empiler l'écriture dans la queue — et vide entièrement la queue existante si l'appareil n'est pas prêt.
- `startNextWrite()` dépile et appelle `writeCurrentData()`, qui positionne la valeur sur `mCmdWriteChar`.
- Une seconde méthode publique distincte, `writeData(byte[] data)` (`BleCore.java:526-536`), contourne entièrement la queue et écrit immédiatement.
- `PendingWrite` porte un champ `retryCount` ; `retryOrDropCurrentWrite()` retente jusqu'à 3 fois (`MAX_WRITE_RETRY_COUNT`) avec un délai de 100 ms entre tentatives avant d'abandonner et de passer à l'écriture suivante.
- `writeNextIfIdle()` impose un espacement minimal de 50 ms entre deux écritures consécutives (`lastWriteFinishTime`).

---

### 8.5 Négociation du MTU

📌 **Affirmation** : `BleCore` négocie un MTU fixe de 512 octets ; le découpage en chunks selon `mtu - 3` appartient à une pile BLE différente, dédiée à l'OTA classique.

📄 **Source** : [BleCore.java:555](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java) (`bluetoothGatt.requestMtu(512)`) vs. [bluetooth/ota/ble/BleManager.java:336](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/ota/ble/BleManager.java) (`int i = status == 0 ? mtu - 3 : 20;`)

🔍 **Analyse** : Le calcul `mtu - 3` existe dans le code, mais dans `bluetooth/ota/ble/BleManager.java`, une classe séparée qui gère la mise à jour firmware du chipset Bluetooth (SDK Jieli vendorisé, voir §9.3) — pas le protocole de commandes général documenté dans ce chapitre. `BlueConstant.BLE_MTU_MAX/MIN` (509/20, §3.3) sont utilisés par `BluetoothUtil.formatBleMtu()`, côté pile OTA.

---

### 8.6 Réception des Données

📌 **Affirmation** : `onCharacteristicChanged` distribue les octets reçus vers un routeur de réponses central (`ModUtils.modBleResponse()`).

📄 **Source** : [BleCore.java:562-580](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java)

🔍 **Analyse (comportement réel)** :
1. Les octets bruts sont d'abord transmis à `BleCore.dataCallback` (deux surcharges de `onDataReceived`).
2. Pour `UUID_PHOTO_NOTIFY` : parsing via `FileDatagram`, puis appel à `ModUtils.modBleResponse().onRequestSyncFileResponse(...)`.
3. Pour `UUID_CMD_NOTIFY` : si `value.length < 5`, la trame est silencieusement rejetée ; sinon, parsing via `Datagram` puis `ModUtils.modBleResponse().onRequestSyncDataResponse(...)`.

📌 **Affirmation** : le cœur de la réception est le routeur `ModBleResponse.onRequestSyncDataResponse`, un `switch` d'une trentaine de cas.

📄 **Source** : [ModBleResponse.java:264-488](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/ModBleResponse.java)

🔍 **Analyse** : Ce routeur associe chaque `commandId` reçu à la Bean adéquate (voir la table de correspondance du §7) et à un listener applicatif (`onBatterData`, `onThumbnailCount`, `onPcmData`, `onIspWorkState`, `onDirection`, `onVoiceAssistantStatus`, etc.), y compris les listeners qui alimentent le pipeline IA détaillé au §10 (`onPcmData`, `onAiStart`/`onPcmStart`, `onAiPhoto`, `onDevicePhotoRecognition`).

## 9. Transfert de Fichiers et Mise à Jour OTA

### 9.1 `FileDatagram` — structure réelle

📄 **Source** : [FileDatagram.java:1-82](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/FileDatagram.java) (fichier entier)

💻 **Extrait de Code** (verbatim, méthode d'émission) :
```java
public List<Integer> convertLeHeaderToBytes() {
    ArrayList arrayList = new ArrayList();
    arrayList.add(82);   // 0x52
    arrayList.add(88);   // 0x58
    arrayList.add(Integer.valueOf((this.fileHeader.address >> 24) & 255));
    arrayList.add(Integer.valueOf((this.fileHeader.address >> 16) & 255));
    arrayList.add(Integer.valueOf((this.fileHeader.address >> 8) & 255));
    arrayList.add(Integer.valueOf(this.fileHeader.address & 255));
    arrayList.add(Integer.valueOf(this.fileHeader.len & 255));
    this.fileHeader.crc = getBytesCrc();
    arrayList.add(Integer.valueOf(this.fileHeader.crc & 255));
    this.fileHeader.crc2 = getBytesCrc2();
    arrayList.add(Integer.valueOf((this.fileHeader.crc2 >> 8) & 255));
    arrayList.add(Integer.valueOf(this.fileHeader.crc2 & 255));
    List<Integer> list = this.fileHeader.payload;
    if (list != null) {
        arrayList.addAll(list);
    }
    return arrayList;
}
```

🔍 **Analyse** : Le format réel est `[0x52, 0x58][adresse 4 octets big-endian][len 1 octet][CRC1 1 octet][CRC2 2 octets][payload]`.

📌 **Affirmation** : `FileHeader` contient une adresse de type `int` (pas `byte[4]`), et pas de champs `fileType`/`fileSize`.

📄 **Source** : [FileHeader.java:1-35](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/FileHeader.java) (fichier entier)

💻 **Extrait de Code** (verbatim, fichier complet) :
```java
public class FileHeader {
    public static final int SOF_FILE = 21080;
    public int commandId;
    public List<Integer> payload;
    public int address = 0;
    public int len = 0;
    public int crc = 0;
    public int crc2 = 0;

    public void setPayload(List<Integer> payload) {
        this.len = payload.size() + 10;
        this.payload = payload;
    }
}
```

🔍 **Analyse** : `address` est un simple `int` découpé en 4 octets au moment de la sérialisation. `setPayload()` calcule `len = payload.size() + 10`, cohérent avec les 10 octets d'en-tête fixe (SOF 2 + adresse 4 + len 1 + CRC1 1 + CRC2 2).

---

### 9.2 Asymétrie émission/réception et absence de vérification du CRC

📌 **Affirmation** : le chemin de réception (`recoverBytesToDatagram`) ne relit ni l'adresse ni CRC2, et sa forme diffère de celle produite à l'émission.

📄 **Source** : [FileDatagram.java:69-76](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/FileDatagram.java)

💻 **Extrait de Code** (verbatim) :
```java
public FileDatagram recoverBytesToDatagram(List<Integer> bytes) {
    FileDatagram fileDatagram = new FileDatagram();
    fileDatagram.fileHeader.len = (bytes.get(2).intValue() << 8) | bytes.get(3).intValue();
    fileDatagram.fileHeader.commandId = bytes.get(4).intValue();
    fileDatagram.fileHeader.crc = bytes.get(bytes.size() - 3).intValue();
    fileDatagram.fileHeader.payload = bytes.subList(5, bytes.size() - 3);
    return fileDatagram;
}
```

🔍 **Analyse** :
1. Aucune vérification de CRC n'est effectuée à la réception — `ModBleResponse.onRequestSyncFileResponse` (`ModBleResponse.java:492-533`) consomme directement `fileHeader.payload` sans jamais recalculer ni comparer `crc`/`crc2`.
2. Les méthodes d'émission de `FileDatagram` (`convertLeHeaderToBytes`, `convertHeaderToCrcBytes`, `getBytesCrc`, `getBytesCrc2`) n'ont aucun appelant ailleurs dans l'application décompilée — seule `recoverBytesToDatagram` est utilisée, exactement une fois, dans `BleCore.java:570`, pour parser les notifications entrantes sur `UUID_PHOTO_NOTIFY`. Ce format sert donc exclusivement en réception dans cette application.

---

### 9.3 Séquence de Récupération de Photo

📌 **Affirmation** : le pull d'une photo enchaîne `APP_PULL_THUMBNAIL_COUNT` (0x40) → réponse `APP_RECEIVE_THUMBNAIL_COUNT` (0x42) → `APP_PULL_THUMBNAIL_STATUS` (0x37) → `APP_PULL_PHOTO` (0x36) → notifications `PHOTO_START`/`PHOTO_TRANS`/`PHOTO_END` (0x97/0x98/0x99) sur `UUID_PHOTO_NOTIFY`.

📄 **Source** : [SendCommandViaBle.java (méthodes `appGetThumbnailImageCount`, `appPullThumbnailImageStatus`, `appPullImage`)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java), [ModBleResponse.java:321-329,494-531](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/ModBleResponse.java)

🔍 **Analyse** : La valeur 151 (0x97) est simultanément `PHOTO_START`, `APP_PULL_HIGH_QUALITY_STATUS` et `APP_RECEIVE_VOICE_DATA_START` (voir §6.1). Sur le canal `UUID_CMD_NOTIFY` (`Datagram`/`onRequestSyncDataResponse`), le code 151 déclenche `onPcmStart()`/`onAiStart()` (démarrage d'un flux vocal IA, voir §10.7) ; sur le canal `UUID_PHOTO_NOTIFY` (`FileDatagram`/`onRequestSyncFileResponse`), le même code 151 réinitialise le tampon photo. Les deux significations coexistent selon le canal de réception.

Un timeout de 6000 ms existe pour ce transfert (`ModBleResponse.java:502`, `handler.postDelayed(photoTimeoutRun, ...)`) — la valeur appliquée provient d'une constante générique (`a81.z = 6000`, dans une bibliothèque Jieli BT-OTA vendorisée) réutilisée telle quelle pour ce timeout comme pour d'autres. Ce mécanisme force-délivre le contenu partiel de `photoBuffer` si le chunk terminal (153) n'arrive jamais — une photo/JPEG potentiellement tronquée peut ainsi être transmise telle quelle à l'IA de description (§10.6).

---

### 9.4 Mise à Jour OTA — le firmware transite par HTTP, pas par BLE

📌 **Affirmation** : `apWifiOta()` déclenche le mode OTA via la commande `WIFI_OTA` (0x63) avec le paramètre `WIFI_OTA_AP` (48), et le résultat final est signalé par `WIFI_OTA_RESULT` (0x96, décodé par `WifiOtaResultBean`, §7.20).

📄 **Source** : [SendCommandViaBle.java:60-62](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java)

💻 **Extrait de Code** (verbatim) :
```java
configSendCommand(99, Command.Param.WIFI_OTA_AP);
```

🔍 **Analyse** : Le transfert réel du fichier de mise à jour passe par une requête HTTP classique sur le réseau WiFi ouvert par les lunettes en mode point d'accès (`EyevueOtaActivity.startWifiOta()` effectue un `uploadFile(...)` OkHttp vers une URL de la forme `http://192.168.49.207/?custom=1&cmd=5001&par=1`, l'adresse standard d'un groupe Wi-Fi Direct). Le rôle du protocole BLE se limite à :
1. déclencher le mode WiFi-OTA (`WIFI_OTA` + `WIFI_OTA_AP`/`WIFI_OTA_P2P`) ;
2. échanger les identifiants du réseau WiFi temporaire (`WifiCmdBean`, §7.5) ;
3. recevoir l'indicateur final de succès/échec (`WIFI_OTA_RESULT`).

Il existe par ailleurs une pile de mise à jour entièrement différente pour le firmware du chipset Bluetooth lui-même (dossier `bluetooth/ota/**`, SDK Jieli vendorisé, `EyevueOtaActivity.startBleOta`), sans rapport avec `WIFI_OTA`.

### 9.5 Import média WiFi — un troisième mécanisme de transfert, distinct de la prévisualisation BLE et de l'OTA

⚠️ **Correction importante** : les sections précédentes (§9.1-9.3) décrivent le seul mécanisme de transfert de photo que nous avions pu observer par BLE (`PHOTO_START`/`PHOTO_TRANS`/`PHOTO_END`). Des tests sur matériel réel avec l'**application officielle iOS** (§15.15) ont révélé qu'il ne s'agit en fait que d'un **aperçu basse résolution** — la photo complète, ainsi que les mémos vocaux enregistrés via `RECORD_AUDIO` (§6.2.1, dont on avait conclu au §15.6 qu'ils n'avaient aucun mécanisme de récupération **par BLE**), sont récupérés par un troisième canal : un **import WiFi**, entièrement séparé de l'OTA (§9.4) bien qu'il en réutilise l'infrastructure.

📌 **Affirmation** : `OPEN_WIFI` (0x39 = 57) est une commande **distincte de `WIFI_OTA`** (0x63), qui déclenche l'ouverture du point d'accès WiFi des lunettes en vue d'un import de fichiers média (photos/audio), pas d'une mise à jour firmware.

📄 **Source** : [SendCommandViaBle.java:206-208 (`getWifiInfo`)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java), [defpackage/iec.java:462-477 (`connectP2pWifitoReceivePhoto`)](./reverse/com.eyevue.glassapp/sources/defpackage/iec.java), [com/eyevue/glassapp/view/photo/PhotoListFragment.java:670,745 (bouton « importer »)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/photo/PhotoListFragment.java)

🔍 **Analyse du flux complet** :
1. L'utilisateur appuie sur « importer » dans l'écran galerie (`PhotoListFragment`), qui appelle `connectP2pWifitoReceivePhoto()` → `getWifiInfo(Command.Param.GET_WIFI_AP` ou `GET_WIFI_P2P)` → `configSendCommand(57, ...)`.
2. Les lunettes répondent avec le commandId `37` (`APP_RECEIVE_WIFI_INFO`), décodé par `WifiCmdBean` (§7.5) : le SSID est transmis par les lunettes, mais **le mot de passe est codé en dur dans l'application côté téléphone** — `"12345678"` (`ModBleResponse.java:317`) — donc identique sur toutes les unités, jamais négocié ni renouvelé.
3. Le téléphone rejoint ce réseau (`WifiApConnector` ou `WifiP2pConnector` selon le mode `iv6.r`), puis récupère la liste des fichiers disponibles par une requête **HTTP classique** — endpoint XML `app/getfilelist` ou réponse JSON (`PhotoApBean`) — **totalement indépendante** du mécanisme BLE `APP_PULL_THUMBNAIL_COUNT`/`APP_PULL_THUMBNAIL_STATUS` (§6.2.5) qui ne sert qu'à la prévisualisation.
4. Le fichier est ensuite téléchargé par HTTP (tâches `okdownload` dans `iec.java`). Pour l'audio, les lunettes stockent un fichier **WAV/AAC brut** ; le téléphone le télécharge puis le **convertit localement en MP3** via FFmpegKit (`AudioConverter.java:17-33`, commande `ffmpeg -i <in> -codec:a libmp3lame -q:a 0 -ar 44100 -ac 2 <out>`), avant de l'enregistrer dans une base de données locale de notes vocales.

📌 **Affirmation** : l'infrastructure WiFi est partagée avec l'OTA (§9.4), mais l'adresse IP utilisée dépend du **mode de connexion**, pas du type de contenu transféré (média vs firmware).

📄 **Source** : [defpackage/f00.java:26-30](./reverse/com.eyevue.glassapp/sources/defpackage/f00.java), [EyevueTOtaActivity.java:71](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/setting/EyevueTOtaActivity.java), [EyevueOtaActivity.java:794](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/setting/EyevueOtaActivity.java)

🔍 **Analyse** : deux adresses de base sont codées en dur : `http://192.168.169.1/` (mode point d'accès, variante matérielle « T », `EyevueTOtaActivity`) et `http://192.168.49.207/` (mode Wi-Fi Direct/P2P, `EyevueOtaActivity`) — un booléen d'état (`iv6.r`, positionné depuis une réponse BLE) sélectionne laquelle utiliser. Le SSID observé sur le terrain (`DH-Twl-593BB8`, §15.15) porte le suffixe « Twl », cohérent avec la variante « T » et donc le mode point d'accès `192.168.169.1`.

⚠️ **Constat de sécurité** : le mot de passe WiFi fixe (`"12345678"`), identique pour toutes les unités et codé en dur côté application plutôt que négocié dynamiquement avec les lunettes, signifie que quiconque connaît le SSID (diffusé en clair) peut rejoindre ce réseau et, potentiellement, accéder aux mêmes endpoints HTTP (`app/getfilelist`, téléchargement de fichiers) sans passer par l'application ni par une association BLE préalable — à vérifier en conditions réelles avant toute conclusion définitive sur la surface d'exposition.

### 9.6 Live Preview — un quatrième mécanisme : streaming vidéo temps réel en RTSP, pas en RTMP

📌 **Affirmation** : les lunettes exposent une fonction de prévisualisation vidéo **en direct** (caméra des lunettes → écran du téléphone, en quasi temps réel), entièrement distincte des trois mécanismes déjà documentés (aperçu photo BLE §9.1-9.3, OTA §9.4, import média WiFi §9.5) — bien qu'elle en réutilise l'infrastructure WiFi P2P/AP. Le transport vidéo est du **RTSP** lu par **libVLC**, pas du RTMP : la chaîne `rtmp://` repérée dans l'arborescence décompilée n'appartient qu'à la documentation interne du SDK tiers ZEGOCLOUD (voir ci-dessous), jamais au code propre d'Eyevue.

📄 **Source** : [EyevueLiveActivity.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/live/EyevueLiveActivity.java) (variante P2P, 406 lignes, lue intégralement), [EyevueTLiveActivity.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/live/EyevueTLiveActivity.java) (variante AP/« T », 397 lignes, lue intégralement), [Command.java:10,44,111-112](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java), [SendCommandViaBle.java:323-325](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java), [HomeFragment.java:303,607](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/home/HomeFragment.java)

💻 **Extrait de Code** (verbatim) :
```java
// Command.java
public static final int GET_SUPPORT_LIVE = 102;  // 0x66 — requête de capacité
public static final int APP_LIVE = 103;           // 0x67 — déclenche le live (malgré le préfixe APP_, envoyée PAR l'app)
public static int LIVE_TYPE_AP = 48;              // 0x30
public static int LIVE_TYPE_P2P = 49;             // 0x31

// SendCommandViaBle.java:323-325
public void startLive(int liveType) {
    configSendCommand(103, liveType);
}

// EyevueLiveActivity.java:243 (variante P2P)
Media media = new Media(this.e, Uri.parse("rtsp://192.168.49.207/xxx.mov"));

// EyevueTLiveActivity.java:36 (variante AP/« T »)
public static final String H = "rtsp://192.168.169.1/h264";
```

🔍 **Analyse du flux complet** :
1. Au démarrage de l'écran « Live Preview » (bouton dédié dans `HomeFragment`, visible seulement si une requête de capacité préalable `GET_SUPPORT_LIVE` (0x66) répond `supportLive=true` via le callback `onSupport()`), l'app choisit la variante matérielle P2P ou AP selon le même indicateur `iv6.r` que pour l'OTA/l'import média (§9.4/§9.5) et lance `EyevueLiveActivity` ou `EyevueTLiveActivity` en conséquence (`HomeFragment.java:303`).
2. La même mécanique WiFi que le §9.5 est réutilisée telle quelle : `startLive(LIVE_TYPE_AP=48 ou LIVE_TYPE_P2P=49)` envoie le commandId **103** (`APP_LIVE`) pour demander aux lunettes d'ouvrir leur réseau ; le SSID revient par `APP_RECEIVE_WIFI_INFO` (commandId 37, `ModBleResponse.OnWifiDataListener`), le mot de passe restant le même codé en dur `"12345678"` ; le téléphone rejoint ensuite ce réseau via `WifiApConnector`/`WifiP2pConnector`.
3. **Une fois le WiFi rejoint, plus aucune trame BLE n'intervient** : l'app instancie directement `LibVLC`/`MediaPlayer` (bibliothèque `org.videolan.libvlc`, bundlée dans l'APK) et ouvre un flux **RTSP** — `rtsp://192.168.49.207/xxx.mov` en mode P2P, `rtsp://192.168.169.1/h264` en mode AP — avec des options de lecture orientées faible latence (`:network-caching=1000`, `:live-caching=100`, `:drop-late-frames=true`, `:skip-frames=true`, `:rtsp-tcp`). Les lunettes font donc tourner leur propre **petit serveur RTSP** sur leur IP WiFi, sur les deux modes de connexion.
4. À la fermeture de l'écran, l'app renvoie `fileDownloadFinish(WIFI_FILE_DOWNLOAD_FINISH, WIFI_FILE_DOWNLOAD_NOT_CLEAR)` (même commande de nettoyage/fin de session que pour l'import média WiFi, §9.5) pour signaler aux lunettes la fin de la session WiFi.

🔍 **Anomalie de nommage** : comme `DEVICE_PHOTO_RECOGNITION` (§10.2), `APP_LIVE` (commandId 103) porte un nom suggérant une notification **lunettes→app** (convention `APP_` déjà observée ailleurs pour des commandes reçues), alors qu'elle est ici bien envoyée **app→lunettes** par `configSendCommand` — un nouvel exemple de cette convention de nommage incohérente dans le firmware/protocole d'origine.

⚠️ **Non testé sur matériel réel** — cette section est une analyse de code source uniquement (cohérente avec la limitation déjà signalée au §13). Contrairement à l'aperçu photo (§15.8-15.9) ou au flux vocal (§15.13/§15.17), aucune capture réelle du flux RTSP n'a encore été tentée. Une piste de test naturelle pour `ble_probe` : envoyer `APP_LIVE`/103 avec `LIVE_TYPE_P2P` après une négociation WiFi P2P (réutilisant le code déjà écrit pour `OPEN_WIFI`/57), puis tenter d'ouvrir `rtsp://192.168.49.207/xxx.mov` avec un client RTSP (`ffplay`/`ffprobe` suffiraient sur macOS) pour confirmer que les lunettes exposent bien un flux vidéo lisible.

---

### Pour mémoire : deux autres pistes « streaming » explorées et écartées

Deux autres indices repérés dans l'arborescence décompilée pointent vers du streaming, mais **aucun des deux ne concerne la caméra des lunettes** :

- **`rtmp://` dans `im/zego/zegoexpress/entity/ZegoMixerOutput.java` et `ZegoAutoMixerTask.java`** : ce sont de simples commentaires Javadoc du SDK tiers **ZEGOCLOUD Express** (`im.zego.zegoexpress`, vendorisé intégralement dans l'APK), documentant un format de sortie générique (« si format URL, seul RTMP est supporté, ex: rtmp://xxxxxxxx »). Le SDK ZEGO est bien **réellement utilisé** dans l'app — mais pour une fonctionnalité totalement différente et sans rapport avec les lunettes : les écrans d'**appel vidéo téléphone-à-téléphone** (`com/watchfun/callvideo/activity/VideoChatActivity.java`, `com/watchfun/callvideo/base/BaseCallActivity.java`, `ZegoExpressEngine`/`useFrontCamera()`) — c'est la caméra **du téléphone** (avant/arrière) qui est diffusée à l'interlocuteur via l'infrastructure RTC de ZEGOCLOUD, pas celle des lunettes. Le lien avec les lunettes se limite au contrôle d'appel par BLE (`CONTROL_CALL`/0x33, `CONTROL_CALL_ANSWER`/`CONTROL_CALL_HANGUP`, déjà documenté au §10.2), qui pilote décroché/raccroché mais pas le flux vidéo lui-même.
- **`"CMCD-Object"`/`"CMCD-Request"`/... dans `defpackage/u32.java`** : ce sont les constantes d'en-têtes **CMCD** (*Common Media Client Data*, norme CTA-5004 de reporting de métriques de lecture aux CDN), référencées depuis `androidx/media3/exoplayer/dash/DashMediaSource.java` — une fonctionnalité **standard de la bibliothèque AndroidX Media3/ExoPlayer** (bundlée pour la lecture DASH générique), sans rapport avec un flux propre à Eyevue ni avec les lunettes.

### 9.7 Mode P2P (WiFi Direct) : un mécanisme de connexion entièrement différent de l'AP, sans mot de passe

📌 **Affirmation** : le mode P2P (`WifiP2pConnector.java`, 417 lignes, lu intégralement) n'est **pas** une simple variante « autre IP » du mode AP (`WifiApConnector.java`, 954 lignes) — c'est un mécanisme de connexion Android fondamentalement différent (Wi-Fi Direct plutôt que jonction d'un point d'accès classique), qui **ignore purement et simplement le mot de passe** livré par BLE.

📄 **Source** : [WifiP2pConnector.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/WifiP2pConnector.java) (entier), [WifiApConnector.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/WifiApConnector.java) (méthodes clés)

🔍 **Analyse détaillée du flux P2P** :

1. **Le mot de passe n'est jamais utilisé** : `connectToDirectWifi(ssid, password, callback)` reçoit bien un paramètre `password` (le même mécanisme BLE `APP_RECEIVE_WIFI_INFO`/§9.5 le fournit), mais `searchWifiP2p(ssid, password)` ne s'en sert **jamais** — seul `ssid` est mémorisé (`this.mSsid = ssid`). C'est cohérent avec le fonctionnement de Wi-Fi Direct sous Android : la connexion se fait via **WPS Push-Button** (`WifiP2pConfig.wps.setup = 0`, soit `WpsInfo.PBC` — négociation automatique sans PSK à saisir), pas via un mot de passe WPA2 classique.

2. **`mSsid` sert en réalité de sous-chaîne de correspondance sur le NOM DE L'APPAREIL P2P, pas comme un SSID à rejoindre directement** : l'app appelle `manager.discoverPeers()` (découverte de pairs Wi-Fi Direct, pas un scan de points d'accès classiques), puis dans `onPeersAvailable()`, filtre la liste des pairs découverts avec `wifiP2pDevice.deviceName.contains(mSsid)` — une correspondance par **sous-chaîne**, pas une comparaison exacte. Le premier pair dont le nom d'appareil contient le SSID annoncé par BLE est retenu, et `connectP2p()` initie la connexion via `WifiP2pConfig.deviceAddress` (l'adresse MAC du pair), sans jamais utiliser le SSID lui-même comme identifiant de réseau à rejoindre.

3. **Vérification explicite du rôle de groupe** : une fois `CONNECTION_STATE_CHANGE` reçu avec `networkInfo.isConnected()==true`, l'app interroge `requestConnectionInfo()` et exige `wifiP2pInfo.groupFormed == true` **ET** `wifiP2pInfo.isGroupOwner == false` avant de considérer la connexion établie — c'est-à-dire qu'elle vérifie explicitement que **le téléphone est le client du groupe P2P, pas le propriétaire** (les lunettes doivent être le « Group Owner », rôle attribué dynamiquement lors de la négociation Wi-Fi Direct standard). Si jamais le téléphone se retrouvait Group Owner (négociation défavorable), la connexion ne serait pas validée par l'app.

4. **Sonde de portée TCP avant de déclarer la connexion prête** — mécanisme **partagé à l'identique avec le mode AP** (`isHostReachable`/`waitForHostReachable`/`notifyConnectedWhenReachable`, noms de méthodes et logique quasi identiques dans les deux fichiers) : une fois la connexion Wi-Fi Direct confirmée par le système, l'app ne fait PAS confiance à cet état seul — elle tente une connexion TCP réelle sur `192.168.49.207:80`, jusqu'à 6 tentatives, 500 ms d'intervalle, 1,5 s de timeout par tentative, et n'appelle `onDirectWifiConnected()` qu'une fois cette sonde réussie. Ceci confirme/renforce la conclusion déjà tirée pour l'AP (voir doc précédente) : l'état « connecté » rapporté par l'OS Android n'est pas jugé suffisant par l'app elle-même, qui vérifie l'accessibilité réelle du service HTTP avant de poursuivre.

5. **Garde-fou : refus pur et simple si le point d'accès personnel du téléphone est actif** : `connectToDirectWifi()` vérifie `f97.isApWifiEnabled(context)` en tout premier lieu — si le partage de connexion (hotspot personnel) du téléphone est activé, l'app abandonne immédiatement avec `onError(HOTSPOT_OPEN)`, **sans même tenter la découverte de pairs**. Ceci correspond à une limitation connue de la plateforme Android : le Wi-Fi Direct et le mode point d'accès personnel du téléphone se disputent la même capacité radio Wi-Fi et ne peuvent pas fonctionner simultanément de façon fiable.

6. **Limites de tentatives** : `MAX_CONNECT_TIME = 8` (échec définitif après 8 tentatives de connexion), timeout global `CONNECT_TIMEOUT = 90000` (90 s, réarmé à chaque étape clé — `init()`, `searchWifiP2p()`, `connectP2p()`), anti-rebond de 500 ms entre deux tentatives de connexion, et jusqu'à 3 tentatives ignorées silencieusement si le pair est déjà en état `CONNECTED`/`INVITED` (`connectingTime < 3`).

7. **Nettoyage** (`disconnectP2p()`) : arrête la découverte de pairs, annule toute connexion en cours (`cancelConnect`), **dissout explicitement le groupe P2P** (`removeGroup()` — sans quoi le groupe Wi-Fi Direct resterait actif côté téléphone), désinscrit le `BroadcastReceiver`, puis réinitialise tous les compteurs/indicateurs internes.

⚠️ **Comparaison avec le mode AP** : `WifiApConnector.java` (954 lignes, plus du double) est sensiblement plus sophistiqué — il distingue notamment `MAX_SCAN_WAIT_COUNT=20` vs `MAX_SCAN_WAIT_COUNT_HARMONY=36` (nombre d'itérations d'attente de scan différent si l'app détecte HarmonyOS, dont le comportement de limitation du scan Wi-Fi diffère d'Android standard), implémente **trois stratégies de connexion distinctes selon la version d'Android** (`connectWithSpecifier` via `WifiNetworkSpecifier`/Android 10+, `connectLegacy` pour les versions antérieures, `connectAfterTargetScanResult` avec un scan ciblé et une fraîcheur de résultat maximale de 10 s), et utilise l'API moderne `ConnectivityManager.NetworkCallback` (`onAvailable`/`onLost`/`onUnavailable`) plutôt qu'un simple `BroadcastReceiver`. Point notable : l'AP appelle explicitement `bindToCurrentWifiNetwork()`/`unbindProcessNetworkSafe()` pour lier le processus au réseau spécifique nouvellement rejoint (une requête `WifiNetworkSpecifier` ne bascule pas automatiquement tout le trafic applicatif dessus sous Android — sans cette liaison explicite, les requêtes HTTP vers `192.168.169.1` pourraient être routées via la connexion internet habituelle du téléphone au lieu du point d'accès des lunettes, dépourvu d'accès internet). Le code P2P lu ici ne comporte **aucune liaison de processus équivalente** — à vérifier si Android gère nativement ce routage pour les groupes Wi-Fi Direct (plausible, l'API `WifiP2pManager` étant plus ancienne et conçue différemment) ou s'il s'agit d'un angle mort de cette implémentation, resté sans conséquence faute de test réel en mode P2P.

📌 **Implication pour `ble_probe`** : comme documenté aux §9.6/§15.6 et alentours, le mode P2P reste non testé sur matériel réel (l'unité disponible utilise le mode AP). Si un jour testé, `WifiAutoJoiner` (CoreWLAN) devra rejoindre le réseau `DH-...` habituel de la même façon qu'en AP — Wi-Fi Direct côté macOS n'a pas d'équivalent direct à la découverte de pairs Android, mais le groupe P2P formé par les lunettes (qui en deviennent le Group Owner) se comporte, du point de vue d'un client Wi-Fi standard, comme un point d'accès WPA2 ordinaire sur un canal donné — donc joignable en théorie par les mêmes moyens (`CWInterface.associate`) que le mode AP, malgré le mécanisme de négociation différent côté Android.

## 10. Assistant Vocal et Fonctions IA « Hi Luma »

Cette section couvre à la fois le déclenchement BLE de l'assistant (déjà entrevu au §6) et l'intégralité de son architecture logicielle : décodage audio, protocole WebSocket vers le backend cloud, flux de description de photo, flux de conversation vocale, stockage local de l'historique, et identification du fournisseur d'IA réellement utilisé.

### 10.1 Le mot de réveil « Hi Luma » : une capacité matérielle des lunettes

Une recherche exhaustive (insensible à la casse) de la chaîne « luma » / « hi luma » dans l'ensemble de l'arborescence décompilée de l'application ne retourne aucune correspondance pertinente : les seules occurrences de la sous-chaîne « luma » sont des faux positifs sans rapport (le terme technique vidéo « luma », des chaînes tagalog contenant « Lumampas »/« Lumabas », un nom de paquet tiers `com.lumaview.app` dans une liste blanche). Les chaînes d'interface utilisateur relatives à cette fonctionnalité sont génériques : « Voice Assistant », « AI Wake-up » / « Wake Word » (`res/values/strings.xml`).

📌 **Affirmation** : `SupportFunctionBean.supportAiWakeWord` (§7.14) est un drapeau de capacité exposé par les lunettes elles-mêmes, indiquant si le mot de réveil IA peut être activé/désactivé — la détection acoustique elle-même n'est pas implémentée dans l'APK.

📄 **Source** : [DeviceCapability.java:15](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/DeviceCapability.java)

💻 **Extrait de Code** (verbatim) :
```java
SUPPORTS_AI_WAKE_WORD(7, "是否支持AI唤醒词开关控制"),      // "prend en charge (ou non) le contrôle marche/arrêt du mot de réveil IA"
SUPPORTS_LOCAL_OFFLINE_VOICE(8, "是否支持本地离线语音功能"), // "prend en charge (ou non) la reconnaissance vocale locale hors-ligne"
```

🔍 **Analyse** : L'application se contente d'interroger (`GET_SUPPORT_FUNCTION`, 0x95) et de basculer (`SET_VOICE_ASSISTANT_STATUS`/`GET_VOICE_ASSISTANT_STATUS`, §7.17) cette capacité — la détection acoustique du mot de réveil se déroule sur le microcontrôleur des lunettes, qui notifie ensuite l'application par BLE (commandId 151, voir §10.3). Un SDK tiers de reconnaissance vocale hors-ligne (`com/platon/offlinesdk/ivw/IVWActivity.java`, SDK « IVW » = *Interactive Voice Wakeup*) est bien présent dans l'APK et permet de compiler un dictionnaire de mots-clés (son exemple par défaut est la phrase chinoise « 你好小迪 »), mais — voir §10.12 — cette activité n'est déclarée dans aucun manifeste et n'est appelée par aucun code applicatif : elle ne joue aucun rôle dans le pipeline réel.

---

### 10.2 Commandes BLE liées à l'Assistant Vocal

📌 **Affirmation** : `VOICE_COMMAND` (0x06) active/désactive la reconnaissance vocale manuelle ; `APP_CANCEL_VOICE_RECOGNITION` (0x49) et `APP_CANCEL_AI_VOICE` (0x51) annulent respectivement la reconnaissance en cours et la réponse de l'IA ; `DEVICE_PHOTO_RECOGNITION` (0x0A) est la commande qui déclenche réellement une description de photo par l'IA.

📄 **Source** : [Command.java:66,8,7,33](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java)

💻 **Extrait de Code** :
```java
public static final int VOICE_COMMAND = 6;                    // 0x06
public static final int APP_CANCEL_VOICE_RECOGNITION = 73;    // 0x49
public static final int APP_CANCEL_AI_VOICE = 81;             // 0x51
public static final int DEVICE_PHOTO_RECOGNITION = 10;        // 0x0A
```

🔍 **Analyse** : `DEVICE_PHOTO_RECOGNITION` (commandId 10) est directement câblée à `EyevueAiService` via `ModUtils.modBleResponse().setOnDevicePhotoRecognitionListener(...)` — c'est le déclencheur BLE explicite du flux « prendre une photo et la décrire » (§10.6). `AI_SET_VOLUME` (0x32), `TAKE_PHOTO` (0x22, systématiquement en qualité `TAKE_PHOTO_HIGH_QUALITY`=49 dans ce flux), `RECORD_VIDEO`, `CONTROL_MUSIC` et `CONTROL_CALL` sont des commandes générales que l'assistant peut également piloter en retour d'une intention reconnue par le serveur (voir la table `general_command`/`telephone` du §10.5).

---

### 10.3 Vue d'ensemble de l'architecture

Le pipeline complet, du mot de réveil jusqu'à la réponse audible, traverse quatre couches :

```
Lunettes (firmware)                Application Android                          Cloud
────────────────────               ───────────────────                          ─────
Détection "Hi Luma" (matériel)
        │
        ▼
BLE commandId 151 ─────────► ModBleResponse.onRequestSyncDataResponse
  (double sens : photo/voix)        │  dispatch simultané vers
                                     │  OnPcmDataListener.onPcmStart()
                                     │  ET OnAiStartListener.onAiStart()
                                     ▼
                              EyevueAiService.onPcmStart()
                                     │ AiWebSocketManager.startAiAsr(false)
                                     ▼
                                                                      ── startRealtimeSpeechChat ──►
BLE commandId 70 (Opus) ─────► EyevueAiService.onPcmData()
                                     │ OpusBridge.decode() → PCM16 16kHz
                                     ▼
                                                                      ── PCM binaire brut ──────────►
                                                                      ◄── transcribe / realtimeChat ──
                                                                      ◄── MP3 (audio réponse) ────────
                              AiAudioManager / AiMp3NewPlayerThread
                              (lecture sur le HAUT-PARLEUR DU TÉLÉPHONE)
```

🔍 **Analyse** : Le hop lunettes↔téléphone est en Opus (contrainte de bande passante BLE) ; le hop téléphone↔cloud est en PCM 16 bits brut à 16 kHz — l'application transcode donc Opus→PCM localement avant l'envoi. Fait notable : **la réponse audio de l'assistant est jouée sur le haut-parleur/l'écouteur du téléphone, pas sur les lunettes** — aucune commande BLE d'émission audio vers les lunettes n'est invoquée dans ce chemin de code.

---

### 10.4 `EyevueAiService` : point d'entrée et câblage des écouteurs BLE

📄 **Source** : [EyevueAiService.java:555-562 (onCreate), 382-393 (initListener), 97-133 (listeners PCM), 145-162,292-303 (listeners photo)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/services/EyevueAiService.java)

🔍 **Analyse** : Au démarrage, le service :
1. crée un décodeur Opus : `OpusBridge.createDecoder(16000, 1)` (16 kHz, mono) ;
2. ouvre le socket cloud : `AiWebSocketManager.getInstance().startSocket(this, f00.W, f00.X)` (voir §10.5 pour `f00.W`/`f00.X`) ;
3. enregistre les écouteurs BLE sur le routeur de réponses : `setOnPcmDataListener`, `setOnAiPhotoListener`, `setOnDevicePhotoRecognitionListener`, et s'inscrit comme `AsrDataListener` auprès d'`AiWebSocketManager`.

Le commandId BLE 151 est reçu à la fois par `OnPcmDataListener.onPcmStart()` (fonctionnel : reconnecte le socket si besoin puis appelle `AiWebSocketManager.startAiAsr(false)`) et par `OnAiStartListener.onAiStart()` dans `EyevueAiFragment` (purement UI/permissions : vérifie les autorisations notifications/localisation/GPS et le service démon, puis bascule l'interface en état « écoute »).

⚠️ **Asymétrie notable** : le pendant symétrique de `onPcmStart()`, `onPcmEnd()` (censé réagir au commandId 153, l'autre moitié de l'alias triple documenté au §6.1/§9.3), **a un corps de fonction entièrement vide** (`EyevueAiService.java:104-106`). L'application ne fait donc rien de particulier à la réception d'une éventuelle fin de flux signalée par les lunettes — c'est la coupure de sa propre réémission vers le cloud (`isMutePcmByte`, §10.6) qui joue ce rôle en pratique, pas un traitement dédié au commandId 153. Voir §15.19 pour l'investigation complète et ses implications sur le comportement observé en conditions réelles.

---

### 10.5 Décodage audio et upload vers le cloud

📄 **Source** : [EyevueAiService.java:97-102 (onPcmData), 577-590 (processAudioData), 592-602 (shortsToBytesWithByteBuffer)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/services/EyevueAiService.java)

🔍 **Analyse** : `OpusCmdBean.recoverByBytes(payload).opusBytes` (§7.12) arrive par tranches de 40 octets ; chaque tranche est décodée via `OpusBridge.decode(decoderHandle, frame40, shortBuf[1920])`, puis le `short[]` PCM résultant est reconverti en octets little-endian et transmis à `AiWebSocketManager.getInstance().send(byte[])`. Les trames binaires sortantes ne portent aucun en-tête applicatif (elles sont remplacées par 640 octets nuls lorsque `isMutePcmByte` est actif, un mécanisme de coupure du micro pendant que l'IA répond).

---

### 10.6 `AiWebSocketManager` : transport, authentification et protocole applicatif

📄 **Source** : [AiWebSocketManager.java (1039 lignes, lu en entier)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/AiWebSocketManager.java), [defpackage/f00.java](./reverse/com.eyevue.glassapp/sources/defpackage/f00.java)

**Endpoint et authentification** — constantes hardcodées dans `defpackage/f00.java` :
```java
f00.b0 = "wss://ai.watchfun.cn/ws/v1/realtime?"       // endpoint principal
f00.c0 = "wss://ai.watchfunai.com/ws/v1/realtime?"    // domaine de secours prévu
f00.W  = "5a7TD6ySQtOzlezc"                           // appId
f00.X  = "T564hxqDRVnURO1ZtrWRg6jRNEQjq4m3"            // apiSecret
```

`startSocket(Context, appId, apiSecret)` (`AiWebSocketManager.java:689-704`) initialise `baseUrl = f00.b0`, `targetHost = "ai.watchfun.cn"`. Les en-têtes HTTP d'authentification, construits par `buildHttpHeader()` (`AiWebSocketManager.java:243-252`), sont :
```
x-request-appid: <appId>
x-request-timestamp: <horodatage Unix en secondes>
x-request-sign: MD5(appId + apiSecret + timestamp)
Host: ai.watchfun.cn
```

🔍 **Analyse** : c'est un schéma de secret partagé statique, sans nonce autre que l'horodatage — le couple `appId`/`apiSecret` est en dur dans l'APK et réutilisé tel quel dans un module de traduction sans rapport (`GptTransPresenter.java:90`, `GptAiTextToAudioPresenter.java:74`), signe d'un secret applicatif unique partagé entre plusieurs fonctionnalités. Le transport websocket (`defpackage/lph.java`, 639 lignes) est une copie vendorisée et renommée de la bibliothèque *Java-WebSocket* ; la connexion utilise `TLSv1.2` avec le magasin de certificats système par défaut (pas d'épinglage de certificat), et la vérification du nom d'hôte est activée (`setEndpointIdentificationAlgorithm("HTTPS")`).

📌 **Affirmation** : le mécanisme de bascule vers le domaine de secours (`switchBackupDomainIfNeeded`) est du code mort — les deux branches de sa condition assignent la même valeur.

📄 **Source** : [AiWebSocketManager.java:436-458](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/AiWebSocketManager.java)

💻 **Extrait de Code** (verbatim) :
```java
if (f00.c0.equals(this.baseUrl)) {
    this.baseUrl = f00.b0; this.targetHost = "ai.watchfun.cn";
} else {
    this.baseUrl = f00.b0; this.targetHost = "ai.watchfun.cn";
}
```

🔍 **Analyse** : quelle que soit la branche empruntée après une `UnknownHostException`/`SSLException`/timeout, le client se reconnecte toujours à `ai.watchfun.cn` (`b0`) — le domaine `ai.watchfunai.com` (`c0`) n'est en réalité jamais atteint : la bascule de secours ne fonctionne pas.

**Message sortant de démarrage de session** (`startAiAsr(boolean isPhotoRecognition)`, `AiWebSocketManager.java:628-687`), structure JSON reconstituée depuis le code de sérialisation :
```json
{"command":"startRealtimeSpeechChat","isSupportPhoto":true,"latitude":"<lat>","longitude":"<lon>",
 "mode":"duplex","audioIsNeedHead":true,"audioType":"1","audioFormat":"mp3","outputSampleRate":"16000",
 "role":6,"roleName":"","realtimeProvider":-1,"language":"<locale>","name":"<optionnel>"}
```
Un `ping` `{"command":"ping","timestamp":...}` est envoyé toutes les 10 s ; l'arrêt de session envoie `{"command":"stopRealtimeSpeechChat"}`.

**Messages entrants** (`onMessage(String)`, `AiWebSocketManager.java:888-1036`), par champ `type` :

| Type | Bean associée | Effet |
|---|---|---|
| `pong` | — | accusé de keepalive |
| `startSpeechRecognition` | — | annule le minuteur « pas de voix détectée » |
| `empty_asr` | — | réarme le minuteur « pas de voix détectée » |
| `clearPlayingAudio` | — | met en pause et vide la file audio MP3 |
| `realtimeError` | — | arrête l'audio, `stopAiNoStopAudio()` |
| `audioEnd` | — | marque la fin du flux MP3 |
| `realtimeStarted` | — | nouvelle session (`curStartTimeId`) |
| `realtimeStopped` | — | vide le texte ASR/IA en attente vers l'écouteur, `exitAiMsg()` |
| `realtimeChat` | `AiMessageBean{messageId, status, text, type}` | réponse texte incrémentale de l'IA ; finale quand `status == "recognized"` |
| `visual_qa` | `AiPhotoBean{content, params[], query, type}` | le serveur demande au client de capturer et d'envoyer une photo, avec une question (`query`) associée — voir §10.7 |
| `general_command` / `telephone` | `AiCommandBean{content, query, queryDesc[], type}` | intentions de contrôle de l'appareil (volume, musique, photo, enregistrement, appel, alarme) |
| `transcribe` | `WsMessageBean{text, startTimeId, status, ...}` | transcription ASR partielle/finale de la voix de l'utilisateur ; à la transcription finale, un son d'attente est joué (`ai_thinking_music`) et, hors mode duplex, le micro est coupé (`isMutePcmByte=true`) le temps de la réponse |

**Cycle de vie/timeouts** : `NO_SPEAK_TIME=5000ms`, `AI_ANSWER_TIME_OUT=30000ms`, keepalive `10000ms`. En cas de fermeture, une reconnexion est planifiée après 2000 ms ; après 5 tentatives consécutives, `onReconnectFail()` est déclenché.

---

### 10.7 Flux de description de photo (« visual QA »)

Deux déclencheurs indépendants alimentent la même commande websocket `identifyImage` — il n'existe pas de canal REST séparé pour la description de photo, tout passe par la même connexion `AiWebSocketManager`.

📌 **Affirmation A — déclenché par l'appareil** : la commande BLE `DEVICE_PHOTO_RECOGNITION` (0x0A) déclenche une capture et une description pure (sans question).

📄 **Source** : [EyevueAiService.java:145-162](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/services/EyevueAiService.java)

🔍 **Analyse** : `OnDevicePhotoRecognitionListener.onDevicePhotoRecognition()` positionne un indicateur interne à `true`, attend 500 ms, appelle `AiWebSocketManager.startAiAsr(true)`, puis immédiatement `ModUtils.sendViaBle().takePhoto(Command.Param.TAKE_PHOTO_HIGH_QUALITY)`.

📌 **Affirmation B — déclenché par l'IA en cours de conversation** : le serveur peut poser une question visuelle à tout moment via le message `visual_qa`.

📄 **Source** : [EyevueAiService.java:292-303](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/services/EyevueAiService.java)

🔍 **Analyse** : `AiPhotoBean.getQuery()` est mémorisée puis `ModUtils.sendViaBle().takePhoto(TAKE_PHOTO_HIGH_QUALITY)` est déclenchée — même mécanisme de capture, mais la question de l'utilisateur/serveur est conservée pour être renvoyée avec la photo.

**Assemblage et envoi** — la photo est reconstituée par le mécanisme déjà documenté au §9.3 (commandId 151 réinitialise `photoBuffer`, 152 accumule les chunks JPEG, 153 ou le timeout de 6 s livre le fichier complet à `OnAiPhotoListener.onAiPhoto(byte[])`). `EyevueAiService` sauvegarde ensuite le JPEG sur le disque, l'encode en base64 (`Base64.encodeToString(bytes, Base64.NO_WRAP)`), puis envoie :
```json
{"command":"identifyImage","query":"<query ou vide>",
 "base64Images":["data:image/jpeg;base64,<...>"],
 "isVisualQuestionIncluded": <false pour A, true pour B>,
 "language":"<locale>"}
```

🔍 **Analyse** : cas A → `isVisualQuestionIncluded=false`, question vide (légende pure) ; cas B → `isVisualQuestionIncluded=true` avec la question fournie par le serveur. La réponse revient comme un `realtimeChat` texte accompagné d'un flux MP3, exactement comme une réponse vocale ordinaire (§10.6).

---

### 10.8 Sortie audio de l'assistant : lecture côté téléphone

📄 **Source** : [AiWebSocketManager.java:857-871 (onMessage binaire), AudioHeaderExtractor.java, AiAudioManager.java, AiMp3NewPlayerThread.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/)

🔍 **Analyse** : les trames binaires websocket portent un en-tête de 12 octets : 8 octets big-endian `startTimeId` (long) + 4 octets big-endian `messageId` (int), suivis des octets audio MP3 bruts. Le fichier est écrit sur `<curPcmOutputPath>/<startTimeId>_<messageId>.mp3` puis transmis à `AiAudioManager.addMp3AudioData()` → `AiMp3NewPlayerThread` (pipeline `Mp3NewStreamDataSource` + ExoPlayer), routé vers l'écouteur/haut-parleur du téléphone via `AiAudioManager.switchAudioChannel`/`setPcmAudioEarpieceMode`. Les réponses texte et audio sont corrélées par la même paire `startTimeId`/`messageId`.

---

### 10.9 Historique local des conversations (`AiChatMessage`)

📄 **Source** : [database/aichat/AiChatMessage.java, AiChatMessageDao.java, AiChatMessageDatabase.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/database/aichat/)

🔍 **Analyse** : base de données Room, table `AiChat` (version 1, `allowMainThreadQueries()`). Entité `AiChatMessage` : `id` (PK auto), `content`, `imagePath`, `messageTime` (long), `msgId`, `msgType` (`1001`=texte utilisateur, `2001`=texte IA, `1002`=photo), `voicePath` (chemin du MP3 de réponse). Le Dao expose `getAll()`, `getLatestTen()` (malgré son nom, sans clause `LIMIT` — retourne en réalité tout l'historique trié par `messageTime DESC`), `insert` (`onConflict=REPLACE`), `deleteAll()`, `deleteSelectData(messageTime)`. Stockage purement local pour l'interface `EyevueAiFragment`, sans synchronisation serveur.

---

### 10.10 Identification du backend et des modèles d'IA

🔍 **Analyse** : l'application ne parle pas directement à un fournisseur d'IA public — elle passe par un backend propriétaire opéré par « Watchfun » (`ai.watchfun.cn`, avec un domaine de secours `ai.watchfunai.com` jamais réellement atteint, voir §10.6), qui joue le rôle de proxy/BFF vers un ou plusieurs moteurs d'IA en amont :
- Un contrôle de débogage caché dans `EyevueAiFragment` (accessible par 5 taps successifs, actif seulement si `realtimeProvider == -1`) permet de basculer manuellement le moteur vocal temps réel entre un modèle étiqueté « Microsoft » et un modèle étiqueté « Ali » (Alibaba), via des toasts explicites (« AI切换Microsoft model » / « AI切换Ali model ») — cette valeur est transmise telle quelle dans le champ `realtimeProvider` du message `startRealtimeSpeechChat` (§10.6).
- Un module voisin, distinct (`com/watchfun/aichat/ChatAiFragment.java`, `com/watchfun/transcommon/Constant.java`), destiné à une fonctionnalité de chat texte différente, référence explicitement les constantes `AI_MODEL_QWEN="Qwen"`, `AI_MODEL_OPENAI="openai"`, `AI_MODEL_DOUBAO_DEEPSEEK="doubao-deepseek"` — confirmant que le backend Watchfun fait office de façade vers OpenAI, Alibaba Qwen et ByteDance Doubao/DeepSeek pour d'autres fonctionnalités de la même famille d'applications.

Aucune URL `api.openai.com`, aucun SDK Baidu/Azure/Tencent Cloud direct, et aucune implication d'iFlytek n'ont été trouvés dans le chemin de code spécifique aux lunettes.

---

### 10.11 Le SDK iFlytek AIKit est vendorisé mais inutilisé

📄 **Source** : [com/iflytek/aikit/core/AiHelper.java (828 lignes)](./reverse/com.eyevue.glassapp/sources/com/iflytek/aikit/core/AiHelper.java), [com/platon/offlinesdk/ivw/IVWActivity.java](./reverse/com.eyevue.glassapp/sources/com/platon/offlinesdk/ivw/IVWActivity.java), `AndroidManifest.xml`

🔍 **Analyse** : `AiHelper.java` est l'enveloppe Java du SDK natif iFlytek AIKit (`System.loadLibrary("AIKIT")`), exposant reconnaissance vocale/mot de réveil en streaming, chat LLM, et synthèse vocale. Ses seuls points d'appel dans toute l'arborescence décompilée sont (a) la propre colle interne du SDK et (b) des activités de démonstration fournies par iFlytek (`IVWActivity.java`, mot-clé par défaut « 你好小迪 », licence codée en dur « e867a88f2 » ; `XTTSActivity.java`, `TestActivity.java`). **Aucune de ces trois activités n'est déclarée dans `AndroidManifest.xml`**, et une recherche de `AiHelper` dans `com/eyevue/**` et `com/watchfun/**` ne retourne aucune correspondance. Ce SDK, bien que présent dans l'APK (code Java et bibliothèque native), n'est donc jamais réellement exécuté par l'application livrée — le mot de réveil « Hi Luma » réel est détecté par le firmware des lunettes et signalé par BLE (§10.1/§10.3), sans intervention d'iFlytek.

---

### 10.12 Constats notables (robustesse et sécurité)

- **Bascule de secours cassée** (§10.6) : le domaine `ai.watchfunai.com` n'est jamais atteint, quelle que soit la cause de la déconnexion.
- **Secret partagé statique codé en dur** : `appId`/`apiSecret` sont extraits directement de l'APK et réutilisés tels quels dans un module sans rapport (traduction) ; la signature `MD5(appId+secret+timestamp)` est trivialement rejouable dans la même seconde et entièrement reconstituable par quiconque décompile l'application.
- **Aucun épinglage de certificat** sur le websocket IA, protocole limité à TLS 1.2.
- **SDK iFlytek AIKit entièrement mort** : bibliothèque native et activités de démonstration embarquées sans aucun bénéfice fonctionnel, au prix d'une taille d'APK et d'une surface de code inutilement accrues.
- `AiChatMessageDao.getLatestTen()` porte un nom trompeur : sans clause `LIMIT`, elle retourne tout l'historique, que `EyevueAiFragment` traite pourtant comme « les dix derniers messages ».
- `AudioHeaderExtractor.java` contient un reliquat de code de test (`main()` référençant un chemin Windows `D:\chunk_1.pcm`), manifestement du code de développement livré en production.
- Le sélecteur de moteur Microsoft/Ali (§10.10) et un interrupteur de débogage à 10 taps (sauvegarde de PCM de test) sont des points d'accès de diagnostic laissés actifs dans la version livrée de l'application.
- Le repli à 6 s du transfert photo (§9.3) peut transmettre un JPEG partiel/corrompu à l'IA de description si le dernier chunk BLE n'arrive jamais.

### 10.13 Aucun prompt système n'est visible côté client — le « personnage » Luma est entièrement défini côté serveur

📌 **Question posée** : au-delà de l'identification du backend/modèle (§10.10), quel texte de prompt (instructions système, personnalité « Luma », etc.) l'application envoie-t-elle réellement au modèle ?

🔍 **Analyse** : une recherche exhaustive dans l'arborescence décompilée (`com/eyevue/**` et `com/watchfun/**`) de tout littéral ressemblant à un prompt système — motifs anglais (« you are », « system prompt », « instructions ») et chinois (« 你是 », « 扮演 », « 人设 », « 角色设定 ») — ne retourne **aucune correspondance**. Tous les messages sortants vers le backend IA (§10.6/§10.7) sont strictement structurels : `startRealtimeSpeechChat` ne transporte que des paramètres de contrôle (`mode`, `role` (entier), `roleName` (chaîne, vide par défaut), `realtimeProvider` (entier), langue, coordonnées GPS) plus le flux audio PCM brut ; `identifyImage` ne transporte que l'image encodée et une question optionnelle. **Aucun de ces messages ne contient de texte d'instruction ou de personnalité** — il n'existe donc aucun prompt système à extraire de l'application elle-même.

Les seuls champs qui s'en approchent sont eux aussi des identifiants opaques résolus côté serveur, pas du texte de prompt :
- `aiModelRoleId`/`aiModelRoleName` (`ProjectInfoBean`, §7 / `HomeFragment.java:723-725,735`) → transmis tels quels comme `role`/`roleName` dans `startRealtimeSpeechChat` ; probablement un identifiant de personnage/voix choisi par le projet client, pas un prompt.
- `useInstructionCode` (`ProjectInfoBean.getUseInstructionCode()` → `iv6.e`) : ne sert **pas** à l'IA conversationnelle — il n'est consommé que par `EyevueGuideActivity.requestData(iv6.e)` (`EyevueGuideActivity.java:298,307,319`), l'écran de guide/tutoriel de première utilisation. Aucun rapport avec le pipeline IA.

**Conclusion** : la personnalité « Luma » (nom, ton, limites de ce qu'elle accepte de faire) est très probablement injectée entièrement côté serveur Watchfun, au moment où celui-ci reçoit `role`/`roleName`/`realtimeProvider` — elle échappe totalement à l'analyse statique du client. Il est impossible d'extraire le prompt système réel sans accès au backend `ai.watchfun.cn` lui-même.

⚠️ **Ne pas confondre avec l'outil `ble_probe`** : le tool de test `HiLumaDemo.swift` (`app/tools/ble_probe/Sources/e09_reverse/HiLumaDemo.swift`) construit son propre prompt système et ses propres outils (function calling) pour reproduire un comportement d'assistant similaire, mais via **Mistral AI**, un backend totalement différent choisi par commodité de test — ce n'est ni une extraction ni une reproduction du vrai prompt Watchfun/« Hi Luma », seulement une démonstration indépendante du concept.

## 11. Exemples de Communication Complets

### 11.1 Obtenir le Niveau de Batterie

📌 **Affirmation** : `getDevicePower()` envoie la commande `GET_BATTERY` (23/0x17) avec le paramètre `Command.Param.BATTERY_CAPACITY` (0).

📄 **Source** : [SendCommandViaBle.java:186-188 (getDevicePower), 36-43 (configSendCommand)](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java)

💻 **Extrait de Code** (verbatim) :
```java
public void getDevicePower() {
    configSendCommand(23, Command.Param.BATTERY_CAPACITY);
}

private void configSendCommand(int command, int param) {
    Datagram datagram = new Datagram();
    datagram.leHeader.commandId = command;
    CommonBean commonBean = new CommonBean();
    commonBean.value = param;
    datagram.leHeader.setPayload(commonBean.convertBytes());
    sendCommand(datagram.convertLeHeaderToBytes());
}
```

📌 **Affirmation** : la trame BLE complète pour `GET_BATTERY` est `[0xAB, 0x55, 0x00, 0x02, 0x17, 0x17]`.

💻 **Calcul** :
```
SOF : 0xAB 0x55
Length : 0x0002 (commandId + crc)
Command ID : 0x17 (GET_BATTERY)
CRC : 0x17 (somme de 0x17)

Trame : [0xAB, 0x55, 0x00, 0x02, 0x17, 0x17]
```

🔍 **Analyse** : La réponse est reçue sur `UUID_CMD_NOTIFY`, sous le même commandId `23`, et décodée par `BatteryBean` (§7.2) — la notification spontanée `APP_RECEIVE_BATTERY` (83) est une commande différente, décodée par `ReciveBatteryBean` (§7.13), avec un encodage distinct.

---

### 11.2 Prendre une Photo

📌 **Affirmation** : `takePhoto(int style)` envoie `TAKE_PHOTO` (34/0x22) avec `style` en paramètre (`TAKE_PHOTO_THUMBNAIL`=48 ou `TAKE_PHOTO_HIGH_QUALITY`=49).

📄 **Source** : [SendCommandViaBle.java:354-356](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java)

💻 **Extrait de Code** (verbatim) :
```java
public void takePhoto(int style) {
    configSendCommand(34, style);
}
```

📌 **Affirmation** : la trame BLE pour `TAKE_PHOTO` en haute qualité est `[0xAB, 0x55, 0x00, 0x03, 0x22, 0x31, 0x53]`.

💻 **Calcul** :
```
SOF : 0xAB 0x55
Length : 0x0003 (commandId + param + crc)
Command ID : 0x22 (TAKE_PHOTO)
Param : 0x31 (49 = TAKE_PHOTO_HIGH_QUALITY)
CRC : 0x22 + 0x31 = 0x53

Trame : [0xAB, 0x55, 0x00, 0x03, 0x22, 0x31, 0x53]
```

🔍 **Analyse** : c'est cette même trame (paramètre 49) que déclenche le flux de description de photo par l'IA (§10.7).

---

### 11.3 Synchronisation de l'Heure

📌 **Affirmation** : `assemble0x59CmdWithSecondTimestamp` construit une trame de 12 octets pour la commande `TIME` (0x59), avec un timestamp encodé sur 6 octets (année-2000, mois, jour, heure, minute, seconde).

📄 **Source** : [SendCommandViaBle.java:20-34](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java)

💻 **Extrait de Code** (verbatim) :
```java
private byte[] assemble0x59CmdWithSecondTimestamp(long secondTimestamp) {
    byte[] bArr = {-85, BuiltinOptions.WhereOptions};
    Calendar calendar = Calendar.getInstance();
    calendar.setTimeInMillis(secondTimestamp);
    byte[] bArr2 = {(byte) (calendar.get(1) + ij1.M2), (byte) (calendar.get(2) + 1),
                   (byte) calendar.get(5), (byte) calendar.get(11),
                   (byte) calendar.get(12), (byte) calendar.get(13)};
    byte[] bArr3 = {(byte) 0, (byte) 8};
    int i = 89;
    for (int i2 = 0; i2 < 6; i2++) {
        i += bArr2[i2] & 255;
    }
    byte b = (byte) (i & 255);
    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
    byteBufferAllocate.put(bArr).put(bArr3).put(BuiltinOptions.QuantizeOptions).put(bArr2).put(b);
    return byteBufferAllocate.array();
}
```

🔍 **Analyse** :
- `bArr = {-85, WhereOptions}` = `{0xAB, 0x55}` (`BuiltinOptions.WhereOptions = 85 = 0x55`, une constante TensorFlow Lite détournée pour sa seule valeur numérique — sans rapport avec le protocole).
- `bArr3 = {0, 8}` = longueur `0x0008` (commandId + 6 octets de timestamp + crc).
- `BuiltinOptions.QuantizeOptions = 89 = 0x59` porte le Command ID `TIME`.
- `calendar.get(1) + ij1.M2` encode l'année avec un décalage `ij1.M2 = -2000`, soit année − 2000 sur un seul octet (limite à l'année 2255).
- CRC : somme de `[0x59, année-2000, mois, jour, heure, minute, seconde]` masquée sur 8 bits.

---

## 12. Séquences Typiques

### 12.1 Séquence de Connexion

📌 **Affirmation** : la séquence de connexion comporte des temporisations explicites (1 s puis 3 s après la découverte des services) et un appairage OS automatique.

📄 **Source** : voir §8.2

💻 **Séquence** :
```
1. startScan() — scan BLE (timeout 8 s, BlueConstant.SCAN_TIMEOUT)
   → onScanResult() — appareil trouvé

2. connect(address) — connectGatt(..., TRANSPORT_LE)
   → timeout dédié armé à 30 000 ms (connectTimeOutRun)
   → onConnectionStateChange(STATE_CONNECTED) → discoverServices() uniquement
     (isConnected n'est pas encore vrai à ce stade)

3. onServicesDiscovered()
   → + 1000 ms : setupCharacteristics(gatt) — active UUID_CMD_NOTIFY
   → + 3000 ms (après découverte) : requestConnectionPriority(1), requestMtu(512)

4. + 500 ms (après setupCharacteristics) : activation de UUID_PHOTO_NOTIFY
   → isCmdNotify / isPhotoNotify positionnés de façon asynchrone dans
     onDescriptorWrite(), uniquement si status == 0

5. onMtuChanged()
   → SI isCmdNotify && isPhotoNotify : isConnected=true, connectionCallback.onConnected(),
     puis BluetoothUtil.createBond(device, 1) déclenché automatiquement
   → SINON : disconnect()
```

---

### 12.2 Séquence de Récupération de Photo

📌 **Affirmation** : voir le détail complet au §9.3.

💻 **Séquence** :
```
1. appGetThumbnailImageCount() — commande 0x40 (APP_PULL_THUMBNAIL_COUNT)
   → réponse APP_RECEIVE_THUMBNAIL_COUNT (0x42), décodée par CommonValue2Bean (§7.7)

2. appPullThumbnailImageStatus(type) — commande 0x37 (APP_PULL_THUMBNAIL_STATUS)

3. appPullImage(type) — commande 0x36 (APP_PULL_PHOTO)
   → notifications sur UUID_PHOTO_NOTIFY, parsées via FileDatagram (§9.1-9.2)

4. PHOTO_START (0x97) → réinitialisation du tampon photo
   PHOTO_TRANS (0x98) → accumulation des chunks
   PHOTO_END (0x99) → livraison du fichier complet (aucune vérification de CRC, §9.2)
```

🔍 **Analyse** : le code `0x97` est partagé avec `APP_PULL_HIGH_QUALITY_STATUS` et, sur le canal de commande général, avec le début de flux vocal IA (§10.3) ; son interprétation dépend du canal de réception (`UUID_PHOTO_NOTIFY` vs `UUID_CMD_NOTIFY`).

---

### 12.3 Séquence de Description de Photo par l'IA

📌 **Affirmation** : voir le détail complet au §10.7.

💻 **Séquence** :
```
1. Déclencheur : commande BLE DEVICE_PHOTO_RECOGNITION (0x0A) OU message serveur "visual_qa"

2. AiWebSocketManager.startAiAsr(true) (cas déclenché par l'appareil)

3. TAKE_PHOTO (0x22, param 49=haute qualité) → transfert via FileDatagram (§12.2)

4. Photo assemblée → encodage base64 → envoi "identifyImage" sur le websocket IA

5. Réponse : texte "realtimeChat" + flux audio MP3, lus sur le haut-parleur du téléphone
```

---

### 12.4 Séquence de Mise à Jour OTA (WiFi)

📌 **Affirmation** : voir le détail complet au §9.4 — le firmware transite par HTTP sur WiFi, pas par `FileDatagram`/BLE.

💻 **Séquence** :
```
1. apWifiOta() — commande WIFI_OTA (0x63) avec paramètre WIFI_OTA_AP (48)
   → les lunettes ouvrent un point d'accès WiFi temporaire

2. Échange des identifiants WiFi via WifiCmdBean (SSID, §7.5)

3. Transfert du fichier firmware par requête HTTP (OkHttp) vers l'adresse du
   groupe Wi-Fi Direct (ex. http://192.168.49.207/?custom=1&cmd=5001&par=1)

4. Réception de WIFI_OTA_RESULT (0x96) sur UUID_CMD_NOTIFY, décodée par
   WifiOtaResultBean (§7.20) : isSuccess comparé à Command.Param.WIFI_OTA_SUCCESS (1)
```

---

## 13. Conclusion et Recommandations

### 13.1 Résumé des Découvertes

📌 **Résumé** : Le protocole BLE des lunettes Eyevue utilise :
- **UUIDs personnalisés** : Service `0000aa12-…`, Write `0000aa13-…`, Notify `0000aa14-…`, Photo Notify `0000aa15-…`.
- **Structure de trame** (canal commandes) : SOF (2) + Length (2) + Command ID (1) + Payload (n) + CRC (1).
- **Deux SOF côté BLE** : `0xAB 0x55` (App→Lunettes) et `0xAC 0x55` (Lunettes→App), plus un SOF SPP `0x52 0x58` partagé avec le transfert de fichiers.
- **CRC** : somme simple modulo 256 sur `commandId+payload` (canal commandes) — schéma différent (SOF+adresse, en deux parties 8/16 bits) pour le canal fichiers (§5.4/9.1), non vérifié à la réception.
- **65 commandes** et **89 paramètres** dans `Command.java` (§14).
- **21 Beans** de décodage/encodage (§7).
- **Connexion** en plusieurs étapes temporisées, avec appairage OS automatique (§8).
- **Transfert de fichiers** en réception seule ; **OTA firmware par HTTP/WiFi**, pas par BLE (§9).
- **Assistant vocal et IA** : mot de réveil détecté par le firmware des lunettes, flux micro remonté par BLE (Opus) puis transcodé et relayé vers un backend cloud propriétaire (« Watchfun ») via WebSocket, avec bascule possible entre moteurs IA « Microsoft » et « Ali » ; réponse audio jouée sur le téléphone, pas sur les lunettes (§10).

### 13.2 Implémentation de Référence

💻 **Code de Référence** (reconstruction pédagogique du format de trame « commandes ») :
```java
public class EyevueBleProtocol {
    public static final String UUID_SERVICE = "0000aa12-0000-1000-8000-00805F9B34FB";
    public static final String UUID_CMD_WRITE = "0000aa13-0000-1000-8000-00805F9B34FB";
    public static final String UUID_CMD_NOTIFY = "0000aa14-0000-1000-8000-00805F9B34FB";
    public static final String UUID_PHOTO_NOTIFY = "0000aa15-0000-1000-8000-00805F9B34FB";

    public static final int GET_BATTERY = 0x17;
    public static final int TAKE_PHOTO = 0x22;
    public static final int TIME = 0x59;

    public static byte[] createBleFrame(int commandId, byte[] payload) {
        int length = 1 + (payload != null ? payload.length : 0) + 1;
        ByteBuffer buffer = ByteBuffer.allocate(5 + (payload != null ? payload.length : 0));
        buffer.put((byte) 0xAB);
        buffer.put((byte) 0x55);
        buffer.put((byte) ((length >> 8) & 0xFF));
        buffer.put((byte) (length & 0xFF));
        buffer.put((byte) commandId);
        if (payload != null) buffer.put(payload);
        int crc = commandId;
        if (payload != null) for (byte b : payload) crc += (b & 0xFF);
        buffer.put((byte) (crc & 0xFF));
        return buffer.array();
    }

    public static class ParsedFrame {
        public int sof, length, commandId, crc;
        public byte[] payload;
    }

    public static ParsedFrame parseBleFrame(byte[] data) {
        ParsedFrame frame = new ParsedFrame();
        frame.sof = ((data[0] & 0xFF) << 8) | (data[1] & 0xFF);   // 0xAB55 émis, 0xAC55 attendu en réponse
        frame.length = ((data[2] & 0xFF) << 8) | (data[3] & 0xFF);
        frame.commandId = data[4] & 0xFF;
        int payloadLength = frame.length - 2;
        if (payloadLength > 0) {
            frame.payload = new byte[payloadLength];
            System.arraycopy(data, 5, frame.payload, 0, payloadLength);
        }
        frame.crc = data[data.length - 1] & 0xFF;
        return frame;
    }

    public static boolean verifyCrc(ParsedFrame frame) {
        int calculatedCrc = frame.commandId;
        if (frame.payload != null) for (byte b : frame.payload) calculatedCrc += (b & 0xFF);
        return (calculatedCrc & 0xFF) == frame.crc;
    }
}
```

🔍 **Analyse** : ceci est une réimplémentation pédagogique du format « commandes » uniquement (§4-5) ; elle ne couvre pas le format `FileDatagram` (§9) ni le protocole applicatif IA (§10), structurellement différents.

### 13.3 Commandes Essentielles à Implémenter

| Priorité | Commande | Code (Hex) | Description | Paramètres |
|----------|----------|------------|-------------|------------|
| **Haute** | GET_BATTERY | 0x17 | Niveau de batterie | Aucun |
| **Haute** | TAKE_PHOTO | 0x22 | Prendre une photo | 48=miniature, 49=haute qualité |
| **Haute** | DEVICE_PHOTO_RECOGNITION | 0x0A | Déclenche la capture + description IA | Aucun |
| **Haute** | APP_RECEIVE_DEVICE_INFO | 0x55 | Infos firmware (BT/ISP/device) | Aucun |
| **Haute** | TIME | 0x59 | Synchronisation heure | 6 octets (année-2000, mois, jour, h, min, s) |
| **Moyenne** | BRIGHTNESS | 0x01 | Réglage luminosité | 48=faible, 49=moyen, 50=élevé |
| **Moyenne** | RECORD_VIDEO | 0x23 | Démarrer l'enregistrement | Aucun |
| **Moyenne** | STOP_RECORD | 0x24 | Arrêter l'enregistrement | Aucun |
| **Moyenne** | CONTROL_MUSIC | 0x31 | Pause/lecture musique | 0=pause, 1=lecture |
| **Moyenne** | SWITCH_MUSIC | 0x30 | Piste précédente/suivante | 0=précédent, 1=suivant |
| **Faible** | WIFI_OTA | 0x63 | Déclencher la mise à jour OTA (transfert réel par HTTP, §9.4) | 48=AP, 49=P2P |

### 13.4 Recommandations pour l'Implémentation

📌 **Recommandation 1** : valider le CRC des trames reçues sur le canal commandes avant traitement — le code d'origine ne le fait pas systématiquement (aucune vérification de CRC côté réception fichiers, §9.2).

📌 **Recommandation 2** : gérer un timeout par commande (2 s, `BlueConstant.DEFAULT_SEND_CMD_TIMEOUT`) et, séparément, le retry au niveau de l'écriture BLE (3 tentatives, 100 ms d'intervalle, `BleCore.MAX_WRITE_RETRY_COUNT`, §8.4) — deux mécanismes distincts.

📌 **Recommandation 3** : respecter un espacement minimal de 50 ms entre écritures consécutives (`writeNextIfIdle`, §8.4).

📌 **Recommandation 4** : activer `UUID_CMD_NOTIFY` puis, environ 500 ms plus tard, `UUID_PHOTO_NOTIFY` — et ne considérer la connexion comme opérationnelle qu'après confirmation asynchrone des deux (`onDescriptorWrite`, §8.3).

📌 **Recommandation 5** : ne pas s'appuyer sur `FileDatagram` pour émettre des fichiers vers les lunettes — ce chemin de code est mort dans l'application d'origine (§9.2) ; pour l'OTA, reproduire le mécanisme HTTP/WiFi réel (§9.4).

📌 **Recommandation 6** : pour reproduire l'assistant vocal, prévoir une intégration avec un service de reconnaissance/synthèse externe et un protocole WebSocket dédié plutôt que d'attendre que le protocole BLE porte cette logique — celui-ci ne fait que relayer un flux micro brut et des commandes de capture photo (§10).

📌 **Recommandation 7** : si un backend IA propriétaire est reconstruit, éviter le schéma d'authentification à secret statique observé (§10.6/§10.12) — préférer un jeton à courte durée de vie négocié côté serveur plutôt qu'un secret embarqué dans l'APK.

### 13.5 Limitations et Travaux Futurs

📌 **Limitation 1** : plusieurs commandes n'ont pas été testées sur un appareil réel (`WIFI_OTA`, `APP_LIVE` — mécanisme complet analysé au §9.6 —, la famille `ACTION_SYNC_*`).

📌 **Limitation 2** : le contenu exact des réponses `general_command`/`telephone` (§10.6) et l'ensemble des intentions reconnues côté serveur n'ont pas été exhaustivement catalogués.

📌 **Limitation 3** : les codes d'erreur explicites (au-delà des booléens succès/échec comme `WIFI_OTA_RESULT`) ne sont pas identifiés dans le protocole BLE.

📌 **Limitation 4** : l'impact des différentes versions de firmware sur le protocole (en particulier sur le mot de réveil vocal, §10.1) reste à déterminer empiriquement.

### 13.6 Outils Recommandés

1. **nRF Connect** (Android/iOS) : scanner et se connecter aux appareils BLE.
2. **Wireshark** avec plugin BLE (ou capture HCI snoop Android) : capturer et analyser le trafic BLE réel.
3. **Android Studio** : développer et déboguer une application de test.
4. **JADX** : décompiler l'APK et analyser le code.
5. **mitmproxy / Charles** : intercepter le trafic WebSocket vers `ai.watchfun.cn` pour observer le protocole IA en conditions réelles (§10.6).

## 14. 📋 Tableau Complet des Commandes

Ce tableau constitue la table de référence de ce document ; toutes les autres sections y renvoient plutôt que de dupliquer les valeurs.

### 14.1 Commandes principales (`Command`, 65 constantes), triées par valeur hexadécimale

| Hex | Décimal | Nom | Ligne | Type | Description / Paramètres |
|---|---|---|---|---|---|
| 0x01 | 1 | BRIGHTNESS | 27 | CMD | Luminosité — 48=faible, 49=moyen, 50=élevé |
| 0x02 | 2 | RECORD_TIME | 54 | CMD | Durée d'enregistrement — 60/180/300/420/600 s |
| 0x03 | 3 | MIC_SETTING | 47 | CMD | Réglage micro |
| 0x04 | 4 | WEAR_DETECT | 67 | CMD | Détection de port — 48=off, 49=on |
| 0x06 | 6 | VOICE_COMMAND | 66 | CMD | Commande vocale — 48=off, 49=on |
| 0x07 | 7 | GESTURE_SWIPE_FRONT | 39 | NTF | Geste : balayage avant |
| 0x08 | 8 | GESTURE_SWIPE_BACK | 38 | NTF | Geste : balayage arrière |
| 0x09 | 9 | GESTURE_CLICK | 35 | NTF | Geste : clic simple |
| 0x0A | 10 | DEVICE_PHOTO_RECOGNITION | 33 | CMD | Déclenche capture + description IA (§10.7) |
| 0x10 | 16 | GESTURE_DOUBLE_CLICK | 36 | NTF | Geste : double clic |
| 0x11 | 17 | GESTURE_TRIPLE_CLICK | 40 | NTF | Geste : triple clic |
| 0x14 | 20 | RECOVER_FACTORY | 56 | CMD | Réinitialisation usine |
| 0x15 | 21 | CLEAR_DEVICE_CONNECTION_RECORD | 28 | CMD | Efface l'historique de connexion |
| 0x16 | 22 | GET_CAPACITY | 42 | CMD | Capacité de stockage |
| 0x17 | 23 | GET_BATTERY | 41 | CMD | Niveau de batterie (réponse via `BatteryBean`, §7.2) |
| 0x22 | 34 | TAKE_PHOTO | 64 | CMD | Prendre une photo — 48=miniature, 49=haute qualité |
| 0x23 | 35 | RECORD_VIDEO | 55 | CMD | Démarrer l'enregistrement vidéo |
| 0x24 | 36 | STOP_RECORD | 62 | CMD | Arrêter l'enregistrement |
| 0x25 | 37 | APP_RECEIVE_WIFI_INFO | 23 | RSP | Infos WiFi (SSID via `WifiCmdBean`, §7.5) |
| 0x30 | 48 | SWITCH_MUSIC | 63 | CMD | Piste précédente/suivante — 0=préc., 1=suiv. |
| 0x31 | 49 | CONTROL_MUSIC | 30 | CMD | Pause/lecture — 0=pause, 1=lecture |
| 0x32 | 50 | AI_SET_VOLUME | 6 | CMD | Volume assistant IA |
| 0x33 | 51 | CONTROL_CALL | 29 | CMD | Appels — 0=raccrocher, 1=répondre |
| 0x34 | 52 | RECORD_AUDIO | 53 | CMD | Enregistrement audio seul |
| 0x35 | 53 | SET_CAPTURE_STYLE | 60 | CMD | Format de capture — voir §14.2 |
| 0x36 | 54 | APP_PULL_PHOTO | 12 | CMD | Récupérer une photo (§9.3) |
| 0x37 | 55 | APP_PULL_THUMBNAIL_STATUS | 14 | CMD | Statut des miniatures |
| 0x39 | 57 | OPEN_WIFI | 49 | CMD | Ouvre le point d'accès WiFi pour l'import média (photos/audio) — distinct de `WIFI_OTA`, voir §9.5 |
| 0x40 | 64 | APP_PULL_THUMBNAIL_COUNT | 13 | CMD | Compter les miniatures |
| 0x42 | 66 | APP_RECEIVE_THUMBNAIL_COUNT | 18 | RSP | Compte de miniatures (`CommonValue2Bean`, §7.7) |
| 0x43 | 67 | GESTURE_RECOVER | 37 | NTF | Geste : récupération |
| 0x44 | 68 | FILE_DOWNLOAD_FINISH | 34 | CMD | Fin de téléchargement de fichier |
| 0x45 | 69 | ACTION_SYNC | 5 | CMD | Synchronisation d'état (`SyncValueBean`, §7.16) |
| 0x46 | 70 | APP_RECEIVE_VOICE_DATA | 20 | RSP | Flux audio Opus (`OpusCmdBean`, §7.12, §10.5) |
| 0x48 | 72 | APP_GET_DEVICE_STATUS | 9 | CMD | Statut du device |
| 0x49 | 73 | APP_CANCEL_VOICE_RECOGNITION | 8 | CMD | Annuler la reconnaissance vocale |
| 0x50 | 80 | SET_CAPTURE_MODE | 59 | CMD | Mode de capture — voir §14.2 |
| 0x51 | 81 | APP_CANCEL_AI_VOICE | 7 | CMD | Annuler la réponse de l'IA vocale |
| 0x53 | 83 | APP_RECEIVE_BATTERY | 15 | RSP | Batterie (notification spontanée, `ReciveBatteryBean`, §7.13 — encodage différent de 0x17) |
| 0x54 | 84 | ISP_WORK_STATE | 46 | RSP | État de l'ISP (`IspStateBean`, §7.10) |
| 0x55 | 85 | APP_RECEIVE_DEVICE_INFO | 16 | RSP | Versions BT/ISP/device (`DeviceValueBean`, §7.3) |
| 0x56 | 86 | APP_STOP_VOICE_RECOGNITION | 26 | CMD | Arrêter la reconnaissance vocale |
| 0x57 | 87 | APP_START_VOICE_RECOGNITION | 25 | CMD | Démarrer la reconnaissance vocale |
| 0x59 | 89 | TIME | 65 | CMD | Synchronisation heure — 6 octets (§11.3) |
| 0x61 | 97 | SET_CAPTURE_DIRECTION | 58 | CMD | Orientation caméra (`DirectionValueBean`, §7.9) |
| 0x62 | 98 | OFFLINE_LANGUAGE | 48 | CMD | Langue hors-ligne — 0=zh, 1=en |
| 0x63 | 99 | WIFI_OTA | 68 | CMD | Déclenche l'OTA WiFi (transfert réel par HTTP, §9.4) |
| 0x64 | 100 | CUSTOMER_PID_VID | 31 | RSP | Identifiants client (`CustomerCmdBean`, §7.8) |
| 0x65 | 101 | SEND_ISP_VERSION | 57 | CMD | Envoi de la version ISP (`IspVersionBean`, §7.11) |
| 0x66 | 102 | GET_SUPPORT_LIVE | 44 | CMD | Support du live streaming |
| 0x67 | 103 | APP_LIVE | 10 | CMD | Démarrer le live streaming |
| 0x68 | 104 | DEVICE_CONNECT_A2DP | 32 | CMD | Connexion A2DP |
| 0x69 | 105 | APP_RECEIVE_SOUND | 17 | RSP | Volumes système/média/appel (`VolumeValueBean`, §7.18) |
| 0x70 | 112 | APP_SET_VOLUME | 24 | CMD | Réglage du volume |
| 0x71 | 113 | GET_VOICE_ASSISTANT_STATUS | 45 | CMD | État assistant vocal (`VoiceAssistantBean`, §7.17) |
| 0x72 | 114 | SET_VOICE_ASSISTANT_STATUS | 61 | CMD | Active/désactive l'assistant vocal |
| 0x95 | 149 | GET_SUPPORT_FUNCTION | 43 | CMD | Capacités matérielles (`SupportFunctionBean`, §7.14) |
| 0x96 | 150 | WIFI_OTA_RESULT | 69 | RSP | Résultat OTA (`WifiOtaResultBean`, §7.20) |
| 0x97 | 151 | **PHOTO_START** / APP_PULL_HIGH_QUALITY_STATUS / APP_RECEIVE_VOICE_DATA_START | 51 / 11 / 22 | NTF | Triple alias — sens dépend du canal (§9.3/§10.3) |
| 0x98 | 152 | **PHOTO_TRANS** / APP_RECEIVE_THUMBNAIL_DATA_START | 52 / 19 | NTF | Double alias |
| 0x99 | 153 | **PHOTO_END** / APP_RECEIVE_VOICE_DATA_END | 50 / 21 | NTF | Double alias |

*(Total : 65 constantes déclarées, réparties sur 61 valeurs hexadécimales distinctes du fait des 3 collisions ci-dessus.)*

### 14.2 Paramètres (`Command.Param`, 89 constantes)

| Paramètre | Valeur | Commande associée |
|---|---|---|
| ACTION_HEAD_SHAKE | 1 | (geste tête) |
| ACTION_SYNC_ACTION | 1 | ACTION_SYNC |
| ACTION_SYNC_HEAD_NOD | 1 | ACTION_SYNC |
| ACTION_SYNC_MUSIC_PAUSE | 0 | ACTION_SYNC |
| ACTION_SYNC_MUSIC_PLAY | 1 | ACTION_SYNC |
| ACTION_SYNC_NOT_START_PHOTO | 0 | ACTION_SYNC |
| ACTION_SYNC_NOT_START_RECORD | 0 | ACTION_SYNC |
| ACTION_SYNC_NO_ACTION | 0 | ACTION_SYNC |
| ACTION_SYNC_START_PHOTO | 1 | ACTION_SYNC |
| ACTION_SYNC_START_RECORD | 1 | ACTION_SYNC |
| ACTION_SYNC_VOLUME_BIG | 1 | ACTION_SYNC |
| ACTION_SYNC_VOLUME_LITTLE | 1 | ACTION_SYNC |
| ACTION_SYNC_WEAR_OFF | 0 | ACTION_SYNC |
| ACTION_SYNC_WEAR_ON | 1 | ACTION_SYNC |
| AI_VOICE_CANCEL | 1 | APP_CANCEL_AI_VOICE |
| BATTERY_CAPACITY | 0 | GET_BATTERY |
| CAMERA_HORIZONTAL | 49 (0x31) | SET_CAPTURE_DIRECTION |
| CAMERA_VERTICAL | 48 (0x30) | SET_CAPTURE_DIRECTION |
| CAPTURE_MODE_CLASSIC | 49 (0x31) | SET_CAPTURE_MODE |
| CAPTURE_MODE_STANDARD | 48 (0x30) | SET_CAPTURE_MODE |
| CAPTURE_STYLE_1080P | 49 (0x31) | SET_CAPTURE_STYLE |
| CAPTURE_STYLE_16_9 | 48 (0x30) | SET_CAPTURE_STYLE |
| CAPTURE_STYLE_2K | 48 (0x30) | SET_CAPTURE_STYLE |
| CAPTURE_STYLE_4_3 | 49 (0x31) | SET_CAPTURE_STYLE |
| CLEAR_DEVICE_CONNECTION_RECORD | 0 | CLEAR_DEVICE_CONNECTION_RECORD |
| CONTROL_CALL_ANSWER | 1 | CONTROL_CALL |
| CONTROL_CALL_HANGUP | 0 | CONTROL_CALL |
| CONTROL_MUSIC_PAUSE | 0 | CONTROL_MUSIC |
| CONTROL_MUSIC_PLAY | 1 | CONTROL_MUSIC |
| DEVICE_CAPACITY | 0 | GET_CAPACITY |
| FILE_DOWNLOAD_FINISH | 0 | FILE_DOWNLOAD_FINISH |
| GET_DEVICE_STATUS | 0 | APP_GET_DEVICE_STATUS |
| GET_WIFI_AP | 48 | OPEN_WIFI |
| GET_WIFI_P2P | 49 | OPEN_WIFI |
| HIGH_BRIGHTNESS | 50 (0x32) | BRIGHTNESS |
| ISP_IMPORTING | 3 | ISP_WORK_STATE |
| ISP_TAKE_AUDIO | 2 | ISP_WORK_STATE |
| ISP_TAKE_PHOTO | 0 | ISP_WORK_STATE |
| ISP_TAKE_VIDEO | 1 | ISP_WORK_STATE |
| LIVE_TYPE_AP | 48 | APP_LIVE |
| LIVE_TYPE_P2P | 49 | APP_LIVE |
| LOW_BRIGHTNESS | 48 (0x30) | BRIGHTNESS |
| MIC_SETTING | 0 | MIC_SETTING |
| MID_BRIGHTNESS | 49 (0x31) | BRIGHTNESS |
| MUSIC_NEXT | 52 | SWITCH_MUSIC |
| MUSIC_PREV | 51 | SWITCH_MUSIC |
| OFFLINE_LANGUAGE_EN | 1 | OFFLINE_LANGUAGE |
| OFFLINE_LANGUAGE_ZH | 0 | OFFLINE_LANGUAGE |
| PHOTO_HIGH_QUALITY | 1 | APP_PULL_PHOTO |
| PHOTO_THUMBNAIL | 0 | APP_PULL_PHOTO |
| PULL_PHOTO_FAIL | 0 | APP_PULL_PHOTO |
| PULL_PHOTO_SUCCESS | 1 | APP_PULL_PHOTO |
| RECORD_AUDIO_END | 0 | RECORD_AUDIO |
| RECORD_AUDIO_START | 1 | RECORD_AUDIO |
| RECORD_TIME_10MIN | 600 | RECORD_TIME |
| RECORD_TIME_1MIN | 60 | RECORD_TIME |
| RECORD_TIME_3MIN | 180 | RECORD_TIME |
| RECORD_TIME_5MIN | 300 | RECORD_TIME |
| RECORD_TIME_7MIN | 420 | RECORD_TIME |
| RECORD_VIDEO | 0 | RECORD_VIDEO |
| RECOVERY_FACTORY | 0 | RECOVER_FACTORY |
| SOUND_CALL | 2 | APP_RECEIVE_SOUND |
| SOUND_MEDIA | 1 | APP_RECEIVE_SOUND |
| SOUND_SYSTEM | 0 | APP_RECEIVE_SOUND |
| SWITCH_MUSIC_NEXT | 1 | SWITCH_MUSIC |
| SWITCH_MUSIC_PREV | 0 | SWITCH_MUSIC |
| TAKE_PHOTO_HIGH_QUALITY | 49 (0x31) | TAKE_PHOTO |
| TAKE_PHOTO_THUMBNAIL | 48 (0x30) | TAKE_PHOTO |
| THUMBNAIL_NUMBS | 0 | APP_PULL_THUMBNAIL_COUNT |
| VOICE_COMMAND_OFF | 48 (0x30) | VOICE_COMMAND |
| VOICE_COMMAND_ON | 49 (0x31) | VOICE_COMMAND |
| VOICE_RECOGNITION_CANCEL | 0 | APP_CANCEL_VOICE_RECOGNITION |
| VOICE_RECOGNITION_START | 0 | APP_START_VOICE_RECOGNITION |
| VOICE_RECOGNITION_STOP | 0 | APP_STOP_VOICE_RECOGNITION |
| VOLUME_BIG | 49 (0x31) | AI_SET_VOLUME |
| VOLUME_DOWN | 0 | APP_SET_VOLUME |
| VOLUME_PAUSE_PLAY_ANSWER_HANGUP | 50 (0x32) | AI_SET_VOLUME |
| VOLUME_SMALL | 48 (0x30) | AI_SET_VOLUME |
| VOLUME_UP | 1 | APP_SET_VOLUME |
| WEAR_DETECT_OFF | 48 (0x30) | WEAR_DETECT |
| WEAR_DETECT_ON | 49 (0x31) | WEAR_DETECT |
| WIFI_FILE_DOWNLOAD_CLEAR_THUMBNAIL | 0 | Session WiFi générique (`fileDownloadFinish`, §9.5) |
| WIFI_FILE_DOWNLOAD_FINISH | 48 | Session WiFi générique (`fileDownloadFinish`, §9.5) |
| WIFI_FILE_DOWNLOAD_FINISH_NUN | 49 | Session WiFi générique (`fileDownloadFinish`, §9.5) |
| WIFI_FILE_DOWNLOAD_NOT_CLEAR | 1 | Session WiFi générique (`fileDownloadFinish`, §9.5) |
| WIFI_OTA_AP | 48 | WIFI_OTA |
| WIFI_OTA_FAIL | 0 | WIFI_OTA_RESULT |
| WIFI_OTA_P2P | 49 | WIFI_OTA |
| WIFI_OTA_SUCCESS | 1 | WIFI_OTA_RESULT |

🔍 **Analyse** : notez en particulier les paires de valeurs identiques (48/49) réparties sur des dizaines de paramètres différents (luminosité, capture, langue, réveil, réponse d'appel...) — le protocole réutilise systématiquement `0x30`/`0x31` comme couple générique « premier choix / second choix ».

### 14.3 Statistiques

| Catégorie | Nombre | Plage hex observée |
|---|---|---|
| Commandes de base (luminosité, temps, micro, port, geste, vocal) | 11 | 0x01–0x11 |
| Commandes système/capture | 7 | 0x14–0x25 |
| Commandes multimédia (musique, volume, appel, audio) | 6 | 0x30–0x39 |
| Commandes photo/miniatures | 6 | 0x36–0x44 |
| Synchronisation & assistant vocal | 10 | 0x45–0x59 |
| Capture avancée, WiFi, OTA, live, A2DP | 11 | 0x61–0x72 |
| Réponses/notifications avancées (capacités, OTA, photo, voix) | 8 (61 lignes uniques du fait des alias) | 0x95–0x99 |
| **Total constantes déclarées** | **65** | 0x01–0x99 |
| **Total valeurs hexadécimales distinctes** | **61** | (3 valeurs partagées par 2-3 noms chacune) |

### 14.4 Audit de complétude : toutes les commandes de `SendCommandViaBle.java`

📌 **Méthodologie** : `SendCommandViaBle.java` (357 lignes, lu intégralement) est la classe qui implémente **chaque** méthode d'envoi de commande côté app (`FunctionCore`) — c'est la source la plus fiable pour vérifier qu'aucun commandId réellement envoyé par l'app n'a été oublié dans le tableau du §14.1. Les 53 commandId distincts qu'elle envoie (une soixantaine de méthodes, certaines partageant un commandId avec paramètre différent, ex. `apWifiOta`/`p2pWifiOta` → tous deux `WIFI_OTA`/0x63) ont été vérifiés un par un contre le tableau §14.1.

✅ **Résultat** : **tous** les commandId envoyés par `SendCommandViaBle.java` figurent dans le tableau §14.1 — aucune commande manquante.

🔍 **Mais deux imprécisions relevées, corrigées ici** :

**1. Au moins 8 commandes classées « RSP »/« NTF » (unidirectionnelles) dans le tableau sont en réalité envoyées par l'app elle-même :**

| Hex | Nom (tableau §14.1) | Type déclaré | Réalité |
|---|---|---|---|
| 0x07/0x08/0x09/0x10/0x11 | GESTURE_SWIPE_FRONT/BACK, GESTURE_CLICK, GESTURE_DOUBLE/TRIPLE_CLICK | NTF | Également envoyées **app→lunettes** par `gestureFrontSwipe()`/`gestureBackSwipe()`/`gestureClick()`/`gestureDoubleClick()`/`gestureTripleClick()`, appelées depuis `EyevueDeviceGestureActivity.java` (écran de personnalisation des gestes, confirmé par les points d'appel réels) |
| 0x43 | GESTURE_RECOVER | NTF | Également envoyée par `gestureRecover()`, même écran (bouton « réinitialiser ») |
| 0x55 | APP_RECEIVE_DEVICE_INFO | RSP | Également envoyée en tant que **requête** par `appGetDevicdInfo()` (confirmé : 4 points d'appel réels, `EyevueDeviceAboutActivity`/`HomeFragment`/`EyevueDeviceSettingActivity`) |
| 0x64 | CUSTOMER_PID_VID | RSP | Également envoyée en tant que requête par `getCustomer()` (7 points d'appel réels) |
| 0x69 | APP_RECEIVE_SOUND | RSP | Également envoyée en tant que requête par `getVolume()` (confirmé : `EyevueQuickVolumeActivity`) |

🔍 **Analyse** : pour `APP_RECEIVE_DEVICE_INFO`/`CUSTOMER_PID_VID`/`APP_RECEIVE_SOUND`, ceci confirme un motif déjà observé ailleurs dans ce protocole (ex. `GET_BATTERY`/0x17) — un même commandId sert à la fois de requête (payload vide/factice envoyé par l'app) et de réponse (payload réel renvoyé par les lunettes), le tableau §14.1 ne capturant que la direction de la charge utile réellement intéressante.

Plus notable : les commandId de gestes (0x07-0x11, 0x43) révèlent une **fonctionnalité de personnalisation des gestes non documentée jusqu'ici** — `EyevueDeviceGestureActivity` permet à l'utilisateur d'assigner, pour chaque geste physique (balayage avant/arrière, simple/double/triple clic), quelle action déclencher (`showSettingDialog(gestureIndex, label, currentAction)` → un sélecteur d'action → `gestureXxx(actionCode)` envoie l'assignation aux lunettes). Le même commandId sert donc à la fois de **notification lunettes→app** (lecture de l'assignation actuellement configurée, déclenchée après `APP_GET_DEVICE_STATUS` ou en confirmation d'une écriture) et de **commande app→lunettes** (assigner une nouvelle action à ce geste) — mais, voir §15.25, il ne s'agit *pas* d'un signal temps réel « ce geste physique vient de se produire » : c'est purement un mécanisme de configuration.

**2. `sendVoiceData()` est une méthode complètement morte** — corps de fonction vide (`{}`), et une recherche exhaustive de ses points d'appel dans `com/eyevue/**` et `com/watchfun/**` ne retourne **aucun résultat**. Contrairement aux commandes ci-dessus qui sont réellement utilisées, celle-ci n'est ni implémentée ni appelée — un vestige d'une fonctionnalité de transmission vocale montante jamais achevée ou abandonnée, cohérent avec les autres cas de code mort déjà répertoriés au §10.12 (SDK iFlytek, sélecteur Microsoft/Ali, etc.).

## 15. 🔬 Validation Terrain (Capture sur Matériel Réel)

Toutes les sections précédentes s'appuient sur la lecture du code décompilé. Cette section est différente : elle documente des observations faites en connectant réellement une paire de lunettes (« E09-5DD9 ») via l'outil de diagnostic natif [app/tools/ble_probe/main.swift](./app/tools/ble_probe/main.swift) (CoreBluetooth sur macOS 15.7.7, capture du 17/07/2026). Chaque point ci-dessous est donc une **confirmation, une précision ou une correction empirique** des hypothèses tirées du code — à ce titre, il prime sur toute affirmation contraire basée sur la seule lecture du code.

### 15.1 Un troisième service GATT non présent dans le code applicatif décompilé

📌 **Observation** : en plus du service `0000aa12-…` (§3) et du service standard `180F`, les lunettes exposent un troisième service `AE00` avec deux caractéristiques `AE01` (écriture sans réponse, `writeWithoutResponse`) et `AE02` (notification).

💻 **Extrait du log** :
```
  - AE00
      AE00 -> AE01 properties=CBCharacteristicProperties(rawValue: 4)   // writeWithoutResponse
      AE00 -> AE02 properties=CBCharacteristicProperties(rawValue: 16)  // notify
```

🔍 **Analyse** : ce service n'apparaît nulle part dans `BlueConstant.java` ni dans le code applicatif Java analysé au §3/§8. Il correspond très probablement au service GATT du SDK Bluetooth **Jieli** utilisé pour l'OTA du chipset (`bluetooth/ota/ble/BleManager.java`, §8.5/§9.4) — ce SDK, vendorisé et distinct du protocole applicatif documenté aux §4-9, communique directement au niveau natif Android/iOS sans passer par les classes `Command`/`Datagram` décrites dans ce document, ce qui expliquerait son absence des sources Java de haut niveau. Ceci reste une hypothèse : le contenu exact échangé sur `AE01`/`AE02` n'a pas été capturé.

### 15.2 Un service Bluetooth standard « Battery Service » est également actif

📌 **Observation** : le service standard `180F` (*Battery Service*) avec la caractéristique standard `2A19` (*Battery Level*, propriétés `read`+`notify`) est exposé nativement par les lunettes.

🔍 **Analyse** : ce service SIG standard n'est référencé nulle part dans `BlueConstant.java` — l'application Eyevue ne semble pas s'en servir et préfère sa commande propriétaire `GET_BATTERY` (0x17, §6.2.3). Sa présence signifie que **n'importe quel outil BLE générique** (y compris les réglages Bluetooth système d'Android/iOS/macOS) peut lire le niveau de batterie des lunettes sans connaître le protocole propriétaire du tout.

### 15.3 Confirmation de l'encodage `BatteryBean` sur des données réelles

📌 **Observation** : requête `GET_BATTERY` (commandId 0x17) avec paramètre `BATTERY_CAPACITY`=0.

💻 **Trames capturées** :
```
Envoi :   0xAB 0x55 0x00 0x03 0x17 0x00 0x17
Réponse : 0xAC 0x55 0x00 0x05 0x17 0x38 0x36 0x00 0x85
```

🔍 **Analyse** : la réponse **réutilise le même commandId `0x17`** que la requête (et non `APP_RECEIVE_BATTERY`=0x53) — confirme exactement le comportement documenté au §6.2.8/§7.2. CRC vérifié : `0x17+0x38+0x36+0x00 = 0x85` ✓. Décodage `BatteryBean` (§7.2) : `value = ((0x38 & 0x0F)×10) + (0x36 & 0x0F) = 86`, `isCharging = (0x00 == 1) = false`. **Batterie réelle observée : 86 %, non en charge.**

### 15.4 Format réel de la réponse à `GET_CAPACITY` — payload de 2 octets, pas 4

📌 **Observation** : la réponse à `GET_CAPACITY` (0x16) contient un payload de **2 octets**, alors que le code décompilé et la documentation initiale de cet outil supposaient 4 octets par analogie avec un entier 32 bits classique.

💻 **Trames capturées** :
```
Envoi :   0xAB 0x55 0x00 0x03 0x16 0x00 0x16
Réponse : 0xAC 0x55 0x00 0x04 0x16 0x00 0x01 0x17
```

🔍 **Analyse** : `len=0x0004` (commandId+payload+crc=4) implique un payload de seulement 2 octets `[0x00, 0x01]`, CRC vérifié (`0x16+0x00+0x01=0x17` ✓). Aucune Bean dédiée à `GET_CAPACITY` n'a été identifiée dans le code décompilé (§6/§7) — sa réponse n'était donc pas documentée avant cette capture. La valeur brute observée (`0x0001` en big-endian = 1) ne permet pas à elle seule de déterminer l'unité (octets ? Go ? code de statut ?) : à confirmer par des captures supplémentaires sur un appareil avec un taux de remplissage différent. `app/tools/ble_probe/main.swift` a été corrigé pour décoder ce payload de façon générique (2 ou 4 octets big-endian) plutôt que d'exiger 4 octets.

### 15.5 `VOICE_COMMAND` et `RECORD_AUDIO` reçoivent bien un accusé de réception

📌 **Observation** : contrairement à l'hypothèse initiale (« pas de réponse attendue » pour `VOICE_COMMAND`), les lunettes renvoient un **écho exact** de la commande envoyée sur `UUID_CMD_NOTIFY`.

💻 **Trames capturées** :
```
VOICE_COMMAND  — Envoi : 0xAB 55 00 03 06 31 37   → Écho : 0xAC 55 00 03 06 31 37
RECORD_AUDIO   — Envoi : 0xAB 55 00 03 34 01 35   → Écho : 0xAC 55 00 03 34 01 35  (démarrage uniquement)
```

🔍 **Analyse** : ces deux commandes reçoivent un accusé de réception qui répète intégralement `commandId` + paramètre envoyés (pas seulement un flag). Point ouvert : l'accusé de la trame d'**arrêt** de `RECORD_AUDIO` (param `0x00`) n'apparaît pas dans cette capture — à vérifier si les lunettes n'accusent que le démarrage, ou si cet accusé a simplement été manqué par l'outil de capture.

### 15.6 `RECORD_AUDIO` est un mémo vocal local, sans rapport avec le flux BLE du microphone

📌 **Observation** : sur deux campagnes de test distinctes, `RECORD_AUDIO` (démarrage + fenêtre d'écoute + arrêt) n'a **jamais** produit la moindre trame avec commandId `0x46` (`APP_RECEIVE_VOICE_DATA`, §7.12), sur aucune des deux caractéristiques de notification — seul l'accusé de réception habituel (écho de la commande, §15.5) et la mise à jour du flag `isTakeAudio` dans `ACTION_SYNC` (§15.7) arrivent.

🔍 **Analyse** : une relecture ciblée du code décompilé confirme que ce n'est pas un problème de timing ou de fenêtre d'écoute trop courte, mais un fait structurel : `RECORD_AUDIO` (0x34) est une simple bascule de capture **locale**, exactement au même niveau que `TAKE_PHOTO`/`RECORD_VIDEO` — pas un déclencheur de streaming BLE.
- Elle est invoquée depuis un bouton de l'écran d'accueil (`HomeFragment`), mutuellement exclusif avec l'enregistrement vidéo, et depuis `EyevueAiService` comme effet de bord de deux intentions vocales reconnues côté serveur (`"audio_recording"`/`"quit_audio_recording"`) — au même titre que l'intention `"take_photo"`.
- **Aucune Bean ni aucun `case` dédié** n'existe pour le commandId `52` dans `ModBleResponse.onRequestSyncDataResponse` — contrairement à toutes les commandes déjà documentées au §7/§14. Le seul retour d'état est le flag `isTakeAudio` de `SyncValueBean` (§7.16), une simple indication « enregistrement en cours », pas un canal de données.
- **Aucun mécanisme de récupération n'existe par BLE** pour un mémo vocal ainsi capturé : contrairement à l'aperçu photo (`APP_PULL_PHOTO` + protocole `PHOTO_START`/`TRANS`/`END`, §9.3), rien dans `FileHeader`/`FileDatagram`/`ModBleResponse.onRequestSyncFileResponse` ne traite un type de fichier autre que la photo (commandIds 151/152/153 exclusivement). ⚠️ Ceci ne veut pas dire que le mémo est irrécupérable dans l'absolu : voir §9.5, un mémo vocal (et la photo en pleine résolution) se récupère par un troisième canal, un **import WiFi** entièrement séparé du protocole BLE documenté ici.

`APP_RECEIVE_VOICE_DATA` (0x46) n'est alimentée que par le pipeline assistant IA (§10.3-10.7) : soit par l'évènement mot de réveil (commandId 151, matériel → app, qui déclenche `startAiAsr(false)`), soit par la notification `DEVICE_PHOTO_RECOGNITION` (commandId 10, matériel → app également, qui déclenche `startAiAsr(true)`) — les deux étant des messages **émis par les lunettes**, jamais envoyés par l'application. Aucun appel à `APP_START_VOICE_RECOGNITION` (0x57/87) n'a par ailleurs été trouvé nulle part dans l'application livrée : cette commande, bien que définie dans la couche d'envoi (`SendCommandViaBle`), n'est jamais invoquée — sa fonction réelle sur le firmware n'a donc jamais été validée, même par l'application d'origine.


### 15.7 Confirmation de l'ordre des champs de `SyncValueBean` en conditions réelles

📌 **Observation** : les notifications `ACTION_SYNC` (0x45) reçues pendant les tests corrèlent exactement avec l'action en cours.

💻 **Trames capturées** (extraits, payload de 10 octets) :
```
Pendant RECORD_AUDIO : 0xAC 55 00 0C 45 00 01 00 00 00 00 00 00 00 00 46   → octet[1]=1
Pendant TAKE_PHOTO   : 0xAC 55 00 0C 45 01 00 00 00 00 00 00 00 00 00 46   → octet[0]=1
Au repos             : 0xAC 55 00 0C 45 00 00 00 00 00 00 00 00 00 00 45   → tous à 0
```

🔍 **Analyse** : ceci confirme empiriquement l'ordre de champs déduit du code décompilé (§7.16) : **octet 0 = `isTakePhoto`**, **octet 1 = `isTakeAudio`** — chacun passe à `1` exactement pendant le test correspondant, et retombe à `0` au repos.

### 15.8 Confirmation et précision du format `FileDatagram` sur le canal photo

📌 **Observation** : le SOF `0x52 0x58` et le suffixe `0x58 0x52` documentés au §4.2/§9.1 (pour le canal SPP/fichiers) apparaissent bien tels quels sur `UUID_PHOTO_NOTIFY`, encadrant chaque trame `PHOTO_START`/`PHOTO_TRANS`/`PHOTO_END` — ce qui confirme que les « 2 octets non comptés après le CRC » évoqués au §9.2 (`payload = bytes.subList(5, size-3)`, avec 2 octets ignorés après le CRC) sont précisément ce suffixe `0x58 0x52`, pas des données significatives.

💻 **Trame `PHOTO_START` (0x97) capturée** :
```
0x52 0x58 0x00 0x07 0x97 0x00 0x00 0x2F 0xB8 0x02 0x80 0x58 0x52
```

🔍 **Analyse** : le payload de 5 octets (`00 00 2F B8 02`) contient, aux octets 2-3, la **taille totale du JPEG à venir en big-endian** : `0x2FB8 = 12216` octets — valeur confirmée en sommant tous les chunks `PHOTO_TRANS` réellement reçus (voir §15.9). Le rôle des octets 0-1 et de l'octet final (`0x02`) reste incertain (réservé ? indicateur de qualité/format ?).

### 15.9 Format confirmé des chunks `PHOTO_TRANS` : compteur d'octets cumulé, pas un simple index

📌 **Observation** : chaque trame `PHOTO_TRANS` (0x98) porte, dans les 4 premiers octets de son payload, un **compteur cumulé big-endian du nombre d'octets JPEG déjà transmis avant ce chunk** (pas un numéro de chunk).

💻 **Exemple (3 premiers chunks)** :
```
Chunk 1 : ... 98 00 00 00 00 FF D8 FF DB ...   → offset cumulé = 0        (début JPEG : FF D8 = marqueur SOI)
Chunk 2 : ... 98 00 00 01 F0 74 75 76 ...       → offset cumulé = 0x1F0 = 496
Chunk 3 : ... 98 00 00 03 E0 D3 E3 20 ...       → offset cumulé = 0x3E0 = 992
```

🔍 **Analyse** : avec une trame BLE de 508 octets (SOF 2 + len 2 + commandId 1 + offset 4 + données 496 + crc 1 + suffixe 2 = 508), chaque chunk transporte exactement **496 octets** de données JPEG, et l'offset progresse de 496 en 496 (`0`, `0x1F0`, `0x3E0`, `0x5D0`, …). Sur cette capture, 24 chunks pleins (24×496 = 11 904 octets) suivis d'un chunk final de 312 octets (offset `0x2E80` = 11 904) donnent un total de **12 216 octets** — exactement la taille annoncée par `PHOTO_START` (§15.8). `PHOTO_END` (0x99) clôt le transfert avec un payload d'un seul octet `[0x00]`, dont le rôle exact (indicateur de succès ? simple bourrage ?) reste à confirmer.

### 15.10 L'accusé de `TAKE_PHOTO` ne renvoie pas le paramètre envoyé

📌 **Observation** : contrairement à `VOICE_COMMAND`/`RECORD_AUDIO` (§15.5), l'accusé de `TAKE_PHOTO` ne fait pas écho au paramètre envoyé.

💻 **Trames capturées** :
```
Envoi : 0xAB 55 00 03 22 31 53   (commandId 0x22, param 0x31 = haute qualité)
Accusé: 0xAC 55 00 03 22 01 23   (commandId 0x22, valeur 0x01 — pas 0x31)
```

🔍 **Analyse** : le `0x01` semble être un indicateur booléen (« capture acceptée/démarrée ») plutôt qu'un écho du paramètre de qualité — une nuance à garder à l'esprit pour quiconque validerait une réponse `TAKE_PHOTO` en comparant le payload reçu au paramètre envoyé plutôt qu'en se contentant de vérifier le `commandId`.

### 15.11 Seconde campagne de test — capture photo bout-en-bout vérifiée octet-exact

📌 **Observation** : après correction de l'outil (attente réelle du transfert `PHOTO_START`/`TRANS`/`END` plutôt que du seul accusé court, voir §9.3), une capture complète a été rejouée sur le matériel réel : les 8 tests de base (batterie, capacité, infos firmware, bitmap de capacités, statut assistant vocal, commande vocale, enregistrement audio, photo) ont tous réussi.

🔍 **Analyse** : la photo capturée annonçait une taille de **20 140 octets** dans `PHOTO_START`, et le fichier JPEG effectivement reçu et sauvegardé faisait exactement **20 140 octets** — confirmation supplémentaire, sur un contenu différent de la première capture (§15.8-15.9), que le champ de taille de `PHOTO_START` et le mécanisme de reconstruction par compteur cumulé (`PHOTO_TRANS`) sont fiables. Valeurs additionnelles observées sur cet appareil : batterie à 100 % (non en charge), capacité de stockage brute = 1 (unité toujours non confirmée, §15.4), `btVersion=1.5.4 ispVersion=1.3.4 deviceVersion=2`, bitmap de capacités `0x0000040A` (bits actifs : `quickVolume`, `wearDetectionDynamic`, `screenOrientationDynamic` — notamment **`aiWakeWord` à `false`** sur cet appareil/cette configuration, à ne pas généraliser sans tester plusieurs unités), `isLocalOfflineSpeech`/`isAiWakeUp` tous deux à `true` (octet brut `0x00`, cohérent avec l'inversion de bits documentée en §7.17).

### 15.12 Sondes expérimentales pour le déclenchement du flux microphone

Faute d'un chemin app→lunettes confirmé dans le code décompilé pour déclencher `APP_RECEIVE_VOICE_DATA` (§15.6), deux sondes exploratoires ont été ajoutées à `ble_probe` (`probeStartVoiceRecognition`, `probeDevicePhotoRecognition`) : elles envoient respectivement `APP_START_VOICE_RECOGNITION` (0x57, jamais appelée par l'application d'origine) et `DEVICE_PHOTO_RECOGNITION` (0x0A, normalement une notification matériel→app, jamais émise par l'app), puis écoutent 3 secondes une éventuelle notification `0x46`. Ce sont des tentatives à l'issue incertaine, pas des tests validant un comportement déjà connu.

### 15.13 ⭐ `APP_START_VOICE_RECOGNITION` (0x57) déclenche réellement le flux microphone — confirmé sur matériel réel

📌 **Observation** : la sonde `probeStartVoiceRecognition` (§15.12) a bien déclenché le streaming du microphone : **148 notifications** `APP_RECEIVE_VOICE_DATA` (commandId `0x46`) sont arrivées sur `UUID_CMD_NOTIFY` en l'espace de 3 secondes, immédiatement après l'envoi de `0xAB 55 00 03 57 00 57`.

💻 **Exemple de trame reçue** :
```
0xAC 0x55 0x00 0x2A 0x46 0x4B 0x41 0x04 0x80 0xF5 0x48 0xA4 0x5C 0x56 0x71 0x16 ...
```

🔍 **Analyse** : c'est la première confirmation empirique qu'une commande **envoyée par l'application** (et non plus seulement un évènement matériel comme le mot de réveil ou `DEVICE_PHOTO_RECOGNITION`) peut démarrer le pipeline audio IA décrit au §10.3-10.5. Points de correspondance avec l'analyse du code :
- `len = 0x002A = 42` → payload de 40 octets — exactement la taille de tranche Opus documentée en §10.5 (`OpusBridge.decode` traite des tranches de 40 octets côté application), confirmant que le format de trame observé ici correspond bien à celui consommé par `EyevueAiService.processAudioData`.
- Le fichier Ogg Opus reconstruit par le muxer (§15.14) donne une durée de **2,96 s** pour 148 paquets, soit ~20 ms par paquet — cohérent avec une configuration Opus fullband/20 ms courante, et décodé sans la moindre erreur par `ffprobe`/`ffmpeg` (niveau audio mesuré : -29,5 dB en moyenne, -9,7 dB en crête — un signal réel, pas du silence numérique).
- Après `APP_STOP_VOICE_RECOGNITION` (0x56), le flux s'arrête (avec un ou deux paquets résiduels en transit, timing normal pour un flux BLE que l'on interrompt).

⚠️ **Limite de cette observation** : `APP_START_VOICE_RECOGNITION` est une commande absente de tout appel dans l'application livrée (§15.6) — son comportement exact (session IA complète côté cloud ? simple bascule locale du micro sans session `AiWebSocketManager` associée ?) reste à déterminer. Il est possible que cette commande démarre uniquement le flux BLE brut sans initier de session avec le backend `ai.watchfun.cn` (§10.6), auquel cas l'utiliser en dehors du contexte de l'application originale ne donnerait accès qu'au flux micro brut, sans réponse de l'assistant.

### 15.14 Réassemblage `PHOTO_TRANS` corrigé — un chunk dupliqué corrompait le JPEG

📌 **Observation** : lors d'une capture, le fichier JPEG reconstruit faisait **18 344 octets** alors que `PHOTO_START` en annonçait **17 844** (+500 octets, soit environ la taille d'un chunk BLE plein) ; le fichier obtenu était bien un JPEG corrompu (en-tête `FFD8` et fin `FFD9` corrects, mais données incohérentes au milieu — confirmé par ImageMagick : « Corrupt JPEG data: premature end of data segment », « found marker 0xd3 instead of RST4 »).

🔍 **Analyse** : le bug était dans l'outil de test, pas dans le protocole. `ble_probe` concaténait chaque chunk `PHOTO_TRANS` dans l'ordre d'arrivée (`Data.append`) sans jamais utiliser le compteur d'octets cumulé transporté dans les 4 premiers octets de son payload (§15.9) — alors que ce compteur existe précisément pour permettre un réassemblage par position. Un chunk réémis ou livré en double par la couche BLE (retransmission au niveau liaison, indétectable au niveau applicatif sans ce compteur) se retrouvait donc simplement dupliqué dans le tampon, décalant tout le reste du fichier. Le correctif écrit désormais chaque chunk à sa position déclarée (`offset`) dans un tampon pré-dimensionné à la taille annoncée par `PHOTO_START`, ce qui rend le réassemblage correct même en cas de doublon (écriture idempotente au même endroit) ou de réordonnancement, et journalise un avertissement explicite si un chevauchement ou un manque est détecté.

### 15.15 La photo transférée par BLE n'est qu'un aperçu — la vraie photo est 10 fois plus grande

📌 **Observation** : la photo capturée par `ble_probe` via `TAKE_PHOTO`/`PHOTO_START`/`TRANS`/`END` (paramètre haute qualité, 0x31) fait **320×180 pixels**, une fois décodée et vérifiée lisible après le correctif du §15.14. En parallèle, l'utilisation de l'**application officielle iOS** pour importer le même type de contenu (bouton « prendre une photo » puis import depuis la galerie) a produit un fichier de **3200×2400 pixels** — une image environ 111× plus grande en nombre de pixels.

🔍 **Analyse** : ceci confirme, en conditions réelles, l'hypothèse du §9.5 : le protocole BLE `PHOTO_START`/`TRANS`/`END` ne transporte qu'un **aperçu basse résolution**, quel que soit le paramètre de qualité demandé à `TAKE_PHOTO` — la photo complète, stockée localement sur les lunettes en pleine résolution, n'est accessible que par l'import WiFi (§9.5). Quiconque implémenterait un client BLE-only sur la base des seules sections §9.1-9.3 de ce document obtiendrait donc des photos utilisables pour un aperçu, mais jamais en pleine résolution.

### 15.16 Le mémo vocal RECORD_AUDIO est bien récupérable — par WiFi, converti en MP3

📌 **Observation** : capture d'écran fournie par l'utilisateur (iOS, application officielle) : après avoir déclenché un enregistrement vocal via l'écran d'accueil (`RECORD_AUDIO`, §6.2.1), l'écran « Album » de l'application affiche « 1 fichier multimédia à importer » ; cliquer sur « importer » déclenche une demande de connexion à un réseau WiFi hébergé par les lunettes (« EYEVUE souhaite se connecter au réseau Wi-Fi "DH-Twl-593BB8" ? ») ; le fichier récupéré est un **MP3** contenant bien la voix enregistrée sur les lunettes.

🔍 **Analyse** : confirme empiriquement le mécanisme du §9.5 de bout en bout, y compris la conversion audio locale (les lunettes n'envoient pas nativement du MP3 — c'est le téléphone qui transcode après téléchargement, via `AudioConverter.java`/FFmpegKit). Le nom du réseau observé (préfixe « DH-Twl- ») confirme la variante matérielle « T » identifiée au §9.5 (mode point d'accès, `192.168.169.1`). L'auteur de la capture note que le mécanisme Android est vraisemblablement identique (même backend/protocole), ce qui reste cohérent avec le code décompilé analysé dans ce document, mais n'a pas été vérifié indépendamment sur un appareil Android réel.

### 15.17 ⭐ `DEVICE_PHOTO_RECOGNITION` (0x0A) déclenche, lui aussi, le flux microphone — avec un bonus : la vraie notification du mot de réveil

📌 **Observation** : la sonde `probeDevicePhotoRecognition` — qui envoie le commandId `0x0A`, normalement une notification que les lunettes envoient à l'app (jamais l'inverse) — produit sur matériel réel une véritable notification `commandId 151` en provenance des lunettes (`0xAC 55 00 03 97 01 98`, CRC vérifié : `0x97+0x01=0x98` ✓), suivie immédiatement d'un flux `APP_RECEIVE_VOICE_DATA` (0x46) complet, sans jamais envoyer `APP_START_VOICE_RECOGNITION` (0x57).

🔍 **Analyse** : ceci va plus loin que la confirmation du §15.13 — cette fois, la commande produit **exactement la même paire d'évènements** qu'un vrai déclenchement du mot de réveil « Hi Luma » décrit au §10.3 (notification 151 **puis** flux audio), et pas seulement le flux audio isolément. Écrire `0x0A` depuis l'app semble donc pousser le firmware à rejouer intégralement la séquence normalement réservée à sa propre détection locale du mot de réveil — une simulation plus fidèle du vrai déclenchement que `APP_START_VOICE_RECOGNITION` seul. Combiné à l'absence totale d'appel à `startVoiceRecognition()` dans le code décompilé (§15.6/§15.13), ceci suggère que le firmware traite certains commandIds de façon symétrique/bidirectionnelle plutôt que strictement unidirectionnelle comme le laissait supposer la lecture du code Android seul — une nuance qu'une analyse de code, aussi rigoureuse soit-elle, ne pouvait pas révéler sans test sur matériel réel.

### 15.18 `PHOTO_START` sous-évalue systématiquement la taille réelle de la photo d'environ un chunk

📌 **Observation** : sur deux captures indépendantes portant sur des photos de tailles différentes, la taille finale reçue a dépassé de **très exactement 500 octets** la taille annoncée par `PHOTO_START` — `17 844 → 18 344` puis `11 352 → 11 852`. Dans les deux cas, aucun avertissement de chevauchement (§9.2/§15.14) ne s'est déclenché, ce qui exclut le bug de duplication déjà corrigé comme explication.

🔍 **Analyse** : un écart identique (+500 octets, l'ordre de grandeur d'un chunk BLE plein) sur deux tailles de photo différentes n'est pas compatible avec une coïncidence ou un chunk dupliqué — cela pointe vers un **defaut systématique du champ de taille de `PHOTO_START`**, qui semble ne pas compter un chunk (probablement le dernier, ou un chunk de garde/padding) dans son total annoncé. Le réassemblage par offset (§15.14) reste correct dans ce cas — le tampon grandit simplement au-delà de la taille préallouée pour accueillir les octets réellement reçus — et les fichiers produits restent des JPEG valides. Cette marge d'environ un chunk doit être anticipée par toute réimplémentation qui utiliserait la taille de `PHOTO_START` pour une préallocation stricte plutôt qu'indicative.

### 15.19 Pourquoi `probeDevicePhotoRecognition` ne reçoit jamais de fin de flux — vérification dans le code source

📌 **Observation de terrain** : le test `probeDevicePhotoRecognition` (§15.17) démarre bien un flux audio réel, mais celui-ci ne se termine jamais de lui-même dans la fenêtre observée — aucune notification `commandId 153` (§9.2/§14.1, alias de `PHOTO_END`/`APP_RECEIVE_VOICE_DATA_END`) n'arrive spontanément, même après un silence prolongé.

🔍 **Vérification dans le code décompilé (Android)** : une relecture ciblée montre que **l'application elle-même n'envoie jamais de commande BLE « arrête le flux » dans le déroulement normal d'une conversation** :
- `onMessage(String)` d'`AiWebSocketManager.java` (lignes 888-1036, lu intégralement) : sur `"transcribe"` avec transcription finale (1019-1029), l'app positionne seulement `isMutePcmByte=true` — ce qui coupe sa **propre réémission** du PCM vers le cloud (`send(byte[])`, ligne 769) — **aucune écriture BLE n'a lieu**. Sur `"realtimeStopped"` (933-956) non plus.
- La seule commande BLE d'arrêt réellement appelée, `stopVoiceRecognition()` → `APP_STOP_VOICE_RECOGNITION` (0x56), ne l'est que sur des chemins d'erreur/timeout côté cloud (fermeture du websocket, timeout de 30 s sans réponse IA, timeout de 5 s sans voix détectée **côté serveur**, message cloud `"quit"` explicite, ou en retour des commandes matériel→app `APP_CANCEL_VOICE_RECOGNITION`/`APP_CANCEL_AI_VOICE`) — jamais sur une simple fin de phrase normale.
- **`onPcmEnd()`, le gestionnaire censé réagir au commandId 153, a un corps de fonction entièrement vide** (`EyevueAiService.java:104-106`). Même si les lunettes envoyaient un vrai 153 dans cette version de l'app, rien ne se passerait côté application.
- `cancelVoiceRecognition()` (0x49), `cancelAiVoiceBroadcast()` (0x51) et `startVoiceRecognition()` (0x57, §15.13) n'ont **aucun point d'appel** ailleurs dans l'app — confirmé mort/inutilisé, cohérent avec le §15.6/§15.13.
- Le mode envoyé au serveur est systématiquement `"mode":"duplex"` (`AiWebSocketManager.startAiAsr`, ligne 648, codé en dur) ; aucun paramètre BLE (payload de `SET_VOICE_ASSISTANT_STATUS`/`VoiceAssistantBean`, §7.17) ne code un troisième bit de type « détection de fin de phrase activée ».

**Conclusion** : ce n'est ni un paramètre à activer côté app, ni une détection à implémenter côté app — la conception suppose que **les lunettes elles-mêmes décident, en interne, quand arrêter d'émettre le flux `APP_RECEIVE_VOICE_DATA`** (via leur propre détection de silence/VAD embarquée dans le firmware), l'application se contentant d'ignorer/couper sa réémission une fois la transcription finale reçue du cloud. Rien dans le code ne permet de configurer ce comportement par BLE. Il reste une possibilité non tranchée par la seule lecture du code : `DEVICE_PHOTO_RECOGNITION` (0x0A) étant normalement une notification **lunettes→app** (jamais l'inverse), l'écrire nous-mêmes pourrait déclencher le flux audio en effet de bord sans passer par la même machine à états interne qu'un véritable mot de réveil détecté acoustiquement — d'où l'ajout du test passif du §15.20.

### 15.20 Nouveau test : écoute passive d'un vrai « Hi Luma »

Pour lever l'ambiguïté du §15.19 sans injecter de commande synthétique, un nouveau test **passif** a été ajouté à `ble_probe` (`validatePassiveWakeWordListen`) : il n'envoie **rien** par BLE — il arme simplement la capture audio et attend un mot de réveil réellement prononcé par le testeur, avec les mêmes trois conditions d'arrêt que §15.17 (marqueur `commandId 153` / silence ≥4 s / plafond de 30 s), plus une confirmation explicite de la réception du marqueur de **début** (`commandId 151`) pour s'assurer que le mot de réveil a bien été détecté. Comparer son comportement à celui de `probeDevicePhotoRecognition` permettra de déterminer si le déclenchement synthétique (0x0A) contourne effectivement une partie de la machine à états réelle du mot de réveil.

### 15.21 ⭐ Le mot de réveil réel se comporte exactement comme le déclenchement synthétique — et le firmware n'émet aucune détection de silence

📌 **Observation de terrain** : `validatePassiveWakeWordListen` a été exécuté avec un vrai « Hi Luma » prononcé par le testeur. Résultat :
- Une véritable notification `commandId 151` est bien arrivée (`wakeWordStartMarkerSeen = yes`) — le mot de réveil a été correctement détecté acoustiquement par les lunettes, sans aucune commande BLE envoyée par le tool.
- **1200 paquets audio** `APP_RECEIVE_VOICE_DATA` ont été reçus sur les 30,1 s de la fenêtre d'écoute — soit ~40 paquets/s, une cadence continue et régulière observable sur toute la durée du test (aucune pause visible dans le flux, y compris pendant la consigne donnée au testeur de se taire après sa phrase).
- Aucune notification `commandId 153` n'est arrivée : le test s'est terminé uniquement via le plafond de sécurité de 30 s (`max duration (30s) safety cap — stream was still active!`), exactement comme pour `probeDevicePhotoRecognition` (§15.17/§15.19).

🔍 **Analyse** : ce résultat tranche l'ambiguïté laissée ouverte au §15.19 dans les deux sens :
1. **Le déclenchement synthétique (`DEVICE_PHOTO_RECOGNITION`, 0x0A) ne contourne rien** — un vrai mot de réveil détecté acoustiquement produit le même comportement (151 puis flux continu sans fin spontanée) que la commande synthétique. Ce n'était donc pas un artefact du contournement de la machine à états par l'écriture directe du commandId 10.
2. **Le firmware n'implémente aucune détection de silence/VAD locale sur ce flux** — si c'était le cas, le débit de paquets aurait dû ralentir ou s'arrêter pendant le silence intentionnel du testeur après sa phrase ; au lieu de cela, le flux est resté à un débit constant (~40 paquets/s) pendant toute la fenêtre de 30 s. Ceci va plus loin que la conclusion prudente du §15.19 (« les lunettes décident en interne, via leur propre VAD ») : il n'y a, en fait, **pas de VAD détectable côté lunettes du tout** — elles retransmettent en continu tant qu'elles ne reçoivent pas d'ordre d'arrêt.

**Conclusion** : la fin de session n'est ni pilotée par BLE depuis l'app (confirmé au §15.19 : aucune écriture BLE en fin de phrase normale), ni décidée localement par un silence détecté sur les lunettes (confirmé ici : le débit ne varie pas pendant le silence). La seule commande d'arrêt BLE qui existe côté app, `APP_STOP_VOICE_RECOGNITION` (0x56), n'est appelée que sur des chemins d'erreur/timeout **côté cloud** (§15.19) — ce qui suggère que dans l'usage réel, c'est le **serveur cloud** qui décide de la fin de la conversation (fin de la synthèse vocale de la réponse, timeout serveur, etc.) et notifie l'app par WebSocket, qui à son tour enverrait `APP_STOP_VOICE_RECOGNITION` aux lunettes — un mécanisme entièrement hors de portée d'un test BLE autonome sans le service cloud réel. Une piste de test restante, non essayée : envoyer manuellement `APP_STOP_VOICE_RECOGNITION` (0x56) pendant un flux déclenché par un vrai mot de réveil (et non par `probeStartVoiceRecognition`), pour vérifier que cette commande stoppe bien un flux d'origine acoustique authentique et pas seulement un flux auto-déclenché par l'app elle-même.

### 15.22 ⭐ Un mode de secours « reconnaissance locale hors-ligne » avec fenêtre d'écoute fixe d'environ 6–7 s, indépendant du téléphone

📌 **Observation de terrain** : test réalisé avec l'**application officielle iOS** (pas `ble_probe`), en deux temps :
1. **Téléphone allumé, app connectée** : « Hi Luma » → bip → le testeur parle → après un délai variable, un second bip (tonalité différente) marque la fin, et le prompt est traité — comportement cohérent avec le pipeline cloud/WebSocket documenté au §10.3-10.6 (fin de session pilotée par le serveur, §15.19/§15.21).
2. **Téléphone entièrement éteint** (donc aucune connexion BLE possible, aucun cloud) : « Hi Luma » prononcé à voix haute → bip identique → le testeur parle → bip de fin après **une durée constamment mesurée à ~6-7 s**, quel que soit le contenu (avec ou sans prompt, avec ou sans silences).

🔍 **Analyse** : l'invariance de cette durée face au contenu (silence ou parole) et sa **totale indépendance vis-à-vis d'un téléphone connecté** indique un mode de fonctionnement autonome des lunettes, distinct du pipeline cloud/duplex habituel : une fenêtre d'écoute à **durée fixe câblée dans le firmware** (pas de VAD, pas de round-trip serveur possible puisqu'aucun pair BLE n'est connecté). Ceci recoupe deux éléments déjà documentés :
- `VoiceAssistantBean.isLocalOfflineSpeech` (§7.17) — un drapeau BLE-lisible explicitement nommé « reconnaissance vocale locale hors-ligne », observé à `true` sur l'unité testée en §15.11.
- Le bit de capacité `localOfflineVoice` du masque `SupportFunctionBean` (§7.14).
- Le SDK tiers « IVW » (*Interactive Voice Wakeup*, `com/platon/offlinesdk/ivw/IVWActivity.java`) trouvé mort côté APK (§10.12) — sa présence dans l'app sans aucun point d'appel s'explique si l'équivalent fonctionnel tourne en réalité **sur le microcontrôleur des lunettes elles-mêmes**, pas côté téléphone.

**Conclusion** : les lunettes semblent implémenter deux modes distincts pour le pipeline vocal, sélectionnés automatiquement selon qu'un pair BLE est connecté ou non :
- **Mode « duplex » cloud** (téléphone + app connectés) : durée variable, fin décidée par le serveur (§15.19), observée jusqu'à 30 s+ sans coupure spontanée dans nos tests BLE (§15.21).
- **Mode « local hors-ligne »** (aucune connexion BLE) : fenêtre fixe d'environ 6-7 s, probablement portée entièrement par le firmware des lunettes.

Ceci n'a pas encore été vérifié directement en observant les trames BLE elles-mêmes (le téléphone étant éteint, `ble_probe` ne peut par définition rien capturer pendant ce test) — seule la synchronisation des bips a été mesurée à l'oreille. Piste de test restante : reproduire ce mode avec `ble_probe` connecté mais **sans jamais écrire de commande** (`validatePassiveWakeWordListen` s'en approche déjà), en observant si le simple fait qu'un central BLE soit apparié (sans app EyevueGlassApp dessus) suffit à re-basculer les lunettes en mode « duplex » (comportement du §15.21, streaming continu au-delà de 6-7 s) ou si elles retombent quand même sur la fenêtre fixe de secours — ce qui distinguerait un critère « `EyevueGlassApp` spécifiquement reconnu comme pair » d'un critère « BLE connecté ou non » plus générique. Ceci est directement pertinent pour la conception du module de démonstration (VAD/MistralAI) : si `ble_probe` déclenche le mode « duplex » simplement en restant connecté, une démo autonome pourra compter sur des flux longs sans plafond fixe ; sinon, elle devra composer avec une fenêtre d'environ 6-7 s par énoncé.

### 15.23 ⭐ `app/getfilelist` répond en JSON sur cette unité, pas en XML

📌 **Observation de terrain** : `probeOpenWifiMediaImport` (§9.5/§9.6), après jonction WiFi automatique réussie, a récupéré une réponse réelle de `http://192.168.169.1/app/getfilelist` :

```json
{"result":0,"info":[
  {"folder":"EVENT","files":[
    {"name":"EVENT/20260719184934739.jpg","size":350,"createtimestr":"20260719184934","type":1},
    {"name":"EVENT/20260722183934735.jpg","size":392,"createtimestr":"20260722183934","type":1},
    {"name":"EVENT/20260722184514735.jpg","size":387,"createtimestr":"20260722184514","type":1},
    {"name":"EVENT/20260722184556741.jpg","size":592,"createtimestr":"20260722184556","type":1}
  ],"count":4},
  {"folder":"AAC","files":[{"name":"AAC/20260717212915064.aac","size":16,"createtimestr":"...","type":...}, ...]}
]}
```

🔍 **Analyse** : ceci confirme la seconde des deux hypothèses déjà envisagées à l'Annexe A.1 (« Parsing de la liste de fichiers HTTP — XML `app/getfilelist` / JSON `PhotoApBean` ») — mais c'est bien le format **JSON** qui est actif sur cette unité, pas le parseur XML `FileListParser`/`<File><NAME>...` trouvé dans le code décompilé (§9.5). Points notables :
- `result` (0 = succès, valeur d'erreur probablement non-nulle sinon) puis `info`, un tableau **groupé par dossier** (`EVENT`, `AAC`, etc. — vraisemblablement aussi `DCIM`/vidéo selon le contenu réel présent), chaque groupe portant son propre `count`.
- Le champ `name` de chaque fichier inclut déjà le préfixe de dossier (`"EVENT/20260719184934739.jpg"`), utilisable tel quel pour construire l'URL de téléchargement : `http://192.168.169.1/` + `name` (cohérent avec `f00.h0 + name` en mode AP, §9.6/§15.23, la partie `iec.java:startDownLoad()` déjà documentée).
- `type` (1 pour les `.jpg` observés) est probablement un discriminant de type de média (photo/vidéo/audio) — sa plage de valeurs complète reste à confirmer sur d'autres types de fichiers.
- Le firmware n'expose donc probablement PAS les deux formats en parallèle (pas de négociation de type de contenu observée) — soit le parseur XML du décompilé sert une variante matérielle différente, soit il s'agit de code mort/legacy conservé côté app pour compatibilité descendante avec d'anciennes unités.

`ble_probe` (`WifiMediaFileListParser` dans `WifiMediaManager.swift`) essaie maintenant JSON en priorité, avec repli sur le parseur XML `FileListParser`-compatible en cas d'échec du décodage JSON — pour rester compatible avec les deux variantes possibles sans supposer laquelle est présente.

### 15.24 ⭐ Sur cette unité, le paramètre P2P d'`OPEN_WIFI` ouvre le même réseau que le paramètre AP — pas un vrai Wi-Fi Direct

📌 **Observation de terrain** : `probeWifiP2PMode` a envoyé `OPEN_WIFI` avec le paramètre P2P (`GET_WIFI_P2P`/0x31) plutôt que AP (§9.5), sur la même unité de test que tous les autres essais WiFi de ce document (identifiée « T »/AP via son SSID `DH-TwI-593BB8`, §9.4/§9.5). Résultat :
- Les lunettes ont répondu avec le **même SSID** `DH-TwI-593BB8` que le mode AP (pas un identifiant/nom de pair Wi-Fi Direct différent).
- La jonction automatique (`WifiAutoJoiner`, CoreWLAN) a réussi avec le mot de passe **`"12345678"`** — le même mot de passe fixe utilisé pour l'AP, alors que l'analyse de code (§9.7) avait établi que la vraie app Android n'utilise **aucun** mot de passe en P2P (négociation WPS Push-Button à la place).
- Une fois joint, le Mac a reçu l'adresse **`192.168.169.100`** — le même sous-réseau `/24` que le mode AP (passerelle `192.168.169.1`), **pas** `192.168.49.x` (l'adresse P2P attendue d'après `f00.d0` dans le code décompilé, §9.6/§9.7).
- Le flux RTSP de live-preview et `app/getfilelist` répondent tous les deux sur `192.168.169.1`, avec un contenu identique à celui déjà observé en mode AP (§15.23) — et **aucune réponse** sur `192.168.49.207`.

🔍 **Analyse** : ces quatre observations concordent parfaitement — sur cette unité matérielle précise, demander le mode P2P via `OPEN_WIFI` ouvre en réalité **le réseau AP standard**, identique en tout point (SSID, mot de passe, sous-réseau, services HTTP/RTSP) à ce qu'ouvre le paramètre AP. Deux explications possibles, non exclusives :
1. **Le firmware des lunettes ignore purement et simplement le paramètre AP/P2P d'`OPEN_WIFI`** et ouvre toujours le même point d'accès WPA2 fixe, quel que soit le byte envoyé — la distinction AP/P2P n'existerait alors qu'au niveau de la configuration serveur (`iv6.r`, §9.4/§9.5) qui dit à l'app Android **quelle API de connexion utiliser** (`WifiApConnector` vs `WifiP2pConnector`, §9.7), sans que cela change quoi que ce soit côté lunettes.
2. **Le vrai mode Wi-Fi Direct (avec négociation WPS, adressage `192.168.49.x`) n'existe que sur les unités matérielles réellement configurées comme variante P2P côté serveur** — cette unité, provisionnée comme variante « T »/AP, n'implémenterait tout simplement pas cette capacité, et répondrait par défaut avec son seul mode réel (AP) même si on le lui demande explicitement en P2P.

Il est impossible de trancher entre ces deux hypothèses sans accès à une unité provisionnée en variante P2P — mais dans les deux cas, la conclusion pratique est la même : **pour cette unité, `WifiAutoJoiner` peut ignorer la distinction AP/P2P et toujours cibler `192.168.169.1` avec le mot de passe `12345678`**, y compris quand le paramètre P2P est utilisé. `probeWifiP2PMode` a été mis à jour pour essayer les deux adresses IP possibles (`192.168.49.207` puis `192.168.169.1`) plutôt que de supposer laquelle s'applique.

### 15.25 ⭐ Les commandId de gestes (§14.4) ne sont *pas* des événements temps réel — confirmé par test physique passif

📌 **Observation de terrain** : `validateGesturePassivePhysicalListen` — qui n'envoie rien par BLE et attend passivement une notification pendant que le testeur exécute physiquement les 5 gestes (balayage avant, balayage arrière, clic simple, double clic, triple clic) sur la surface tactile des lunettes — n'a reçu **aucune notification**, quel que soit le geste effectué.

🔍 **Analyse** : ceci tranche l'ambiguïté laissée ouverte au §14.4. Les commandId 0x07/0x08/0x09/0x10/0x11 (et 0x43, `GESTURE_RECOVER`) ne sont **pas** des notifications temps réel signalant qu'un geste physique vient de se produire — ce sont **purement des commandId de configuration** (lecture de l'assignation actuelle après `APP_GET_DEVICE_STATUS`, confirmation après écriture d'une nouvelle assignation, cf. `validateGestureConfigReadback`/`validateGestureSetAndRestore`). Quand l'utilisateur exécute réellement un balayage ou un clic sur les lunettes, celles-ci n'envoient **aucune trame BLE** correspondante au téléphone via ce canal.

**Conclusion, précisée et sourcée** : l'action assignée à un geste (volume +/-, pause/lecture/répondre/raccrocher, piste précédente/suivante) ne peut, par nature, pas être purement locale — l'état de lecture (Spotify, appel en cours, etc.) vit côté téléphone. Le mécanisme réel n'est donc pas « le firmware agit seul », mais **un second canal radio, entièrement distinct du GATT BLE personnalisé** : l'app gère une vraie connexion **Bluetooth classique A2DP** vers les lunettes — `BluetoothUtil.java` importe et utilise directement `android.bluetooth.BluetoothA2dp` (`connectDeviceA2dp`/`disconnectDeviceA2dp`/`getActivityDevice`, lignes 77-542), et la commande BLE `DEVICE_CONNECT_A2DP` (0x68/104, `connectA2dp()`) sert précisément à déclencher cet appairage classique. Une fois cette connexion A2DP établie, **AVRCP** (contrôle média à distance) et **HFP** (téléphonie mains-libres) s'activent automatiquement comme profils compagnons — géré au niveau de la pile Bluetooth de l'OS, pas par du code applicatif dédié. Quand le geste physique a lieu, les lunettes envoient donc la commande AVRCP/HFP correspondante **directement sur cette liaison Bluetooth classique**, un canal radio entièrement séparé du GATT BLE (`0000aa12-...`) que `ble_probe` surveille — d'où l'absence totale de trame observée, quel que soit le geste. Le canal BLE personnalisé ne sert donc qu'à **configurer** l'assignation (pour l'affichage dans `EyevueDeviceGestureActivity`), jamais à véhiculer l'événement en temps réel.

---

## 16. 📚 Annexes

### A.1 Liste des Fichiers Sources Analysés

**Protocole BLE et commandes**

| Fichier | Description | Importance |
|--------|-------------|------------|
| [BlueConstant.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/BlueConstant.java) | Constantes BLE (UUIDs, timeouts, filtres) | ⭐⭐⭐⭐⭐ |
| [Datagram.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Datagram.java) | Structure des trames « commandes » | ⭐⭐⭐⭐⭐ |
| [LeHeader.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/LeHeader.java) | En-tête BLE | ⭐⭐⭐⭐⭐ |
| [SppHeader.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/SppHeader.java) | En-tête SPP | ⭐⭐⭐ |
| [Command.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/Command.java) | 65 commandes + 89 paramètres | ⭐⭐⭐⭐⭐ |
| [BleCore.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BleCore.java) | Gestion BLE (connexion, notifications, écriture) | ⭐⭐⭐⭐⭐ |
| [BluetoothCore.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/BluetoothCore.java) | Classe mère de `BleCore` | ⭐⭐⭐ |
| [SendCommandViaBle.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/SendCommandViaBle.java) | Envoi des commandes | ⭐⭐⭐⭐⭐ |
| [ModBleResponse.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/ModBleResponse.java) | Routeur de réponses (~30 cas) | ⭐⭐⭐⭐⭐ |
| [ModResponse.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/ModResponse.java) | Interface implémentée par `ModBleResponse` | ⭐⭐ |
| [FunctionCore.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/manager/FunctionCore.java) | Classe mère de `SendCommandViaBle` | ⭐⭐⭐ |
| [FileDatagram.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/FileDatagram.java) | Transfert de fichiers (aperçu BLE uniquement, §9.1-9.3) | ⭐⭐⭐⭐ |

**Import média WiFi (§9.5)**

| Fichier | Description | Importance |
|--------|-------------|------------|
| [PhotoListFragment.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/photo/PhotoListFragment.java) | UI galerie/import déclenchant le flux WiFi | ⭐⭐⭐⭐ |
| `defpackage/iec.java` | ViewModel du flux d'import (connexion WiFi, liste de fichiers, téléchargement) | ⭐⭐⭐⭐⭐ |
| [EyevueOtaActivity.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/setting/EyevueOtaActivity.java) / [EyevueTOtaActivity.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/setting/EyevueTOtaActivity.java) | Constantes d'adresse IP réutilisées par l'import média (P2P vs point d'accès) | ⭐⭐⭐ |
| [AudioConverter.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/utils/AudioConverter.java) | Conversion locale WAV/AAC → MP3 (FFmpegKit) des mémos vocaux importés | ⭐⭐⭐ |
| `defpackage/f24.java`, `defpackage/e10.java`, `defpackage/e24.java` | Parsing de la liste de fichiers HTTP (XML `app/getfilelist` / JSON `PhotoApBean`) | ⭐⭐ |
| [FileHeader.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/protocol/FileHeader.java) | En-tête de fichier | ⭐⭐⭐⭐ |
| [DeviceCapability.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/DeviceCapability.java) | Enum des capacités matérielles (bits 0-12) | ⭐⭐⭐ |
| [DeviceCapabilityParser.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/bluetooth/DeviceCapabilityParser.java) | Décodage du masque de capacités | ⭐⭐ |
| `bluetooth/ota/**` (SDK Jieli) | Pile OTA du chipset Bluetooth, distincte du WIFI_OTA applicatif | ⭐⭐⭐ |

**Outil de validation terrain (§15)**

| Fichier | Description | Importance |
|--------|-------------|------------|
| [app/tools/ble_probe/main.swift](./app/tools/ble_probe/main.swift) | Sonde CoreBluetooth autonome (macOS) utilisée pour valider le protocole contre du matériel réel — source des observations du §15 | ⭐⭐⭐⭐⭐ |

**Structures de données (Beans)** — `bluetooth/beans/`

| Fichier | Description |
|--------|-------------|
| BaseBytesBean.java | Classe de base des Beans |
| BatteryBean.java | Batterie (réponse `GET_BATTERY`) |
| ReciveBatteryBean.java | Batterie (notification spontanée) |
| DeviceValueBean.java | Versions firmware |
| CommonBean.java / Common2Bean.java | Valeur(s) simple(s) |
| CommonValue2Bean.java | Valeur 16 bits big-endian |
| WifiCmdBean.java | SSID WiFi |
| PhotoValueBean.java | Données photo brutes |
| CustomerCmdBean.java | Identifiants client (PID/VID) |
| DirectionValueBean.java | Orientation caméra |
| IspStateBean.java / IspVersionBean.java | État et version de l'ISP |
| OpusCmdBean.java | Flux audio Opus (assistant vocal) |
| SupportFunctionBean.java | Capacités matérielles |
| SupportSoundBean.java | Probable code mort |
| SyncValueBean.java | Payload de `ACTION_SYNC` |
| VoiceAssistantBean.java | État de l'assistant vocal |
| VolumeValueBean.java | Volumes système/média/appel |
| WearBean.java | Port des lunettes |
| WifiOtaResultBean.java | Résultat OTA |

**Fonctions IA (§10)**

| Fichier | Description | Importance |
|--------|-------------|------------|
| [AiWebSocketManager.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/AiWebSocketManager.java) | Client WebSocket vers le backend IA cloud (protocole, auth, cycle de vie) — 1039 lignes | ⭐⭐⭐⭐⭐ |
| [EyevueAiService.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/services/EyevueAiService.java) | Service Android : point d'entrée, décodage Opus, câblage des listeners BLE | ⭐⭐⭐⭐⭐ |
| [EyevueAiFragment.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/view/ai/EyevueAiFragment.java) | Interface de l'assistant, historique, sélecteur de moteur caché | ⭐⭐⭐⭐ |
| [AiAudioManager.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/stream/AiAudioManager.java) | Routage audio (écouteur/haut-parleur du téléphone) | ⭐⭐⭐ |
| [AiMp3NewPlayerThread.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/stream/AiMp3NewPlayerThread.java) | Lecture du flux MP3 de réponse (ExoPlayer) | ⭐⭐⭐ |
| [AudioHeaderExtractor.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/helper/stream/AudioHeaderExtractor.java) | Extraction de l'en-tête 12 octets des trames audio websocket | ⭐⭐⭐ |
| `com/eyevue/common/bean/ai/{AiCommandBean,AiMessageBean,AiPhotoBean}.java` | Beans des messages entrants du protocole IA | ⭐⭐⭐⭐ |
| [AiChatMessage.java / AiChatMessageDao.java / AiChatMessageDatabase.java](./reverse/com.eyevue.glassapp/sources/com/eyevue/glassapp/database/aichat/) | Historique local des conversations (Room) | ⭐⭐⭐ |
| [defpackage/f00.java](./reverse/com.eyevue.glassapp/sources/defpackage/f00.java) | Constantes d'endpoint et de secret d'authentification IA | ⭐⭐⭐⭐ |
| [defpackage/lph.java](./reverse/com.eyevue.glassapp/sources/defpackage/lph.java) | Client WebSocket vendorisé (Java-WebSocket renommé) | ⭐⭐ |
| [com/iflytek/aikit/core/AiHelper.java](./reverse/com.eyevue.glassapp/sources/com/iflytek/aikit/core/AiHelper.java) | SDK iFlytek AIKit — vendorisé mais inutilisé (§10.11) | ⭐⭐ |
| [com/platon/offlinesdk/ivw/IVWActivity.java](./reverse/com.eyevue.glassapp/sources/com/platon/offlinesdk/ivw/IVWActivity.java) | Démo de mot de réveil hors-ligne — non déclarée dans le manifeste | ⭐⭐ |

### A.2 Glossaire

| Terme | Définition |
|-------|------------|
| BLE | Bluetooth Low Energy |
| GATT | Generic Attribute Profile |
| UUID | Universally Unique Identifier |
| MTU | Maximum Transmission Unit |
| SOF | Start of Frame |
| CRC | Ici, une simple somme de contrôle modulo 256 (ou 65536 pour CRC2), pas un CRC polynomial |
| OTA | Over-The-Air (mise à jour à distance) |
| SPP | Serial Port Profile |
| HFP | Hands-Free Profile (appels) |
| A2DP | Advanced Audio Distribution Profile (streaming audio) |
| ISP | Image Signal Processor — la puce de traitement image/vidéo des lunettes |
| IVW | *Interactive Voice Wakeup* — SDK tiers de détection de mot de réveil hors-ligne, non utilisé (§10.11) |
| Opus | Codec audio compressé utilisé pour le flux vocal remonté par BLE (§7.12, §10.5) |
| Bean | Dans ce document, classe Java de (dé)sérialisation d'un payload BLE en objet applicatif |
| ASR | *Automatic Speech Recognition* — reconnaissance vocale automatique, effectuée côté serveur (§10.6) |
| TTS | *Text-to-Speech* — synthèse vocale, la réponse audio MP3 renvoyée par le backend IA (§10.8) |
| BFF | *Backend For Frontend* — ici, le backend « Watchfun » qui fait office de façade vers les moteurs d'IA en amont (§10.10) |
| Duplex | Mode de conversation où l'utilisateur peut interrompre l'IA en parlant, sans attendre la fin de sa réponse (§10.6) |

---

## ⚠️ Avertissement

**Ce document est basé sur l'analyse du code décompilé de l'application Eyevue Glass App v1.0.65-gp.**

- Les informations sont fournies en l'état, sans garantie d'exactitude ou de complétude. Le comportement observé du code ne garantit pas le comportement observable en conditions réelles (le firmware des lunettes et le backend cloud ne sont pas directement analysables depuis ce seul APK).
- Le protocole peut varier selon les versions de firmware des lunettes et selon les évolutions du backend IA cloud, hors du contrôle de l'application elle-même.
- Certaines fonctionnalités peuvent nécessiter des autorisations spécifiques (permissions Android, appairage, connexion réseau).
- L'utilisation de ces informations pour développer des applications alternatives peut être soumise à des restrictions légales (conditions d'utilisation du fabricant, droit d'auteur sur le firmware/l'APK).
- Toujours valider les affirmations de ce document avec un appareil réel et, idéalement, une capture BLE (HCI snoop / sniffer dédié) et une capture réseau (pour le trafic WebSocket IA) avant de s'appuyer dessus pour une réimplémentation.

---

*Document produit par analyse de reverse engineering du code source décompilé (JADX). Toutes les affirmations sont étayées par des extraits de code originaux, vérifiés fichier par fichier.*
