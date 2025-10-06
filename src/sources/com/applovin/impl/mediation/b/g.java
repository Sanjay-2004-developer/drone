package com.applovin.impl.mediation.b;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class g {
    private final h auF;
    private final String auG;
    private final String auH;
    private final String auI;
    private final String auJ;
    private final long auK;

    public interface a {
        void a(g gVar);
    }

    public long yJ() {
        return this.auK;
    }

    public static g a(h hVar, com.applovin.impl.mediation.g gVar, String str, long j2) {
        if (hVar == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (gVar == null) {
            throw new IllegalArgumentException("No adapterWrapper specified");
        }
        return new g(hVar, gVar, str, null, j2);
    }

    public static g a(h hVar, String str) {
        return b(hVar, null, str, -1L);
    }

    public static g b(h hVar, com.applovin.impl.mediation.g gVar, String str, long j2) {
        if (hVar == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        return new g(hVar, gVar, null, str, j2);
    }

    private g(h hVar, com.applovin.impl.mediation.g gVar, String str, String str2, long j2) {
        this.auF = hVar;
        this.auI = str;
        this.auJ = str2;
        this.auK = j2;
        if (gVar != null) {
            this.auG = gVar.getSdkVersion();
            this.auH = gVar.getAdapterVersion();
        } else {
            this.auG = null;
            this.auH = null;
        }
    }

    public h yH() {
        return this.auF;
    }

    public String getSdkVersion() {
        return this.auG;
    }

    public String getAdapterVersion() {
        return this.auH;
    }

    public String yI() {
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
