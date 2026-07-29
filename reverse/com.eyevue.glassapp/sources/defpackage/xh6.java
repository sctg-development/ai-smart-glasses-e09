package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
public abstract class xh6 extends xy8.j {
    @Override // xy8.j
    public as1 asChannel() {
        return delegate().asChannel();
    }

    public abstract xy8.j delegate();

    @Override // xy8.j
    public List<nw4> getAllAddresses() {
        return delegate().getAllAddresses();
    }

    @Override // xy8.j
    public cc0 getAttributes() {
        return delegate().getAttributes();
    }

    @Override // xy8.j
    public os1 getChannelLogger() {
        return delegate().getChannelLogger();
    }

    @Override // xy8.j
    public Object getInternalSubchannel() {
        return delegate().getInternalSubchannel();
    }

    @Override // xy8.j
    public void requestConnection() {
        delegate().requestConnection();
    }

    @Override // xy8.j
    public void shutdown() {
        delegate().shutdown();
    }

    @Override // xy8.j
    public void start(xy8.l lVar) {
        delegate().start(lVar);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", delegate()).toString();
    }

    @Override // xy8.j
    public void updateAddresses(List<nw4> list) {
        delegate().updateAddresses(list);
    }
}
