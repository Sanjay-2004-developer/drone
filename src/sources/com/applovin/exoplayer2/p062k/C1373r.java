package com.applovin.exoplayer2.p062k;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p062k.C1378w;
import com.applovin.exoplayer2.p062k.InterfaceC1375t;
import com.applovin.exoplayer2.p062k.InterfaceC1377v;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.k.r */
/* loaded from: classes.dex */
public class C1373r implements InterfaceC1377v {
    private final int aaH;

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1377v
    /* renamed from: bm */
    public /* synthetic */ void mo5746bm(long j2) {
        InterfaceC1377v.CC.$default$bm(this, j2);
    }

    public C1373r() {
        this(-1);
    }

    public C1373r(int i2) {
        this.aaH = i2;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1377v
    /* renamed from: a */
    public long mo5745a(InterfaceC1377v.a aVar) {
        IOException iOException = aVar.aaU;
        return ((iOException instanceof C0891ai) || (iOException instanceof FileNotFoundException) || (iOException instanceof InterfaceC1375t.a) || (iOException instanceof C1378w.g) || C1365j.m5696a(iOException)) ? C7963C.TIME_UNSET : Math.min((aVar.f5055sE - 1) * 1000, 5000);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1377v
    /* renamed from: fl */
    public int mo5747fl(int i2) {
        int i3 = this.aaH;
        return i3 == -1 ? i2 == 7 ? 6 : 3 : i3;
    }
}
