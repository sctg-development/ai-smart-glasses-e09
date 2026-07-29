these were decompiled with:
```bash
# visit https://apkpure.com/eyevue/com.eyevue.glassapp/download
# and download the xapk,
# with unzip extract the apk files from the xapk 
brew install jadx
PWD=$(pwd)
pushd $(mktemp -d)
unzip -o ~/Downloads/EYEVUE_1.0.66-gp_APKPure.xapk
jadx -d config.xxhdpi config.xxhdpi.apk 
jadx -d config.arm64_v8a config.arm64_v8a.apk
jadx -d com.eyevue.glassapp com.eyevue.glassapp.apk 
rm -rf config.xxhdpi.apk config.arm64_v8a.apk com.eyevue.glassapp.apk
cp -a config.xxhdpi $PWD/config.xxhdpi
cp -a config.arm64_v8a $PWD/config.arm64_v8a
cp -a com.eyevue.glassapp $PWD/com.eyevue.glassapp
popd
```