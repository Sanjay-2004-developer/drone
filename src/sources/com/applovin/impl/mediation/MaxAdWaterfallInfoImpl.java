package com.applovin.impl.mediation;

import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class MaxAdWaterfallInfoImpl implements MaxAdWaterfallInfo {
    private final AbstractC1561a akW;
    private final String akX;
    private final List<MaxNetworkResponseInfo> akY;
    private final long akZ;
    private final String name;

    public MaxAdWaterfallInfoImpl(AbstractC1561a abstractC1561a, long j2, List<MaxNetworkResponseInfo> list) {
        this(abstractC1561a, abstractC1561a.m7413xH(), abstractC1561a.m7414xI(), j2, list);
    }

    public MaxAdWaterfallInfoImpl(AbstractC1561a abstractC1561a, String str, String str2, long j2, List<MaxNetworkResponseInfo> list) {
        this.akW = abstractC1561a;
        this.name = str;
        this.akX = str2;
        this.akY = list;
        this.akZ = j2;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public MaxAd getLoadedAd() {
        return this.akW;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getName() {
        return this.name;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getTestName() {
        return this.akX;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.akY;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public long getLatencyMillis() {
        return this.akZ;
    }

    public String toString() {
        return "MaxAdWaterfallInfo{name=" + this.name + ", testName=" + this.akX + ", networkResponses=" + this.akY + ", latencyMillis=" + this.akZ + AbstractJsonLexerKt.END_OBJ;
    }
}
