package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.mediation.p077b.C1568h;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

/* loaded from: classes.dex */
public class MaxAdapterParametersImpl implements MaxAdapterInitializationParameters, MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters {
    private MaxAdFormat adFormat;
    private String adUnitId;
    private Bundle ala;
    private Bundle alb;
    private Boolean alc;
    private Boolean ald;
    private Boolean ale;
    private String alf;
    private boolean alg;
    private String alh;
    private String ali;
    private long alj;
    private Map<String, Object> localExtraParameters;

    private MaxAdapterParametersImpl() {
    }

    /* renamed from: a */
    static MaxAdapterParametersImpl m7259a(AbstractC1561a abstractC1561a) {
        MaxAdapterParametersImpl m7260a = m7260a((C1566f) abstractC1561a);
        m7260a.alh = abstractC1561a.getThirdPartyAdPlacementId();
        m7260a.ali = abstractC1561a.getBidResponse();
        m7260a.alj = abstractC1561a.getBidExpirationMillis();
        return m7260a;
    }

    /* renamed from: a */
    static MaxAdapterParametersImpl m7261a(C1568h c1568h, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl m7260a = m7260a(c1568h);
        m7260a.adUnitId = str;
        m7260a.adFormat = maxAdFormat;
        return m7260a;
    }

    /* renamed from: a */
    static MaxAdapterParametersImpl m7260a(C1566f c1566f) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.adUnitId = c1566f.getAdUnitId();
        maxAdapterParametersImpl.alc = c1566f.hasUserConsent();
        maxAdapterParametersImpl.ald = c1566f.isAgeRestrictedUser();
        maxAdapterParametersImpl.ale = c1566f.isDoNotSell();
        maxAdapterParametersImpl.alf = c1566f.getConsentString();
        maxAdapterParametersImpl.localExtraParameters = c1566f.getLocalExtraParameters();
        maxAdapterParametersImpl.ala = c1566f.getServerParameters();
        maxAdapterParametersImpl.alb = c1566f.getCustomParameters();
        maxAdapterParametersImpl.alg = c1566f.isTesting();
        return maxAdapterParametersImpl;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Map<String, Object> getLocalExtraParameters() {
        return this.localExtraParameters;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getServerParameters() {
        return this.ala;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getCustomParameters() {
        return this.alb;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean hasUserConsent() {
        return this.alc;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean isAgeRestrictedUser() {
        return this.ald;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean isDoNotSell() {
        return this.ale;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getConsentString() {
        return this.alf;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public boolean isTesting() {
        return this.alg;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getThirdPartyAdPlacementId() {
        return this.alh;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getBidResponse() {
        return this.ali;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public long getBidExpirationMillis() {
        return this.alj;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }
}
