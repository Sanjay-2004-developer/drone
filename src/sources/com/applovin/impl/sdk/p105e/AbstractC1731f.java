package com.applovin.impl.sdk.p105e;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.C1640h;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1789t;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.p104d.C1718e;
import com.applovin.impl.sdk.p105e.C1727b;
import com.applovin.impl.sdk.p105e.C1728c;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.model.AdPayload;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.impl.sdk.e.f */
/* loaded from: classes.dex */
public abstract class AbstractC1731f extends AbstractRunnableC1729d implements C1640h.a {
    private final C1789t aBF;
    protected final C1718e aHi;
    private AppLovinAdLoadListener aTG;
    private final Collection<Character> aTH;
    private boolean aTI;
    protected ExecutorService aTJ;
    protected List<AbstractCallableC1722a> aTK;
    protected String aTL;
    protected ExecutorService aTt;
    protected final AbstractC1694e aiL;

    /* renamed from: com.applovin.impl.sdk.e.f$a */
    public interface a {
        /* renamed from: du */
        void mo8869du(String str);
    }

    AbstractC1731f(String str, AbstractC1694e abstractC1694e, C1760n c1760n, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, c1760n);
        if (abstractC1694e == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.aiL = abstractC1694e;
        this.aTG = appLovinAdLoadListener;
        this.aBF = c1760n.m9140Cc();
        this.aTH = m8844Kf();
        this.aHi = new C1718e();
        if (((Boolean) c1760n.m9165a(C1709b.aLQ)).booleanValue()) {
            this.aTL = StringUtils.isValidString(abstractC1694e.m8548GB()) ? abstractC1694e.m8548GB() : UUID.randomUUID().toString();
            this.aTt = c1760n.m9106BO().m8933f("com.applovin.sdk.caching." + this.aTL, ((Integer) c1760n.m9165a(C1709b.aLR)).intValue());
            this.aTJ = c1760n.m9106BO().m8933f("com.applovin.sdk.caching.html." + this.aTL, ((Integer) c1760n.m9165a(C1709b.aLS)).intValue());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.aiL.m8547GA()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Subscribing to timeout events...");
            }
            this.sdk.m9129CA().m8218a(this);
        }
    }

    @Override // com.applovin.impl.mediation.C1640h.a
    /* renamed from: f */
    public void mo8221f(AbstractC1561a abstractC1561a) {
        if (abstractC1561a.m7406xA().equalsIgnoreCase(this.aiL.m8548GB())) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Updating flag for timeout...");
            }
            m8849Kk();
        }
        this.sdk.m9129CA().m8219b(this);
    }

    /* renamed from: Ki */
    protected void m8847Ki() {
        this.sdk.m9129CA().m8219b(this);
        ExecutorService executorService = this.aTt;
        if (executorService != null) {
            executorService.shutdown();
            this.aTt = null;
        }
        ExecutorService executorService2 = this.aTJ;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.aTJ = null;
        }
    }

    /* renamed from: Kj */
    protected boolean m8848Kj() {
        return this.aTI;
    }

    /* renamed from: Kk */
    protected void m8849Kk() {
        this.aTI = true;
        List<AbstractCallableC1722a> list = this.aTK;
        if (list != null && !list.isEmpty()) {
            Iterator<AbstractCallableC1722a> it = this.aTK.iterator();
            while (it.hasNext()) {
                it.next().m8803be(true);
            }
        }
        ExecutorService executorService = this.aTt;
        if (executorService != null) {
            executorService.shutdown();
            this.aTt = null;
        }
        ExecutorService executorService2 = this.aTJ;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.aTJ = null;
        }
    }

    /* renamed from: K */
    protected List<Future<Boolean>> m8846K(List<AbstractCallableC1722a> list) {
        this.aTK = list;
        return this.sdk.m9106BO().m8928a(list, this.aTt);
    }

    /* renamed from: a */
    protected C1728c m8856a(String str, C1728c.a aVar) {
        return new C1728c(str, this.aiL, this.aHi, this.sdk, aVar);
    }

    /* renamed from: Kl */
    protected List<AbstractCallableC1722a> m8850Kl() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching mute images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.aiL.m8616Hv() != null) {
            arrayList.add(m8856a(this.aiL.m8616Hv().toString(), new C1728c.a() { // from class: com.applovin.impl.sdk.e.f.1
                @Override // com.applovin.impl.sdk.p105e.C1728c.a
                /* renamed from: q */
                public void mo8826q(Uri uri) {
                    AbstractC1731f.this.aiL.m8630n(uri);
                    C1820x c1820x2 = AbstractC1731f.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1731f.this.logger.m10033f(AbstractC1731f.this.tag, "Ad updated with muteImageUri = " + uri);
                    }
                }
            }));
        }
        if (this.aiL.m8617Hw() != null) {
            arrayList.add(m8856a(this.aiL.m8617Hw().toString(), new C1728c.a() { // from class: com.applovin.impl.sdk.e.f.2
                @Override // com.applovin.impl.sdk.p105e.C1728c.a
                /* renamed from: q */
                public void mo8826q(Uri uri) {
                    AbstractC1731f.this.aiL.m8631o(uri);
                    C1820x c1820x2 = AbstractC1731f.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1731f.this.logger.m10033f(AbstractC1731f.this.tag, "Ad updated with unmuteImageUri = " + uri);
                    }
                }
            }));
        }
        return arrayList;
    }

    /* renamed from: b */
    protected C1728c m8860b(String str, C1728c.a aVar) {
        return m8857a(str, this.aiL.m8593Gx(), true, aVar);
    }

    /* renamed from: a */
    protected C1728c m8857a(String str, List<String> list, boolean z, final C1728c.a aVar) {
        if (TextUtils.isEmpty(str)) {
            C1820x c1820x = this.logger;
            if (!C1820x.m10022Fn()) {
                return null;
            }
            this.logger.m10033f(this.tag, "No video to cache, skipping...");
            return null;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching video " + str + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        return new C1728c(str, this.aiL, list, z, this.aHi, this.sdk, new C1728c.a() { // from class: com.applovin.impl.sdk.e.f.3
            @Override // com.applovin.impl.sdk.p105e.C1728c.a
            /* renamed from: q */
            public void mo8826q(Uri uri) {
                if (uri != null) {
                    C1820x c1820x3 = AbstractC1731f.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1731f.this.logger.m10033f(AbstractC1731f.this.tag, "Finish caching video for ad #" + AbstractC1731f.this.aiL.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + uri);
                    }
                    aVar.mo8826q(uri);
                    return;
                }
                C1820x c1820x4 = AbstractC1731f.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1731f.this.logger.m10036i(AbstractC1731f.this.tag, "Failed to cache video");
                }
                AbstractC1731f.this.mo8852Kn();
            }
        });
    }

    /* renamed from: a */
    protected C1727b m8855a(String str, List<String> list, final a aVar) {
        return new C1727b(str, this.aiL, list, this.aHi, this.aTJ, this.sdk, new C1727b.a() { // from class: com.applovin.impl.sdk.e.f.4
            @Override // com.applovin.impl.sdk.p105e.C1727b.a
            /* renamed from: d */
            public void mo8827d(String str2, boolean z) {
                if (z) {
                    AbstractC1731f.this.mo8852Kn();
                    return;
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo8869du(str2);
                }
            }
        });
    }

    /* renamed from: Km */
    void m8851Km() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching mute images...");
        }
        Uri m8862c = m8862c(this.aiL.m8616Hv(), CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (m8862c != null) {
            this.aiL.m8630n(m8862c);
        }
        Uri m8862c2 = m8862c(this.aiL.m8617Hw(), CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        if (m8862c2 != null) {
            this.aiL.m8631o(m8862c2);
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Ad updated with muteImageFilename = " + this.aiL.m8616Hv() + ", unmuteImageFilename = " + this.aiL.m8617Hw());
        }
    }

    /* renamed from: dr */
    Uri m8864dr(String str) {
        return m8854a(str, this.aiL.m8593Gx(), true);
    }

    /* renamed from: a */
    Uri m8854a(String str, List<String> list, boolean z) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching video " + str + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        String m9588a = this.aBF.m9588a(m8835rQ(), str, this.aiL.getCachePrefix(), list, z, this.aHi);
        if (StringUtils.isValidString(m9588a)) {
            File m9586a = this.aBF.m9586a(m9588a, m8835rQ());
            if (m9586a != null) {
                Uri fromFile = Uri.fromFile(m9586a);
                if (fromFile != null) {
                    C1820x c1820x2 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f(this.tag, "Finish caching video for ad #" + this.aiL.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + m9588a);
                    }
                    return fromFile;
                }
                C1820x c1820x3 = this.logger;
                if (!C1820x.m10022Fn()) {
                    return null;
                }
                this.logger.m10036i(this.tag, "Unable to create URI from cached video file = " + m9586a);
                return null;
            }
            C1820x c1820x4 = this.logger;
            if (!C1820x.m10022Fn()) {
                return null;
            }
            this.logger.m10036i(this.tag, "Unable to cache video = " + str + "Video file was missing or null");
            return null;
        }
        C1820x c1820x5 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Failed to cache video");
        }
        mo8852Kn();
        return null;
    }

    /* renamed from: c */
    protected Uri m8862c(Uri uri, String str) {
        if (uri == null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "No " + str + " image to cache");
            }
            return null;
        }
        String uri2 = uri.toString();
        if (TextUtils.isEmpty(uri2)) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Failed to cache " + str + " image");
            }
            return null;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching " + str + " image...");
        }
        return m8865ds(uri2);
    }

    /* renamed from: ds */
    protected Uri m8865ds(String str) {
        return m8859b(str, this.aiL.m8593Gx(), true);
    }

    /* renamed from: b */
    Uri m8859b(String str, List<String> list, boolean z) {
        try {
            String m9588a = this.aBF.m9588a(m8835rQ(), str, this.aiL.getCachePrefix(), list, z, this.aHi);
            if (StringUtils.isValidString(m9588a)) {
                File m9586a = this.aBF.m9586a(m9588a, m8835rQ());
                if (m9586a != null) {
                    Uri fromFile = Uri.fromFile(m9586a);
                    if (fromFile != null) {
                        return fromFile;
                    }
                    C1820x c1820x = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "Unable to extract Uri from image file");
                    }
                } else {
                    C1820x c1820x2 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "Unable to retrieve File from cached image filename = " + m9588a);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            C1820x c1820x3 = this.logger;
            if (!C1820x.m10022Fn()) {
                return null;
            }
            this.logger.m10032c(this.tag, "Failed to cache image at url = " + str, th);
            return null;
        }
    }

    /* renamed from: c */
    String m8863c(String str, List<String> list) {
        InputStream inputStream;
        if (StringUtils.isValidString(str)) {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Nothing to cache, skipping...");
                }
                return null;
            }
            try {
                File m9586a = this.aBF.m9586a(AbstractC1812u.m9905a(parse, this.aiL.getCachePrefix(), this.sdk), m8835rQ());
                if (this.aBF.m9598g(m9586a)) {
                    return this.aBF.m9590a(m9586a);
                }
                try {
                    inputStream = this.aBF.m9587a(str, list, true, this.aHi);
                    if (inputStream != null) {
                        try {
                            this.aBF.m9592a(inputStream, m9586a);
                        } catch (Throwable th) {
                            th = th;
                            AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                            throw th;
                        }
                    }
                    AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                    return this.aBF.m9590a(m9586a);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                }
            } catch (Throwable th3) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c(this.tag, "Resource at " + str + " failed to load.", th3);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x003e, code lost:
    
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String m8858a(java.lang.String r13, java.util.List<java.lang.String> r14, com.applovin.impl.sdk.p101ad.AbstractC1694e r15) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.p105e.AbstractC1731f.m8858a(java.lang.String, java.util.List, com.applovin.impl.sdk.ad.e):java.lang.String");
    }

    /* renamed from: b */
    void m8861b(AppLovinAdBase appLovinAdBase) {
        C1717d.m8755a(this.aHi, appLovinAdBase, this.sdk);
    }

    /* renamed from: K */
    private Uri m8843K(String str, String str2) {
        String str3;
        String cachePrefix = this.aiL.getCachePrefix();
        if (((Boolean) this.sdk.m9165a(C1709b.aLY)).booleanValue()) {
            str3 = AbstractC1812u.m9905a(Uri.parse(str2), cachePrefix, this.sdk);
        } else {
            String replace = str2.replace("/", "_");
            if (StringUtils.isValidString(cachePrefix)) {
                str3 = cachePrefix + replace;
            } else {
                str3 = replace;
            }
        }
        File m9586a = this.aBF.m9586a(str3, C1760n.getApplicationContext());
        if (m9586a == null) {
            return null;
        }
        if (this.aBF.m9598g(m9586a)) {
            this.aHi.m8771bX(m9586a.length());
            return Uri.parse(AdPayload.FILE_SCHEME + m9586a.getAbsolutePath());
        }
        if (!this.aBF.m9591a(m9586a, str + str2, Arrays.asList(str), this.aHi)) {
            return null;
        }
        return Uri.parse(AdPayload.FILE_SCHEME + m9586a.getAbsolutePath());
    }

    /* renamed from: dt */
    String m8866dt(final String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C1777c mo9249Ig = C1777c.m9227D(this.sdk).mo9259cW(str).mo9260cX("GET").mo9258ad("").mo9262gE(0).mo9249Ig();
        final AtomicReference atomicReference = new AtomicReference(null);
        this.sdk.m9108BQ().m9216a(mo9249Ig, new C1776b.a(), new C1776b.d<String>() { // from class: com.applovin.impl.sdk.e.f.5
            @Override // com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo7545d(String str2, int i2) {
                atomicReference.set(str2);
            }

            @Override // com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str2, String str3) {
                C1820x c1820x = AbstractC1731f.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1731f.this.logger.m10036i(AbstractC1731f.this.tag, "Failed to load resource from '" + str + "'");
                }
            }
        });
        String str2 = (String) atomicReference.get();
        if (str2 != null) {
            this.aHi.m8770bW(str2.length());
        }
        return str2;
    }

    /* renamed from: Kn */
    void mo8852Kn() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.aTG;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            this.aTG = null;
        }
        m8849Kk();
    }

    /* renamed from: Ko */
    void mo8853Ko() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Rendered new ad:" + this.aiL);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.e.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1731f.this.m8845Kp();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kp */
    public /* synthetic */ void m8845Kp() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.aTG;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.aiL);
            this.aTG = null;
        }
    }

    /* renamed from: Kf */
    private Collection<Character> m8844Kf() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.sdk.m9165a(C1709b.aLL)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }
}
