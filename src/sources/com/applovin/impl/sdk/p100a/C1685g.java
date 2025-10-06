package com.applovin.impl.sdk.p100a;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1522b;
import com.applovin.impl.p075b.C1528h;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.p075b.EnumC1526f;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.StringUtils;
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

/* renamed from: com.applovin.impl.sdk.a.g */
/* loaded from: classes.dex */
public class C1685g extends AbstractC1680b {
    static final /* synthetic */ boolean aIM = true;
    private final AtomicBoolean aIF;
    private MediaEvents aIG;
    private final VastProperties aIH;
    private final AtomicBoolean aII;
    private final AtomicBoolean aIJ;
    private final AtomicBoolean aIK;
    private final AtomicBoolean aIL;
    private final C1521a ajq;

    public C1685g(C1521a c1521a) {
        super(c1521a);
        this.aIF = new AtomicBoolean();
        this.aII = new AtomicBoolean();
        this.aIJ = new AtomicBoolean();
        this.aIK = new AtomicBoolean();
        this.aIL = new AtomicBoolean();
        this.ajq = c1521a;
        float m7130LP = c1521a.m7130LP();
        if (c1521a.m7130LP() == -1) {
            this.aIH = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.aIH = VastProperties.createVastPropertiesForSkippableMedia(m7130LP, true, Position.STANDALONE);
        }
    }

