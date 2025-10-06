package com.applovin.impl.mediation.p077b;

import com.applovin.impl.mediation.C1639g;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.mediation.b.g */
/* loaded from: classes.dex */
public class C1567g {
    private final C1568h auF;
    private final String auG;
    private final String auH;
    private final String auI;
    private final String auJ;
    private final long auK;

    /* renamed from: com.applovin.impl.mediation.b.g$a */
    public interface a {
        /* renamed from: a */
        void mo7498a(C1567g c1567g);
    }

    /* renamed from: yJ */
    public long m7497yJ() {
        return this.auK;
    }

    /* renamed from: a */
    public static C1567g m7492a(C1568h c1568h, C1639g c1639g, String str, long j2) {
        if (c1568h == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (c1639g == null) {
            throw new IllegalArgumentException("No adapterWrapper specified");
        }
        return new C1567g(c1568h, c1639g, str, null, j2);
    }

    /* renamed from: a */
    public static C1567g m7493a(C1568h c1568h, String str) {
        return m7494b(c1568h, null, str, -1L);
    }

    /* renamed from: b */
    public static C1567g m7494b(C1568h c1568h, C1639g c1639g, String str, long j2) {
        if (c1568h == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        return new C1567g(c1568h, c1639g, null, str, j2);
    }

    private C1567g(C1568h c1568h, C1639g c1639g, String str, String str2, long j2) {
        this.auF = c1568h;
        this.auI = str;
        this.auJ = str2;
        this.auK = j2;
        if (c1639g != null) {
            this.auG = c1639g.getSdkVersion();
            this.auH = c1639g.getAdapterVersion();
        } else {
            this.auG = null;
            this.auH = null;
        }
    }

    /* renamed from: yH */
    public C1568h m7495yH() {
        return this.auF;
    }

    public String getSdkVersion() {
        return this.auG;
    }

    public String getAdapterVersion() {
        return this.auH;
    }

    /* renamed from: yI */
    public String m7496yI() {
        return this.auI;
    }

    public String getErrorMessage() {
        return this.auJ;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SignalCollectionResult{mSignalProviderSpec=");
        sb.append(this.auF);
        sb.append(", mSdkVersion='");
        sb.append(this.auG);
        sb.append("', mAdapterVersion='");
        sb.append(this.auH);
        sb.append("', mSignalDataLength='");
        String str = this.auI;
        sb.append(str != null ? str.length() : 0);
        sb.append("', mErrorMessage=");
        sb.append(this.auJ);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
