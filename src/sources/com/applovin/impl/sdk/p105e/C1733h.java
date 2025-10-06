package com.applovin.impl.sdk.p105e;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1524d;
import com.applovin.impl.p075b.C1529i;
import com.applovin.impl.p075b.C1535o;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.p105e.AbstractC1731f;
import com.applovin.impl.sdk.p105e.C1728c;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.impl.sdk.e.h */
/* loaded from: classes.dex */
class C1733h extends AbstractC1731f {
    private final C1521a vastAd;

    public C1733h(C1521a c1521a, C1760n c1760n, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", c1521a, c1760n, appLovinAdLoadListener);
        this.vastAd = c1521a;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1731f, java.lang.Runnable
    public void run() {
        super.run();
        boolean mo7120FF = this.vastAd.mo7120FF();
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            C1820x c1820x2 = this.logger;
            String str = this.tag;
            StringBuilder sb = new StringBuilder("Begin caching for VAST ");
            sb.append(mo7120FF ? "streaming " : "");
            sb.append("ad #");
            sb.append(this.aiL.getAdIdNumber());
            sb.append(APSSharedUtil.TRUNCATE_SEPARATOR);
            c1820x2.m10033f(str, sb.toString());
        }
        if (mo7120FF) {
            if (((Boolean) this.sdk.m9165a(C1709b.aLQ)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(m8850Kl());
                arrayList.addAll(m8886Ky());
                m8846K(arrayList);
                if (this.vastAd.m7132LR()) {
                    mo8853Ko();
                    ArrayList arrayList2 = new ArrayList();
                    AbstractCallableC1722a m8881Kz = m8881Kz();
                    if (m8881Kz != null) {
                        arrayList2.add(m8881Kz);
                    }
                    C1727b m8885KB = m8885KB();
                    if (m8885KB != null) {
                        arrayList2.add(m8885KB);
                    }
                    C1728c m8884KA = m8884KA();
                    if (m8884KA != null) {
                        arrayList2.add(m8884KA);
                    }
                    m8846K(arrayList2);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    if (this.vastAd.m7131LQ() == C1521a.b.COMPANION_AD) {
                        AbstractCallableC1722a m8881Kz2 = m8881Kz();
                        if (m8881Kz2 != null) {
                            arrayList3.add(m8881Kz2);
                        }
                        C1727b m8885KB2 = m8885KB();
                        if (m8885KB2 != null) {
                            arrayList3.add(m8885KB2);
                        }
                        m8846K(arrayList3);
                        mo8853Ko();
                        C1728c m8884KA2 = m8884KA();
                        if (m8884KA2 != null) {
                            arrayList4.add(m8884KA2);
                        }
                        m8846K(arrayList4);
                    } else {
                        C1728c m8884KA3 = m8884KA();
                        if (m8884KA3 != null) {
                            arrayList3.add(m8884KA3);
                        }
                        m8846K(arrayList3);
                        mo8853Ko();
                        AbstractCallableC1722a m8881Kz3 = m8881Kz();
                        if (m8881Kz3 != null) {
                            arrayList4.add(m8881Kz3);
                        }
                        C1727b m8885KB3 = m8885KB();
                        if (m8885KB3 != null) {
                            arrayList4.add(m8885KB3);
                        }
                        m8846K(arrayList4);
                    }
                }
            } else {
                m8851Km();
                m8880Kx();
                if (this.vastAd.m7132LR()) {
                    mo8853Ko();
                }
                if (this.vastAd.m7131LQ() == C1521a.b.COMPANION_AD) {
                    m8877Ku();
                    m8879Kw();
                } else {
                    m8878Kv();
                }
                if (!this.vastAd.m7132LR()) {
                    mo8853Ko();
                }
                if (this.vastAd.m7131LQ() == C1521a.b.COMPANION_AD) {
                    m8878Kv();
                } else {
                    m8877Ku();
                    m8879Kw();
                }
            }
        } else if (((Boolean) this.sdk.m9165a(C1709b.aLQ)).booleanValue()) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(m8886Ky());
            arrayList5.addAll(m8850Kl());
            AbstractCallableC1722a m8881Kz4 = m8881Kz();
            if (m8881Kz4 != null) {
                arrayList5.add(m8881Kz4);
            }
            C1728c m8884KA4 = m8884KA();
            if (m8884KA4 != null) {
                arrayList5.add(m8884KA4);
            }
            C1727b m8885KB4 = m8885KB();
            if (m8885KB4 != null) {
                arrayList5.add(m8885KB4);
            }
            m8846K(arrayList5);
            mo8853Ko();
        } else {
            m8851Km();
            m8880Kx();
            m8877Ku();
            m8878Kv();
            m8879Kw();
            mo8853Ko();
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Finished caching VAST ad #" + this.vastAd.getAdIdNumber());
        }
        long currentTimeMillis = System.currentTimeMillis() - this.vastAd.getCreatedAtMillis();
        C1717d.m8754a(this.vastAd, this.sdk);
        C1717d.m8753a(currentTimeMillis, this.vastAd, this.sdk);
        m8861b(this.vastAd);
        this.vastAd.m7121FH();
        m8847Ki();
    }

