package com.adcolony.sdk;

import android.util.Log;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.adcolony.sdk.C0666e0;
import com.iab.omid.library.adcolony.adsession.AdEvents;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.AdSessionConfiguration;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.CreativeType;
import com.iab.omid.library.adcolony.adsession.ErrorType;
import com.iab.omid.library.adcolony.adsession.ImpressionType;
import com.iab.omid.library.adcolony.adsession.Owner;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.adsession.media.InteractionType;
import com.iab.omid.library.adcolony.adsession.media.MediaEvents;
import com.iab.omid.library.adcolony.adsession.media.Position;
import com.iab.omid.library.adcolony.adsession.media.VastProperties;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.adcolony.sdk.p0 */
/* loaded from: classes.dex */
class C0691p0 {

    /* renamed from: a */
    private AdSession f696a;

    /* renamed from: b */
    private AdEvents f697b;

    /* renamed from: c */
    private MediaEvents f698c;

    /* renamed from: e */
    private int f700e;

    /* renamed from: g */
    private boolean f702g;

    /* renamed from: h */
    private boolean f703h;

    /* renamed from: i */
    private boolean f704i;

    /* renamed from: j */
    private boolean f705j;

    /* renamed from: k */
    private boolean f706k;

    /* renamed from: l */
    private int f707l;

    /* renamed from: m */
    private int f708m;

    /* renamed from: n */
    private String f709n;

    /* renamed from: o */
    private String f710o;

    /* renamed from: d */
    private List<VerificationScriptResource> f699d = new ArrayList();

    /* renamed from: f */
    private String f701f = "";

    /* renamed from: com.adcolony.sdk.p0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f711a;

        a(String str) {
            this.f711a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0670f1 m323b = C0660c0.m323b();
            C0670f1 m323b2 = C0660c0.m323b();
            C0660c0.m327b(m323b2, "session_type", C0691p0.this.f700e);
            C0660c0.m320a(m323b2, "session_id", C0691p0.this.f701f);
            C0660c0.m320a(m323b2, NotificationCompat.CATEGORY_EVENT, this.f711a);
            C0660c0.m320a(m323b, "type", "iab_hook");
            C0660c0.m320a(m323b, "message", m323b2.toString());
            new C0675h0("CustomMessage.controller_send", 0, m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.p0$b */
    class b implements AdColonyCustomMessageListener {

        /* renamed from: com.adcolony.sdk.p0$b$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f714a;

            /* renamed from: b */
            final /* synthetic */ String f715b;

            /* renamed from: c */
            final /* synthetic */ float f716c;