    @Override // com.applovin.impl.sdk.p100a.AbstractC1680b
    /* renamed from: h */
    protected AdSessionContext mo8438h(WebView webView) {
        VerificationScriptResource createVerificationScriptResourceWithoutParameters;
        if (!aIM && this.ajq.m7144Mf() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (C1522b c1522b : this.ajq.m7144Mf().m7180Mm()) {
            List<C1528h> m7177Mk = c1522b.m7177Mk();
            if (m7177Mk.isEmpty()) {
                C1533m.m7226a(c1522b.m7178Ml(), EnumC1526f.FAILED_TO_LOAD_RESOURCE, this.sdk);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (C1528h c1528h : m7177Mk) {
                    if (CampaignEx.KEY_OMID.equalsIgnoreCase(c1528h.m7199My())) {
                        arrayList2.add(c1528h);
                    }
                }
                if (arrayList2.isEmpty()) {
                    C1533m.m7226a(c1522b.m7178Ml(), EnumC1526f.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.sdk);
                } else {
                    ArrayList<URL> arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add(new URL(((C1528h) it.next()).m7200Mz()));
                        } catch (Throwable th) {
                            C1820x c1820x = this.logger;
                            if (C1820x.m10022Fn()) {
                                this.logger.m10032c(this.tag, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        C1533m.m7226a(c1522b.m7178Ml(), EnumC1526f.FAILED_TO_LOAD_RESOURCE, this.sdk);
                    } else {
                        String verificationParameters = c1522b.getVerificationParameters();
                        String m7176Mj = c1522b.m7176Mj();
                        if (StringUtils.isValidString(verificationParameters) && !StringUtils.isValidString(m7176Mj)) {
                            C1533m.m7226a(c1522b.m7178Ml(), EnumC1526f.FAILED_TO_LOAD_RESOURCE, this.sdk);
                        } else {
                            for (URL url : arrayList3) {
                                if (StringUtils.isValidString(verificationParameters)) {
                                    createVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(m7176Mj, url, verificationParameters);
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
        String m8447IT = this.sdk.m9153Cp().m8447IT();
        if (TextUtils.isEmpty(m8447IT)) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.sdk.m9153Cp().getPartner(), m8447IT, arrayList, this.ajq.getOpenMeasurementContentUrl(), this.ajq.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            C1820x c1820x3 = this.logger;
            if (!C1820x.m10022Fn()) {
                return null;
            }
            this.logger.m10032c(this.tag, "Failed to create ad session context", th2);
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.p100a.AbstractC1680b
    /* renamed from: II */
    protected AdSessionConfiguration mo8429II() {
        try {
            return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.VIDEO, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NATIVE, false);
        } catch (Throwable th) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.p100a.AbstractC1680b
    /* renamed from: a */
    protected void mo8435a(AdSession adSession) {
        try {
            this.aIG = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jr */
    public /* synthetic */ void m8460Jr() {
        this.aIB.loaded(this.aIH);
    }

    @Override // com.applovin.impl.sdk.p100a.AbstractC1680b
    /* renamed from: IK */
    public void mo8431IK() {
        m8436b("track loaded", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8460Jr();
            }
        });
    }

    /* renamed from: b */
    public void m8473b(final float f2, final boolean z) {
        if (this.aII.compareAndSet(false, true)) {
            m8436b("track started", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    C1685g.this.m8462c(f2, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8462c(float f2, boolean z) {
        this.aIG.start(f2, z ? 0.0f : 1.0f);
    }

    /* renamed from: IX */
    public void m8463IX() {
        if (this.aIJ.compareAndSet(false, true)) {
            m8436b("track first quartile", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    C1685g.this.m8459Jq();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jq */
    public /* synthetic */ void m8459Jq() {
        this.aIG.firstQuartile();
    }

    /* renamed from: IY */
    public void m8464IY() {
        if (this.aIK.compareAndSet(false, true)) {
            m8436b("track midpoint", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1685g.this.m8458Jp();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jp */
    public /* synthetic */ void m8458Jp() {
        this.aIG.midpoint();
    }

    /* renamed from: IZ */
    public void m8465IZ() {
        if (this.aIL.compareAndSet(false, true)) {
            m8436b("track third quartile", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    C1685g.this.m8457Jo();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jo */
    public /* synthetic */ void m8457Jo() {
        this.aIG.thirdQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jn */
    public /* synthetic */ void m8456Jn() {
        this.aIG.complete();
    }

    /* renamed from: Ja */
    public void m8466Ja() {
        m8436b("track completed", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8456Jn();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jm */
    public /* synthetic */ void m8455Jm() {
        this.aIG.pause();
    }

    /* renamed from: Jb */
    public void m8467Jb() {
        m8436b("track paused", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8455Jm();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jl */
    public /* synthetic */ void m8454Jl() {
        this.aIG.resume();
    }

    /* renamed from: Jc */
    public void m8468Jc() {
        m8436b("track resumed", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8454Jl();
            }
        });
    }

    /* renamed from: Jd */
    public void m8469Jd() {
        if (this.aIF.compareAndSet(false, true)) {
            m8436b("buffer started", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C1685g.this.m8453Jk();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jk */
    public /* synthetic */ void m8453Jk() {
        this.aIG.bufferStart();
    }

    /* renamed from: Je */
    public void m8470Je() {
        if (this.aIF.compareAndSet(true, false)) {
            m8436b("buffer finished", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    C1685g.this.m8452Jj();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jj */
    public /* synthetic */ void m8452Jj() {
        this.aIG.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bd */
    public /* synthetic */ void m8461bd(boolean z) {
        this.aIG.volumeChange(z ? 0.0f : 1.0f);
    }

    /* renamed from: bc */
    public void m8474bc(final boolean z) {
        m8436b("track volume changed", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8461bd(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ji */
    public /* synthetic */ void m8451Ji() {
        this.aIG.skipped();
    }

    /* renamed from: Jf */
    public void m8471Jf() {
        m8436b("track skipped", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8451Ji();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jh */
    public /* synthetic */ void m8450Jh() {
        this.aIG.adUserInteraction(InteractionType.CLICK);
    }

    /* renamed from: Jg */
    public void m8472Jg() {
        m8436b("track clicked", new Runnable() { // from class: com.applovin.impl.sdk.a.g$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                C1685g.this.m8450Jh();
            }
        });
    }
}
