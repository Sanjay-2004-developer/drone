package com.applovin.exoplayer2.g.g;

import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.v;

/* loaded from: classes.dex */
public abstract class b implements a.InterfaceC0040a {
    @Override // com.applovin.exoplayer2.g.a.InterfaceC0040a
    public /* synthetic */ void F(ac.a aVar) {
        a.InterfaceC0040a.CC.$default$F(this, aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.applovin.exoplayer2.g.a.InterfaceC0040a
    public /* synthetic */ v kE() {
        return a.InterfaceC0040a.CC.$default$kE(this);
    }

    @Override // com.applovin.exoplayer2.g.a.InterfaceC0040a
    public /* synthetic */ byte[] kF() {
        return a.InterfaceC0040a.CC.$default$kF(this);
    }

    public String toString() {
        return "SCTE-35 splice command: type=" + getClass().getSimpleName();
    }
}
