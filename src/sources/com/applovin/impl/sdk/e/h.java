package com.applovin.impl.sdk.e;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.b.a;
import com.applovin.impl.b.i;
import com.applovin.impl.sdk.e.c;
import com.applovin.impl.sdk.e.f;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
class h extends f {
    private final com.applovin.impl.b.a vastAd;

    public h(com.applovin.impl.b.a aVar, com.applovin.impl.sdk.n nVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", aVar, nVar, appLovinAdLoadListener);
        this.vastAd = aVar;
    }

    @Override // com.applovin.impl.sdk.e.f, java.lang.Runnable
    public void run() {
        super.run();
        boolean FF = this.vastAd.FF();
        com.applovin.impl.sdk.x xVar = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            com.applovin.impl.sdk.x xVar2 = this.logger;
            String str = this.tag;
            StringBuilder sb = new StringBuilder("Begin caching for VAST ");
            sb.append(FF ? "streaming " : "");
            sb.append("ad #");
            sb.append(this.aiL.getAdIdNumber());
            sb.append(APSSharedUtil.TRUNCATE_SEPARATOR);
            xVar2.f(str, sb.toString());
        }
        if (FF) {
            if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aLQ)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(Kl());
                arrayList.addAll(Ky());
                K(arrayList);
                if (this.vastAd.LR()) {
                    Ko();
                    ArrayList arrayList2 = new ArrayList();
                    a Kz = Kz();
                    if (Kz != null) {
                        arrayList2.add(Kz);
                    }
                    b KB = KB();
                    if (KB != null) {
                        arrayList2.add(KB);
                    }
                    c KA = KA();
                    if (KA != null) {
                        arrayList2.add(KA);
                    }
                    K(arrayList2);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    if (this.vastAd.LQ() == a.b.COMPANION_AD) {
                        a Kz2 = Kz();
                        if (Kz2 != null) {
                            arrayList3.add(Kz2);
                        }
                        b KB2 = KB();
                        if (KB2 != null) {
                            arrayList3.add(KB2);
                        }
                        K(arrayList3);
                        Ko();
                        c KA2 = KA();
                        if (KA2 != null) {
                            arrayList4.add(KA2);
                        }
                        K(arrayList4);
                    } else {
                        c KA3 = KA();
                        if (KA3 != null) {
                            arrayList3.add(KA3);
                        }
                        K(arrayList3);
                        Ko();
                        a Kz3 = Kz();
                        if (Kz3 != null) {
                            arrayList4.add(Kz3);
                        }
                        b KB3 = KB();
                        if (KB3 != null) {
                            arrayList4.add(KB3);
                        }
                        K(arrayList4);
                    }
                }
            } else {
                Km();
                Kx();
                if (this.vastAd.LR()) {
                    Ko();
                }
                if (this.vastAd.LQ() == a.b.COMPANION_AD) {
                    Ku();
                    Kw();
                } else {
                    Kv();
                }
                if (!this.vastAd.LR()) {
                    Ko();
                }
                if (this.vastAd.LQ() == a.b.COMPANION_AD) {
                    Kv();
                } else {
                    Ku();
                    Kw();
                }
            }
        } else if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aLQ)).booleanValue()) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(Ky());
            arrayList5.addAll(Kl());
            a Kz4 = Kz();
            if (Kz4 != null) {
                arrayList5.add(Kz4);
            }
            c KA4 = KA();
            if (KA4 != null) {
                arrayList5.add(KA4);
            }
            b KB4 = KB();
            if (KB4 != null) {
                arrayList5.add(KB4);
            }
            K(arrayList5);
            Ko();
        } else {
            Km();
            Kx();
            Ku();
            Kv();
            Kw();
            Ko();
        }
        com.applovin.impl.sdk.x xVar3 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Finished caching VAST ad #" + this.vastAd.getAdIdNumber());
        }
        long currentTimeMillis = System.currentTimeMillis() - this.vastAd.getCreatedAtMillis();
        com.applovin.impl.sdk.d.d.a(this.vastAd, this.sdk);
        com.applovin.impl.sdk.d.d.a(currentTimeMillis, this.vastAd, this.sdk);
        b(this.vastAd);
        this.vastAd.FH();
        Ki();
    }

    private void Ku() {
        if (Kj()) {
            return;
        }
        if (this.vastAd.Md()) {
            com.applovin.impl.b.d LX = this.vastAd.LX();
            if (LX != null) {
                com.applovin.impl.b.i Mo = LX.Mo();
                if (Mo != null) {
                    Uri MB = Mo.MB();
                    String uri = MB != null ? MB.toString() : "";
                    String MC = Mo.MC();
                    if (URLUtil.isValidUrl(uri) || StringUtils.isValidString(MC)) {
                        if (Mo.MA() == i.a.STATIC) {
                            com.applovin.impl.sdk.x xVar = this.logger;
                            if (com.applovin.impl.sdk.x.Fn()) {
                                this.logger.f(this.tag, "Caching static companion ad at " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                            }
                            Uri b2 = b(uri, Collections.emptyList(), false);
                            if (b2 != null) {
                                Mo.u(b2);
                                this.vastAd.aN(true);
                                return;
                            } else {
                                com.applovin.impl.sdk.x xVar2 = this.logger;
                                if (com.applovin.impl.sdk.x.Fn()) {
                                    this.logger.i(this.tag, "Failed to cache static companion ad");
                                    return;
                                }
                                return;
                            }
                        }
                        if (Mo.MA() == i.a.HTML) {
                            if (StringUtils.isValidString(uri)) {
                                com.applovin.impl.sdk.x xVar3 = this.logger;
                                if (com.applovin.impl.sdk.x.Fn()) {
                                    this.logger.f(this.tag, "Begin caching HTML companion ad. Fetching from " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                                }
                                String dt = dt(uri);
                                if (StringUtils.isValidString(dt)) {
                                    com.applovin.impl.sdk.x xVar4 = this.logger;
                                    if (com.applovin.impl.sdk.x.Fn()) {
                                        this.logger.f(this.tag, "HTML fetched. Caching HTML now...");
                                    }
                                    Mo.dR(a(dt, Collections.emptyList(), this.vastAd));
                                    this.vastAd.aN(true);
                                    return;
                                }
                                com.applovin.impl.sdk.x xVar5 = this.logger;
                                if (com.applovin.impl.sdk.x.Fn()) {
                                    this.logger.i(this.tag, "Unable to load companion ad resources from " + uri);
                                    return;
                                }
                                return;
                            }
                            com.applovin.impl.sdk.x xVar6 = this.logger;
                            if (com.applovin.impl.sdk.x.Fn()) {
                                this.logger.f(this.tag, "Caching provided HTML for companion ad. No fetch required. HTML: " + MC);
                            }
                            if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aPJ)).booleanValue()) {
                                MC = dv(MC);
                            }
                            Mo.dR(a(MC, Collections.emptyList(), this.vastAd));
                            this.vastAd.aN(true);
                            return;
                        }
                        if (Mo.MA() == i.a.IFRAME) {
                            com.applovin.impl.sdk.x xVar7 = this.logger;
                            if (com.applovin.impl.sdk.x.Fn()) {
                                this.logger.f(this.tag, "Skip caching of iFrame resource...");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    com.applovin.impl.sdk.x xVar8 = this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        this.logger.h(this.tag, "Companion ad does not have any resources attached. Skipping...");
                        return;
                    }
                    return;
                }
                com.applovin.impl.sdk.x xVar9 = this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    this.logger.i(this.tag, "Failed to retrieve non-video resources from companion ad. Skipping...");
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.x xVar10 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "No companion ad provided. Skipping...");
                return;
            }
            return;
        }
        com.applovin.impl.sdk.x xVar11 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Companion ad caching disabled. Skipping...");
        }
    }

    private void Kv() {
        com.applovin.impl.b.o LV;
        Uri FI;
        if (Kj()) {
            return;
        }
        if (this.vastAd.Me()) {
            if (this.vastAd.LU() == null || (LV = this.vastAd.LV()) == null || (FI = LV.FI()) == null) {
                return;
            }
            Uri a2 = a(FI.toString(), Collections.emptyList(), false);
            if (a2 != null) {
                com.applovin.impl.sdk.x xVar = this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    this.logger.f(this.tag, "Video file successfully cached into: " + a2);
                }
                LV.j(a2);
                return;
            }
            com.applovin.impl.sdk.x xVar2 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.i(this.tag, "Failed to cache video file: " + LV);
                return;
            }
            return;
        }
        com.applovin.impl.sdk.x xVar3 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Video caching disabled. Skipping...");
        }
    }

    private void Kw() {
        String Mb;
        if (Kj()) {
            return;
        }
        if (this.vastAd.Mc() != null) {
            com.applovin.impl.sdk.x xVar = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "Begin caching HTML template. Fetching from " + this.vastAd.Mc() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            Mb = c(this.vastAd.Mc().toString(), this.vastAd.Gx());
        } else {
            Mb = this.vastAd.Mb();
        }
        if (StringUtils.isValidString(Mb)) {
            String a2 = a(Mb, this.vastAd.Gx(), this.aiL);
            if (this.vastAd.shouldInjectOpenMeasurementScriptDuringCaching() && this.vastAd.isOpenMeasurementEnabled()) {
                a2 = this.sdk.Cp().dl(a2);
            }
            this.vastAd.dO(a2);
            com.applovin.impl.sdk.x xVar2 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "Finish caching HTML template " + this.vastAd.Mb() + " for ad #" + this.vastAd.getAdIdNumber());
                return;
            }
            return;
        }
        com.applovin.impl.sdk.x xVar3 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Unable to load HTML template");
        }
    }

    private void Kx() {
        com.applovin.impl.sdk.x xVar = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Caching play & pause images...");
        }
        Uri c2 = c(this.aiL.Ht(), "play");
        if (c2 != null) {
            this.aiL.l(c2);
        }
        Uri c3 = c(this.aiL.Hu(), CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        if (c3 != null) {
            this.aiL.m(c3);
        }
        com.applovin.impl.sdk.x xVar2 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Ad updated with playImageFilename = " + this.aiL.Ht() + ", pauseImageFilename = " + this.aiL.Hu());
        }
    }

    private String dv(String str) {
        String str2 = str;
        for (String str3 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.sdk.a(com.applovin.impl.sdk.c.b.aPK)), 1)) {
            if (!TextUtils.isEmpty(str3)) {
                if (this.aiL.shouldCancelHtmlCachingIfShown() && this.aiL.hasShown()) {
                    com.applovin.impl.sdk.x xVar = this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        this.logger.f(this.tag, "Cancelling HTML JavaScript caching due to ad being shown already");
                    }
                    this.aHi.JS();
                    return str;
                }
                Uri b2 = b(str3, Collections.emptyList(), false);
                if (b2 != null) {
                    str2 = str2.replace(str3, b2.toString());
                    this.aiL.k(b2);
                    this.aHi.JT();
                } else {
                    com.applovin.impl.sdk.x xVar2 = this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        this.logger.i(this.tag, "Failed to cache JavaScript resource: " + str3);
                    }
                    this.aHi.JU();
                }
            }
        }
        return str2;
    }

    protected List<c> Ky() {
        com.applovin.impl.sdk.x xVar = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Caching play & pause images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.aiL.Ht() != null) {
            arrayList.add(a(this.aiL.Ht().toString(), new c.a() { // from class: com.applovin.impl.sdk.e.h.1
                @Override // com.applovin.impl.sdk.e.c.a
                public void q(Uri uri) {
                    h.this.aiL.l(uri);
                    com.applovin.impl.sdk.x xVar2 = h.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        h.this.logger.f(h.this.tag, "Ad updated with playImageUri = " + uri);
                    }
                }
            }));
        }
        if (this.aiL.Hu() != null) {
            arrayList.add(a(this.aiL.Hu().toString(), new c.a() { // from class: com.applovin.impl.sdk.e.h.2
                @Override // com.applovin.impl.sdk.e.c.a
                public void q(Uri uri) {
                    h.this.aiL.m(uri);
                    com.applovin.impl.sdk.x xVar2 = h.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        h.this.logger.f(h.this.tag, "Ad updated with pauseImageUri = " + uri);
                    }
                }
            }));
        }
        return arrayList;
    }

    private a Kz() {
        if (!this.vastAd.Md()) {
            com.applovin.impl.sdk.x xVar = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "Companion ad caching disabled. Skipping...");
            }
            return null;
        }
        com.applovin.impl.b.d LX = this.vastAd.LX();
        if (LX == null) {
            com.applovin.impl.sdk.x xVar2 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "No companion ad provided. Skipping...");
            }
            return null;
        }
        final com.applovin.impl.b.i Mo = LX.Mo();
        if (Mo == null) {
            com.applovin.impl.sdk.x xVar3 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.i(this.tag, "Failed to retrieve non-video resources from companion ad. Skipping...");
            }
            return null;
        }
        Uri MB = Mo.MB();
        String uri = MB != null ? MB.toString() : "";
        String MC = Mo.MC();
        if (URLUtil.isValidUrl(uri) || StringUtils.isValidString(MC)) {
            if (Mo.MA() == i.a.STATIC) {
                com.applovin.impl.sdk.x xVar4 = this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    this.logger.f(this.tag, "Caching static companion ad at " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                }
                return new c(uri, this.vastAd, Collections.emptyList(), false, this.aHi, this.sdk, new c.a() { // from class: com.applovin.impl.sdk.e.h.3
                    @Override // com.applovin.impl.sdk.e.c.a
                    public void q(Uri uri2) {
                        if (uri2 != null) {
                            Mo.u(uri2);
                            h.this.vastAd.aN(true);
                        } else {
                            com.applovin.impl.sdk.x xVar5 = h.this.logger;
                            if (com.applovin.impl.sdk.x.Fn()) {
                                h.this.logger.i(h.this.tag, "Failed to cache static companion ad");
                            }
                        }
                    }
                });
            }
            if (Mo.MA() == i.a.HTML) {
                if (StringUtils.isValidString(uri)) {
                    com.applovin.impl.sdk.x xVar5 = this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        this.logger.f(this.tag, "Begin caching HTML companion ad. Fetching from " + uri + APSSharedUtil.TRUNCATE_SEPARATOR);
                    }
                    String dt = dt(uri);
                    if (StringUtils.isValidString(dt)) {
                        com.applovin.impl.sdk.x xVar6 = this.logger;
                        if (com.applovin.impl.sdk.x.Fn()) {
                            this.logger.f(this.tag, "HTML fetched. Caching HTML now...");
                        }
                        return a(dt, Collections.emptyList(), new f.a() { // from class: com.applovin.impl.sdk.e.h.4
                            @Override // com.applovin.impl.sdk.e.f.a
                            public void du(String str) {
                                Mo.dR(str);
                                h.this.vastAd.aN(true);
                            }
                        });
                    }
                    com.applovin.impl.sdk.x xVar7 = this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        this.logger.i(this.tag, "Unable to load companion ad resources from " + uri);
                    }
                } else {
                    com.applovin.impl.sdk.x xVar8 = this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        this.logger.f(this.tag, "Caching provided HTML for companion ad. No fetch required. HTML: " + MC);
                    }
                    return a(MC, Collections.emptyList(), new f.a() { // from class: com.applovin.impl.sdk.e.h.5
                        @Override // com.applovin.impl.sdk.e.f.a
                        public void du(String str) {
                            Mo.dR(str);
                            h.this.vastAd.aN(true);
                        }
                    });
                }
            } else if (Mo.MA() == i.a.IFRAME) {
                com.applovin.impl.sdk.x xVar9 = this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    this.logger.f(this.tag, "Skip caching of iFrame resource...");
                }
            }
        } else {
            com.applovin.impl.sdk.x xVar10 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.h(this.tag, "Companion ad does not have any resources attached. Skipping...");
            }
        }
        return null;
    }

    protected c KA() {
        final com.applovin.impl.b.o LV;
        Uri FI;
        if (!this.vastAd.Me()) {
            com.applovin.impl.sdk.x xVar = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "Video caching disabled. Skipping...");
            }
            return null;
        }
        if (this.vastAd.LU() == null || (LV = this.vastAd.LV()) == null || (FI = LV.FI()) == null) {
            return null;
        }
        com.applovin.impl.sdk.x xVar2 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Caching video file " + LV + " creative...");
        }
        return a(FI.toString(), Collections.emptyList(), false, new c.a() { // from class: com.applovin.impl.sdk.e.h.6
            @Override // com.applovin.impl.sdk.e.c.a
            public void q(Uri uri) {
                if (uri != null) {
                    com.applovin.impl.sdk.x xVar3 = h.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        h.this.logger.f(h.this.tag, "Video file successfully cached into: " + uri);
                    }
                    LV.j(uri);
                    return;
                }
                com.applovin.impl.sdk.x xVar4 = h.this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    h.this.logger.i(h.this.tag, "Failed to cache video file: " + LV);
                }
            }
        });
    }

    protected b KB() {
        if (TextUtils.isEmpty(this.vastAd.Mb())) {
            com.applovin.impl.sdk.x xVar = this.logger;
            if (!com.applovin.impl.sdk.x.Fn()) {
                return null;
            }
            this.logger.f(this.tag, "Unable to load HTML template");
            return null;
        }
        return a(this.vastAd.Mb(), this.vastAd.Gx(), new f.a() { // from class: com.applovin.impl.sdk.e.h.7
            @Override // com.applovin.impl.sdk.e.f.a
            public void du(String str) {
                if (h.this.vastAd.shouldInjectOpenMeasurementScriptDuringCaching() && h.this.vastAd.isOpenMeasurementEnabled()) {
                    str = h.this.sdk.Cp().dl(str);
                }
                h.this.vastAd.dO(str);
                com.applovin.impl.sdk.x xVar2 = h.this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    h.this.logger.f(h.this.tag, "Finish caching HTML template " + h.this.vastAd.Mb() + " for ad #" + h.this.vastAd.getAdIdNumber());
                }
            }
        });
    }

    @Override // com.applovin.impl.sdk.e.f
    void Ko() {
        this.vastAd.getAdEventTracker().IK();
        super.Ko();
    }

    @Override // com.applovin.impl.sdk.e.f
    void Kn() {
        this.vastAd.getAdEventTracker().IM();
        super.Kn();
    }
}