            a(String str, String str2, float f2) {
                this.f714a = str;
                this.f715b = str2;
                this.f716c = f2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f714a.equals(C0691p0.this.f710o)) {
                    C0691p0.this.m791a(this.f715b, this.f716c);
                    return;
                }
                AdColonyAdView adColonyAdView = C0653a.m159b().m647c().m409d().get(this.f714a);
                C0691p0 omidManager = adColonyAdView != null ? adColonyAdView.getOmidManager() : null;
                if (omidManager != null) {
                    omidManager.m791a(this.f715b, this.f716c);
                }
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.AdColonyCustomMessageListener
        public void onAdColonyCustomMessage(AdColonyCustomMessage adColonyCustomMessage) {
            C0670f1 m324b = C0660c0.m324b(adColonyCustomMessage.getMessage());
            String m337h = C0660c0.m337h(m324b, "event_type");
            float floatValue = BigDecimal.valueOf(C0660c0.m331c(m324b, IronSourceConstants.EVENTS_DURATION)).floatValue();
            boolean m326b = C0660c0.m326b(m324b, "replay");
            boolean equals = C0660c0.m337h(m324b, "skip_type").equals("dec");
            String m337h2 = C0660c0.m337h(m324b, "asi");
            if (m337h.equals("skip") && equals) {
                C0691p0.this.f706k = true;
                return;
            }
            if (m326b && (m337h.equals("start") || m337h.equals(CampaignEx.JSON_NATIVE_VIDEO_FIRST_QUARTILE) || m337h.equals(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT) || m337h.equals(CampaignEx.JSON_NATIVE_VIDEO_THIRD_QUARTILE) || m337h.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE))) {
                return;
            }
            C0711z0.m1071b(new a(m337h2, m337h, floatValue));
        }
    }

    C0691p0(C0670f1 c0670f1, String str) {
        this.f700e = -1;
        this.f709n = "";
        this.f710o = "";
        this.f700e = m779a(c0670f1);
        this.f705j = C0660c0.m326b(c0670f1, "skippable");
        this.f707l = C0660c0.m333d(c0670f1, "skip_offset");
        this.f708m = C0660c0.m333d(c0670f1, "video_duration");
        C0667e1 m310a = C0660c0.m310a(c0670f1, "js_resources");
        C0667e1 m310a2 = C0660c0.m310a(c0670f1, "verification_params");
        C0667e1 m310a3 = C0660c0.m310a(c0670f1, "vendor_keys");
        this.f710o = str;
        for (int i2 = 0; i2 < m310a.m433b(); i2++) {
            try {
                String m325b = C0660c0.m325b(m310a2, i2);
                String m325b2 = C0660c0.m325b(m310a3, i2);
                URL url = new URL(C0660c0.m325b(m310a, i2));
                this.f699d.add((m325b.equals("") || m325b2.equals("")) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(m325b2, url, m325b));
            } catch (MalformedURLException unused) {
                new C0666e0.a().m427a("Invalid js resource url passed to Omid").m428a(C0666e0.f464i);
            }
        }
        try {
            this.f709n = C0653a.m159b().m665p().m988a(C0660c0.m337h(c0670f1, "filepath"), true).toString();
        } catch (IOException unused2) {
            new C0666e0.a().m427a("Error loading IAB JS Client").m428a(C0666e0.f464i);
        }
    }

    /* renamed from: e */
    private void m786e() {
        AdColony.addCustomMessageListener(new b(), "viewability_ad_event");
    }

    /* renamed from: d */
    int m794d() {
        return this.f700e;
    }

    /* renamed from: f */
    void m795f() {
        this.f703h = true;
    }

    /* renamed from: b */
    void m792b() {
        AdColony.removeCustomMessageListener("viewability_ad_event");
        this.f696a.finish();
        m784b("end_session");
        this.f696a = null;
    }

    /* renamed from: c */
    AdSession m793c() {
        return this.f696a;
    }

    /* renamed from: a */
    private int m779a(C0670f1 c0670f1) {
        if (this.f700e == -1) {
            int m333d = C0660c0.m333d(c0670f1, "ad_unit_type");
            String m337h = C0660c0.m337h(c0670f1, "ad_type");
            if (m333d == 0) {
                return 0;
            }
            if (m333d == 1) {
                if (m337h.equals("video")) {
                    return 0;
                }
                if (m337h.equals(C7198a.h.f17589d)) {
                    return 1;
                }
                if (m337h.equals("banner_display") || m337h.equals("interstitial_display")) {
                    return 2;
                }
            }
        }
        return this.f700e;
    }

    /* renamed from: b */
    private void m784b(String str) {
        if (C0711z0.m1055a(new a(str))) {
            return;
        }
        new C0666e0.a().m427a("Executing ADCOmidManager.sendIabCustomMessage failed").m428a(C0666e0.f464i);
    }

    /* renamed from: a */
    void m789a(C0659c c0659c) {
        VastProperties createVastPropertiesForNonSkippableMedia;
        if (this.f704i || this.f700e < 0 || this.f696a == null) {
            return;
        }
        m783b(c0659c);
        m786e();
        this.f698c = this.f700e != 0 ? null : MediaEvents.createMediaEvents(this.f696a);
        try {
            this.f696a.start();
            this.f697b = AdEvents.createAdEvents(this.f696a);
            m784b("start_session");
            if (this.f698c != null) {
                Position position = Position.PREROLL;
                if (this.f705j) {
                    createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(this.f707l, true, position);
                } else {
                    createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, position);
                }
                this.f697b.loaded(createVastPropertiesForNonSkippableMedia);
            } else {
                this.f697b.loaded();
            }
            this.f704i = true;
        } catch (NullPointerException e2) {
            this.f696a.error(ErrorType.GENERIC, "Exception occurred on AdSession.start: " + Log.getStackTraceString(e2));
            m792b();
            new C0666e0.a().m427a("Exception in ADCOmidManager on AdSession.start: ").m427a(Log.getStackTraceString(e2)).m427a(" Ad with adSessionId: " + this.f710o + ".").m428a(C0666e0.f464i);
        }
    }

    /* renamed from: b */
    private void m783b(C0659c c0659c) {
        m784b("register_ad_view");
        C0658b1 c0658b1 = C0653a.m159b().m622B().get(Integer.valueOf(c0659c.m300k()));
        if (c0658b1 == null && !c0659c.m303n().isEmpty()) {
            c0658b1 = c0659c.m303n().entrySet().iterator().next().getValue();
        }
        AdSession adSession = this.f696a;
        if (adSession != null && c0658b1 != null) {
            adSession.registerAdView(c0658b1);
            if (c0658b1 instanceof C0683l0) {
                ((C0683l0) c0658b1).m687p();
                return;
            }
            return;
        }
        if (adSession != null) {
            adSession.registerAdView(c0659c);
            c0659c.m276a(this.f696a);
            m784b("register_obstructions");
        }
    }

    /* renamed from: a */
    void m787a() throws IllegalArgumentException {
        m788a((WebView) null);
    }

    /* renamed from: a */
    void m788a(WebView webView) throws IllegalArgumentException {
        String str;
        List<VerificationScriptResource> list;
        if (this.f700e < 0 || (str = this.f709n) == null || str.equals("") || (list = this.f699d) == null) {
            return;
        }
        if (!list.isEmpty() || m794d() == 2) {
            C0680k m159b = C0653a.m159b();
            Owner owner = Owner.NATIVE;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            int m794d = m794d();
            if (m794d == 0) {
                AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.VIDEO, impressionType, owner, owner, false), AdSessionContext.createNativeAdSessionContext(m159b.m669t(), this.f709n, this.f699d, null, null));
                this.f696a = createAdSession;
                this.f701f = createAdSession.getAdSessionId();
                m784b("inject_javascript");
                return;
            }
            if (m794d == 1) {
                AdSession createAdSession2 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, impressionType, owner, null, false), AdSessionContext.createNativeAdSessionContext(m159b.m669t(), this.f709n, this.f699d, null, null));
                this.f696a = createAdSession2;
                this.f701f = createAdSession2.getAdSessionId();
                m784b("inject_javascript");
                return;
            }
            if (m794d != 2) {
                return;
            }
            AdSession createAdSession3 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, impressionType, owner, null, false), AdSessionContext.createHtmlAdSessionContext(m159b.m669t(), webView, "", null));
            this.f696a = createAdSession3;
            this.f701f = createAdSession3.getAdSessionId();
        }
    }

    /* renamed from: a */
    void m790a(String str) {
        m791a(str, 0.0f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    void m791a(String str, float f2) {
        if (!C0653a.m161c() || this.f696a == null) {
            return;
        }
        if (this.f698c != null || str.equals("start") || str.equals("skip") || str.equals("continue") || str.equals("cancel")) {
            try {
                switch (str) {
                    case "start":
                        this.f697b.impressionOccurred();
                        MediaEvents mediaEvents = this.f698c;
                        if (mediaEvents != null) {
                            if (f2 <= 0.0f) {
                                f2 = this.f708m;
                            }
                            mediaEvents.start(f2, 1.0f);
                        }
                        m784b(str);
                        break;
                    case "first_quartile":
                        this.f698c.firstQuartile();
                        m784b(str);
                        break;
                    case "midpoint":
                        this.f698c.midpoint();
                        m784b(str);
                        break;
                    case "third_quartile":
                        this.f698c.thirdQuartile();
                        m784b(str);
                        break;
                    case "complete":
                        this.f706k = true;
                        this.f698c.complete();
                        m784b(str);
                        break;
                    case "continue":
                        m784b(str);
                        m792b();
                        break;
                    case "skip":
                    case "cancel":
                        MediaEvents mediaEvents2 = this.f698c;
                        if (mediaEvents2 != null) {
                            mediaEvents2.skipped();
                        }
                        m784b(str);
                        m792b();
                        break;
                    case "sound_mute":
                        this.f698c.volumeChange(0.0f);
                        m784b(str);
                        break;
                    case "sound_unmute":
                        this.f698c.volumeChange(1.0f);
                        m784b(str);
                        break;
                    case "pause":
                        if (!this.f702g && !this.f703h && !this.f706k) {
                            this.f698c.pause();
                            m784b(str);
                            this.f702g = true;
                            this.f703h = false;
                            break;
                        }
                        break;
                    case "resume":
                        if (this.f702g && !this.f706k) {
                            this.f698c.resume();
                            m784b(str);
                            this.f702g = false;
                            break;
                        }
                        break;
                    case "buffer_start":
                        this.f698c.bufferStart();
                        m784b(str);
                        break;
                    case "buffer_end":
                        this.f698c.bufferFinish();
                        m784b(str);
                        break;
                    case "in_video_engagement":
                    case "html5_interaction":
                        this.f698c.adUserInteraction(InteractionType.CLICK);
                        m784b(str);
                        if (this.f703h && !this.f702g && !this.f706k) {
                            this.f698c.pause();
                            m784b(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
                            this.f702g = true;
                            this.f703h = false;
                            break;
                        }
                        break;
                }
            } catch (IllegalArgumentException | IllegalStateException e2) {
                new C0666e0.a().m427a("Recording IAB event for ").m427a(str).m427a(" caused " + e2.getClass()).m428a(C0666e0.f462g);
            }
        }
    }
}