    /* renamed from: Ku */
    private void m8877Ku() {
        if (m8848Kj()) {
            return;
        }
        if (this.vastAd.m7142Md()) {
            C1524d m7136LX = this.vastAd.m7136LX();
            if (m7136LX != null) {
                C1529i m7183Mo = m7136LX.m7183Mo();
                if (m7183Mo != null) {
                    Uri m7204MB = m7183Mo.m7204MB();
                    String uri = m7204MB != null ? m7204MB.toString() : "";
                    String m7205MC = m7183Mo.m7205MC();
                    if (URLUtil.isValidUrl(uri) || StringUtils.isValidString(m7205MC)) {
                        if (m7183Mo.m7203MA() == C1529i.a.STATIC) {
                            C1820x c1820x = this.logger;
                            if (C1820x.m10022Fn()) {
                                this.logger.m10033f(this.tag, "Caching static companion ad at " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                            }
                            Uri b2 = m8859b(uri, Collections.emptyList(), false);
                            if (b2 != null) {
                                m7183Mo.m7207u(b2);
                                this.vastAd.m8624aN(true);
                                return;
                            } else {
                                C1820x c1820x2 = this.logger;
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10036i(this.tag, "Failed to cache static companion ad");
                                    return;
                                }
                                return;
                            }
                        }
                        if (m7183Mo.m7203MA() == C1529i.a.HTML) {
                            if (StringUtils.isValidString(uri)) {
                                C1820x c1820x3 = this.logger;
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10033f(this.tag, "Begin caching HTML companion ad. Fetching from " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                                }
                                String dt = m8866dt(uri);
                                if (StringUtils.isValidString(dt)) {
                                    C1820x c1820x4 = this.logger;
                                    if (C1820x.m10022Fn()) {
                                        this.logger.m10033f(this.tag, "HTML fetched. Caching HTML now...");
                                    }
                                    m7183Mo.m7206dR(m8858a(dt, Collections.emptyList(), this.vastAd));
                                    this.vastAd.m8624aN(true);
                                    return;
                                }
                                C1820x c1820x5 = this.logger;
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10036i(this.tag, "Unable to load companion ad resources from " + uri);
                                    return;
                                }
                                return;
                            }
                            C1820x c1820x6 = this.logger;
                            if (C1820x.m10022Fn()) {
                                this.logger.m10033f(this.tag, "Caching provided HTML for companion ad. No fetch required. HTML: " + m7205MC);
                            }
                            if (((Boolean) this.sdk.m9165a(C1709b.aPJ)).booleanValue()) {
                                m7205MC = m8883dv(m7205MC);
                            }
                            m7183Mo.m7206dR(m8858a(m7205MC, Collections.emptyList(), this.vastAd));
                            this.vastAd.m8624aN(true);
                            return;
                        }
                        if (m7183Mo.m7203MA() == C1529i.a.IFRAME) {
                            C1820x c1820x7 = this.logger;
                            if (C1820x.m10022Fn()) {
                                this.logger.m10033f(this.tag, "Skip caching of iFrame resource...");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C1820x c1820x8 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10035h(this.tag, "Companion ad does not have any resources attached. Skipping...");
                        return;
                    }
                    return;
                }
                C1820x c1820x9 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Failed to retrieve non-video resources from companion ad. Skipping...");
                    return;
                }
                return;
            }
            C1820x c1820x10 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "No companion ad provided. Skipping...");
                return;
            }
            return;
        }
        C1820x c1820x11 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Companion ad caching disabled. Skipping...");
        }
    }

    /* renamed from: Kv */
    private void m8878Kv() {
        C1535o m7135LV;
        Uri m7247FI;
        if (m8848Kj()) {
            return;
        }
        if (this.vastAd.m7143Me()) {
            if (this.vastAd.m7134LU() == null || (m7135LV = this.vastAd.m7135LV()) == null || (m7247FI = m7135LV.m7247FI()) == null) {
                return;
            }
            Uri a2 = m8854a(m7247FI.toString(), Collections.emptyList(), false);
            if (a2 != null) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Video file successfully cached into: " + a2);
                }
                m7135LV.m7251j(a2);
                return;
            }
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Failed to cache video file: " + m7135LV);
                return;
            }
            return;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Video caching disabled. Skipping...");
        }
    }

    /* renamed from: Kw */
    private void m8879Kw() {
        String m7140Mb;
        if (m8848Kj()) {
            return;
        }
        if (this.vastAd.m7141Mc() != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Begin caching HTML template. Fetching from " + this.vastAd.m7141Mc() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            m7140Mb = m8863c(this.vastAd.m7141Mc().toString(), this.vastAd.m8593Gx());
        } else {
            m7140Mb = this.vastAd.m7140Mb();
        }
        if (StringUtils.isValidString(m7140Mb)) {
            String a2 = m8858a(m7140Mb, this.vastAd.m8593Gx(), this.aiL);
            if (this.vastAd.shouldInjectOpenMeasurementScriptDuringCaching() && this.vastAd.isOpenMeasurementEnabled()) {
                a2 = this.sdk.m9153Cp().m8448dl(a2);
            }
            this.vastAd.m7147dO(a2);
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Finish caching HTML template " + this.vastAd.m7140Mb() + " for ad #" + this.vastAd.getAdIdNumber());
                return;
            }
            return;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Unable to load HTML template");
        }
    }

    /* renamed from: Kx */
    private void m8880Kx() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching play & pause images...");
        }
        Uri c2 = m8862c(this.aiL.m8614Ht(), "play");
        if (c2 != null) {
            this.aiL.m8628l(c2);
        }
        Uri c3 = m8862c(this.aiL.m8615Hu(), CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        if (c3 != null) {
            this.aiL.m8629m(c3);
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Ad updated with playImageFilename = " + this.aiL.m8614Ht() + ", pauseImageFilename = " + this.aiL.m8615Hu());
        }
    }

    /* renamed from: dv */
    private String m8883dv(String str) {
        String str2 = str;
        for (String str3 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.sdk.m9165a(C1709b.aPK)), 1)) {
            if (!TextUtils.isEmpty(str3)) {
                if (this.aiL.shouldCancelHtmlCachingIfShown() && this.aiL.hasShown()) {
                    C1820x c1820x = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f(this.tag, "Cancelling HTML JavaScript caching due to ad being shown already");
                    }
                    this.aHi.m8767JS();
                    return str;
                }
                Uri b2 = m8859b(str3, Collections.emptyList(), false);
                if (b2 != null) {
                    str2 = str2.replace(str3, b2.toString());
                    this.aiL.m8627k(b2);
                    this.aHi.m8768JT();
                } else {
                    C1820x c1820x2 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "Failed to cache JavaScript resource: " + str3);
                    }
                    this.aHi.m8769JU();
                }
            }
        }
        return str2;
    }

    /* renamed from: Ky */
    protected List<C1728c> m8886Ky() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching play & pause images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.aiL.m8614Ht() != null) {
            arrayList.add(m8856a(this.aiL.m8614Ht().toString(), new C1728c.a() { // from class: com.applovin.impl.sdk.e.h.1
                @Override // com.applovin.impl.sdk.p105e.C1728c.a
                /* renamed from: q */
                public void mo8826q(Uri uri) {
                    C1733h.this.aiL.m8628l(uri);
                    C1820x c1820x2 = C1733h.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1733h.this.logger.m10033f(C1733h.this.tag, "Ad updated with playImageUri = " + uri);
                    }
                }
            }));
        }
        if (this.aiL.m8615Hu() != null) {
            arrayList.add(m8856a(this.aiL.m8615Hu().toString(), new C1728c.a() { // from class: com.applovin.impl.sdk.e.h.2
                @Override // com.applovin.impl.sdk.p105e.C1728c.a
                /* renamed from: q */
                public void mo8826q(Uri uri) {
                    C1733h.this.aiL.m8629m(uri);
                    C1820x c1820x2 = C1733h.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1733h.this.logger.m10033f(C1733h.this.tag, "Ad updated with pauseImageUri = " + uri);
                    }
                }
            }));
        }
        return arrayList;
    }

    /* renamed from: Kz */
    private AbstractCallableC1722a m8881Kz() {
        if (!this.vastAd.m7142Md()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Companion ad caching disabled. Skipping...");
            }
            return null;
        }
        C1524d m7136LX = this.vastAd.m7136LX();
        if (m7136LX == null) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "No companion ad provided. Skipping...");
            }
            return null;
        }
        final C1529i m7183Mo = m7136LX.m7183Mo();
        if (m7183Mo == null) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Failed to retrieve non-video resources from companion ad. Skipping...");
            }
            return null;
        }
        Uri m7204MB = m7183Mo.m7204MB();
        String uri = m7204MB != null ? m7204MB.toString() : "";
        String m7205MC = m7183Mo.m7205MC();
        if (URLUtil.isValidUrl(uri) || StringUtils.isValidString(m7205MC)) {
            if (m7183Mo.m7203MA() == C1529i.a.STATIC) {
                C1820x c1820x4 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Caching static companion ad at " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                }
                return new C1728c(uri, this.vastAd, Collections.emptyList(), false, this.aHi, this.sdk, new C1728c.a() { // from class: com.applovin.impl.sdk.e.h.3
                    @Override // com.applovin.impl.sdk.p105e.C1728c.a
                    /* renamed from: q */
                    public void mo8826q(Uri uri2) {
                        if (uri2 != null) {
                            m7183Mo.m7207u(uri2);
                            C1733h.this.vastAd.m8624aN(true);
                        } else {
                            C1820x c1820x5 = C1733h.this.logger;
                            if (C1820x.m10022Fn()) {
                                C1733h.this.logger.m10036i(C1733h.this.tag, "Failed to cache static companion ad");
                            }
                        }
                    }
                });
            }
            if (m7183Mo.m7203MA() == C1529i.a.HTML) {
                if (StringUtils.isValidString(uri)) {
                    C1820x c1820x5 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f(this.tag, "Begin caching HTML companion ad. Fetching from " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                    }
                    String dt = m8866dt(uri);
                    if (StringUtils.isValidString(dt)) {
                        C1820x c1820x6 = this.logger;
                        if (C1820x.m10022Fn()) {
                            this.logger.m10033f(this.tag, "HTML fetched. Caching HTML now...");
                        }
                        return m8855a(dt, Collections.emptyList(), new AbstractC1731f.a() { // from class: com.applovin.impl.sdk.e.h.4
                            @Override // com.applovin.impl.sdk.p105e.AbstractC1731f.a
                            /* renamed from: du */
                            public void mo8869du(String str) {
                                m7183Mo.m7206dR(str);
                                C1733h.this.vastAd.m8624aN(true);
                            }
                        });
                    }
                    C1820x c1820x7 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "Unable to load companion ad resources from " + uri);
                    }
                } else {
                    C1820x c1820x8 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f(this.tag, "Caching provided HTML for companion ad. No fetch required. HTML: " + m7205MC);
                    }
                    return m8855a(m7205MC, Collections.emptyList(), new AbstractC1731f.a() { // from class: com.applovin.impl.sdk.e.h.5
                        @Override // com.applovin.impl.sdk.p105e.AbstractC1731f.a
                        /* renamed from: du */
                        public void mo8869du(String str) {
                            m7183Mo.m7206dR(str);
                            C1733h.this.vastAd.m8624aN(true);
                        }
                    });
                }
            } else if (m7183Mo.m7203MA() == C1529i.a.IFRAME) {
                C1820x c1820x9 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Skip caching of iFrame resource...");
                }
            }
        } else {
            C1820x c1820x10 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h(this.tag, "Companion ad does not have any resources attached. Skipping...");
            }
        }
        return null;
    }

    /* renamed from: KA */
    protected C1728c m8884KA() {
        final C1535o m7135LV;
        Uri m7247FI;
        if (!this.vastAd.m7143Me()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Video caching disabled. Skipping...");
            }
            return null;
        }
        if (this.vastAd.m7134LU() == null || (m7135LV = this.vastAd.m7135LV()) == null || (m7247FI = m7135LV.m7247FI()) == null) {
            return null;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching video file " + m7135LV + " creative...");
        }
        return m8857a(m7247FI.toString(), Collections.emptyList(), false, new C1728c.a() { // from class: com.applovin.impl.sdk.e.h.6
            @Override // com.applovin.impl.sdk.p105e.C1728c.a
            /* renamed from: q */
            public void mo8826q(Uri uri) {
                if (uri != null) {
                    C1820x c1820x3 = C1733h.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1733h.this.logger.m10033f(C1733h.this.tag, "Video file successfully cached into: " + uri);
                    }
                    m7135LV.m7251j(uri);
                    return;
                }
                C1820x c1820x4 = C1733h.this.logger;
                if (C1820x.m10022Fn()) {
                    C1733h.this.logger.m10036i(C1733h.this.tag, "Failed to cache video file: " + m7135LV);
                }
            }
        });
    }

    /* renamed from: KB */
    protected C1727b m8885KB() {
        if (TextUtils.isEmpty(this.vastAd.m7140Mb())) {
            C1820x c1820x = this.logger;
            if (!C1820x.m10022Fn()) {
                return null;
            }
            this.logger.m10033f(this.tag, "Unable to load HTML template");
            return null;
        }
        return m8855a(this.vastAd.m7140Mb(), this.vastAd.m8593Gx(), new AbstractC1731f.a() { // from class: com.applovin.impl.sdk.e.h.7
            @Override // com.applovin.impl.sdk.p105e.AbstractC1731f.a
            /* renamed from: du */
            public void mo8869du(String str) {
                if (C1733h.this.vastAd.shouldInjectOpenMeasurementScriptDuringCaching() && C1733h.this.vastAd.isOpenMeasurementEnabled()) {
                    str = C1733h.this.sdk.m9153Cp().m8448dl(str);
                }
                C1733h.this.vastAd.m7147dO(str);
                C1820x c1820x2 = C1733h.this.logger;
                if (C1820x.m10022Fn()) {
                    C1733h.this.logger.m10033f(C1733h.this.tag, "Finish caching HTML template " + C1733h.this.vastAd.m7140Mb() + " for ad #" + C1733h.this.vastAd.getAdIdNumber());
                }
            }
        });
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1731f
    /* renamed from: Ko */
    void mo8853Ko() {
        this.vastAd.getAdEventTracker().mo8431IK();
        super.mo8853Ko();
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1731f
    /* renamed from: Kn */
    void mo8852Kn() {
        this.vastAd.getAdEventTracker().m8433IM();
        super.mo8852Kn();
    }
}
