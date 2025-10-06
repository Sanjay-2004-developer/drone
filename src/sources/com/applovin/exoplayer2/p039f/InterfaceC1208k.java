package com.applovin.exoplayer2.p039f;

import com.applovin.exoplayer2.p039f.C1209l;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.f.k */
/* loaded from: classes.dex */
public interface InterfaceC1208k {

    /* renamed from: IR */
    public static final InterfaceC1208k f3922IR = new InterfaceC1208k() { // from class: com.applovin.exoplayer2.f.k$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p039f.InterfaceC1208k
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return C1209l.getDecoderInfos(str, z, z2);
        }
    };

    List<C1206i> getDecoderInfos(String str, boolean z, boolean z2) throws C1209l.b;
}
