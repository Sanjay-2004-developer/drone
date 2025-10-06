package com.applovin.impl.sdk.a;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.b.h;
import com.applovin.impl.b.m;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.x;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class g extends b {
    static final /* synthetic */ boolean aIM = true;
    private final AtomicBoolean aIF;
    private MediaEvents aIG;
    private final VastProperties aIH;
    private final AtomicBoolean aII;
    private final AtomicBoolean aIJ;
    private final AtomicBoolean aIK;
    private final AtomicBoolean aIL;
    private final com.applovin.impl.b.a ajq;

    public g(com.applovin.impl.b.a aVar) {
        super(aVar);
        this.aIF = new AtomicBoolean();
        this.aII = new AtomicBoolean();
        this.aIJ = new AtomicBoolean();
        this.aIK = new AtomicBoolean();
        this.aIL = new AtomicBoolean();
        this.ajq = aVar;
        float LP = aVar.LP();
        if (aVar.LP() == -1) {
            this.aIH = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.aIH = VastProperties.createVastPropertiesForSkippableMedia(LP, true, Position.STANDALONE);
        }
    }

    @Override // com.applovin.impl.sdk.a.b
    protected AdSessionContext h(WebView webView) {
        VerificationScriptResource createVerificationScriptResourceWithoutParameters;
        if (!aIM && this.ajq.Mf() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (com.applovin.impl.b.b bVar : this.ajq.Mf().Mm()) {
            List<h> Mk = bVar.Mk();
            if (Mk.isEmpty()) {
                m.a(bVar.Ml(), com.applovin.impl.b.f.FAILED_TO_LOAD_RESOURCE, this.sdk);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (h hVar : Mk) {
                    if (CampaignEx.KEY_OMID.equalsIgnoreCase(hVar.My())) {
                        arrayList2.add(hVar);
                    }
                }
                if (arrayList2.isEmpty()) {
                    m.a(bVar.Ml(), com.applovin.impl.b.f.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.sdk);
                } else {
                    ArrayList<URL> arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add(new URL(((h) it.next()).Mz()));
                        } catch (Throwable th) {
                            x xVar = this.logger;
                            if (x.Fn()) {
                                this.logger.c(this.tag, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        m.a(bVar.Ml(), com.applovin.impl.b.f.FAILED_TO_LOAD_RESOURCE, this.sdk);
                    } else {
                        String verificationParameters = bVar.getVerificationParameters();
                        String Mj = bVar.Mj();
                        if (StringUtils.isValidString(verificationParameters) && !StringUtils.isValidString(Mj)) {
                            m.a(bVar.Ml(), com.applovin.impl.b.f.FAILED_TO_LOAD_RESOURCE, this.sdk);
                        } else {
                            for (URL url : arrayList3) {
                                if (StringUtils.isValidString(verificationParameters)) {
                                    createVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(Mj, url, verificationParameters);
                                } else {
                                    createVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url);
                                }
                                arrayList.add(createVerificationScriptResourceWithoutParameters);
                            }
                        }
                    }
                }
            }
        }
        String IT = this.sdk.Cp().IT();
        if (TextUtils.isEmpty(IT)) {
            x xVar2 = this.logger;
            if (x.Fn()) {
                this.logger.i(this.tag, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.sdk.Cp().getPartner(), IT, arrayList, this.ajq.getOpenMeasurementContentUrl(), this.ajq.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            x xVar3 = this.logger;
            if (!x.Fn()) {
                return null;
            }
            this.logger.c(this.tag, "Failed to create ad session context", th2);
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.a.b
    protected AdSessionConfiguration II() {
        try {
            return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.VIDEO, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NATIVE, false);
        } catch (Throwable th) {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.c(this.tag, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.a.b
    protected void a(AdSession adSession) {
        try {
            this.aIG = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.c(this.tag, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jr() {
        this.aIB.loaded(this.aIH);
    }

    @Override // com.applovin.impl.sdk.a.b
    public void IK() {
        b("track loaded", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Jr();
            }
        });
    }

    public void b(final float f2, final boolean z) {
        if (this.aII.compareAndSet(false, true)) {
            b("track started", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.c(f2, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(float f2, boolean z) {
        this.aIG.start(f2, z ? 0.0f : 1.0f);
    }

    public void IX() {
        if (this.aIJ.compareAndSet(false, true)) {
            b("track first quartile", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.Jq();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jq() {
        this.aIG.firstQuartile();
    }

    public void IY() {
        if (this.aIK.compareAndSet(false, true)) {
            b("track midpoint", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.Jp();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jp() {
        this.aIG.midpoint();
    }

    public void IZ() {
        if (this.aIL.compareAndSet(false, true)) {
            b("track third quartile", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.Jo();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jo() {
        this.aIG.thirdQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jn() {
        this.aIG.complete();
    }

    public void Ja() {
        b("track completed", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Jn();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jm() {
        this.aIG.pause();
    }

    public void Jb() {
        b("track paused", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Jm();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jl() {
        this.aIG.resume();
    }

    public void Jc() {
        b("track resumed", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Jl();
            }
        });
    }

    public void Jd() {
        if (this.aIF.compareAndSet(false, true)) {
            b("buffer started", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.Jk();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jk() {
        this.aIG.bufferStart();
    }

    public void Je() {
        if (this.aIF.compareAndSet(true, false)) {
            b("buffer finished", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.Jj();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jj() {
        this.aIG.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bd(boolean z) {
        this.aIG.volumeChange(z ? 0.0f : 1.0f);
    }

    public void bc(final boolean z) {
        b("track volume changed", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                g.this.bd(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ji() {
        this.aIG.skipped();
    }

    public void Jf() {
        b("track skipped", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Ji();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh() {
        this.aIG.adUserInteraction(InteractionType.CLICK);
    }

    public void Jg() {
        b("track clicked", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Jh();
            }
        });
    }
}
