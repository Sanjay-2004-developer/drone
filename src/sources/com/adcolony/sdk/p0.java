package com.adcolony.sdk;

import android.util.Log;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.adcolony.sdk.e0;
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
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
class p0 {

    /* renamed from: a, reason: collision with root package name */
    private AdSession f553a;

    /* renamed from: b, reason: collision with root package name */
    private AdEvents f554b;

    /* renamed from: c, reason: collision with root package name */
    private MediaEvents f555c;

    /* renamed from: e, reason: collision with root package name */
    private int f557e;

    /* renamed from: g, reason: collision with root package name */
    private boolean f559g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f560h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f561i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f562j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f563k;

    /* renamed from: l, reason: collision with root package name */
    private int f564l;

    /* renamed from: m, reason: collision with root package name */
    private int f565m;

    /* renamed from: n, reason: collision with root package name */
    private String f566n;

    /* renamed from: o, reason: collision with root package name */
    private String f567o;

    /* renamed from: d, reason: collision with root package name */
    private List<VerificationScriptResource> f556d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private String f558f = "";

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f568a;

        a(String str) {
            this.f568a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f1 b2 = c0.b();
            f1 b3 = c0.b();
            c0.b(b3, "session_type", p0.this.f557e);
            c0.a(b3, "session_id", p0.this.f558f);
            c0.a(b3, NotificationCompat.CATEGORY_EVENT, this.f568a);
            c0.a(b2, "type", "iab_hook");
            c0.a(b2, "message", b3.toString());
            new h0("CustomMessage.controller_send", 0, b2).c();
        }
    }

    class b implements AdColonyCustomMessageListener {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f571a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f572b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f573c;

            a(String str, String str2, float f2) {
                this.f571a = str;
                this.f572b = str2;
                this.f573c = f2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f571a.equals(p0.this.f567o)) {
                    p0.this.a(this.f572b, this.f573c);
                    return;
                }
                AdColonyAdView adColonyAdView = com.adcolony.sdk.a.b().c().d().get(this.f571a);
                p0 omidManager = adColonyAdView != null ? adColonyAdView.getOmidManager() : null;
                if (omidManager != null) {
                    omidManager.a(this.f572b, this.f573c);
                }
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.AdColonyCustomMessageListener
        public void onAdColonyCustomMessage(AdColonyCustomMessage adColonyCustomMessage) {
            f1 b2 = c0.b(adColonyCustomMessage.getMessage());
            String h2 = c0.h(b2, "event_type");
            float floatValue = BigDecimal.valueOf(c0.c(b2, IronSourceConstants.EVENTS_DURATION)).floatValue();
            boolean b3 = c0.b(b2, "replay");
            boolean equals = c0.h(b2, "skip_type").equals("dec");
            String h3 = c0.h(b2, "asi");
            if (h2.equals("skip") && equals) {
                p0.this.f563k = true;
                return;
            }
            if (b3 && (h2.equals("start") || h2.equals(CampaignEx.JSON_NATIVE_VIDEO_FIRST_QUARTILE) || h2.equals(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT) || h2.equals(CampaignEx.JSON_NATIVE_VIDEO_THIRD_QUARTILE) || h2.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE))) {
                return;
            }
            z0.b(new a(h3, h2, floatValue));
        }
    }

    p0(f1 f1Var, String str) {
        this.f557e = -1;
        this.f566n = "";
        this.f567o = "";
        this.f557e = a(f1Var);
        this.f562j = c0.b(f1Var, "skippable");
        this.f564l = c0.d(f1Var, "skip_offset");
        this.f565m = c0.d(f1Var, "video_duration");
        e1 a2 = c0.a(f1Var, "js_resources");
        e1 a3 = c0.a(f1Var, "verification_params");
        e1 a4 = c0.a(f1Var, "vendor_keys");
        this.f567o = str;
        for (int i2 = 0; i2 < a2.b(); i2++) {
            try {
                String b2 = c0.b(a3, i2);
                String b3 = c0.b(a4, i2);
                URL url = new URL(c0.b(a2, i2));
                this.f556d.add((b2.equals("") || b3.equals("")) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(b3, url, b2));
            } catch (MalformedURLException unused) {
                new e0.a().a("Invalid js resource url passed to Omid").a(e0.f366i);
            }
        }
        try {
            this.f566n = com.adcolony.sdk.a.b().p().a(c0.h(f1Var, "filepath"), true).toString();
        } catch (IOException unused2) {
            new e0.a().a("Error loading IAB JS Client").a(e0.f366i);
        }
    }

    private void e() {
        AdColony.addCustomMessageListener(new b(), "viewability_ad_event");
    }

    int d() {
        return this.f557e;
    }

    void f() {
        this.f560h = true;
    }

    void b() {
        AdColony.removeCustomMessageListener("viewability_ad_event");
        this.f553a.finish();
        b("end_session");
        this.f553a = null;
    }

    AdSession c() {
        return this.f553a;
    }

    private int a(f1 f1Var) {
        if (this.f557e == -1) {
            int d2 = c0.d(f1Var, "ad_unit_type");
            String h2 = c0.h(f1Var, "ad_type");
            if (d2 == 0) {
                return 0;
            }
            if (d2 == 1) {
                if (h2.equals("video")) {
                    return 0;
                }
                if (h2.equals(a.h.f11156d)) {
                    return 1;
                }
                if (h2.equals("banner_display") || h2.equals("interstitial_display")) {
                    return 2;
                }
            }
        }
        return this.f557e;
    }

    private void b(String str) {
        if (z0.a(new a(str))) {
            return;
        }
        new e0.a().a("Executing ADCOmidManager.sendIabCustomMessage failed").a(e0.f366i);
    }

    void a(c cVar) {
        VastProperties createVastPropertiesForNonSkippableMedia;
        if (this.f561i || this.f557e < 0 || this.f553a == null) {
            return;
        }
        b(cVar);
        e();
        this.f555c = this.f557e != 0 ? null : MediaEvents.createMediaEvents(this.f553a);
        try {
            this.f553a.start();
            this.f554b = AdEvents.createAdEvents(this.f553a);
            b("start_session");
            if (this.f555c != null) {
                Position position = Position.PREROLL;
                if (this.f562j) {
                    createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(this.f564l, true, position);
                } else {
                    createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, position);
                }
                this.f554b.loaded(createVastPropertiesForNonSkippableMedia);
            } else {
                this.f554b.loaded();
            }
            this.f561i = true;
        } catch (NullPointerException e2) {
            this.f553a.error(ErrorType.GENERIC, "Exception occurred on AdSession.start: " + Log.getStackTraceString(e2));
            b();
            new e0.a().a("Exception in ADCOmidManager on AdSession.start: ").a(Log.getStackTraceString(e2)).a(" Ad with adSessionId: " + this.f567o + ".").a(e0.f366i);
        }
    }

    private void b(c cVar) {
        b("register_ad_view");
        b1 b1Var = com.adcolony.sdk.a.b().B().get(Integer.valueOf(cVar.k()));
        if (b1Var == null && !cVar.n().isEmpty()) {
            b1Var = cVar.n().entrySet().iterator().next().getValue();
        }
        AdSession adSession = this.f553a;
        if (adSession != null && b1Var != null) {
            adSession.registerAdView(b1Var);
            if (b1Var instanceof l0) {
                ((l0) b1Var).p();
                return;
            }
            return;
        }
        if (adSession != null) {
            adSession.registerAdView(cVar);
            cVar.a(this.f553a);
            b("register_obstructions");
        }
    }

    void a() throws IllegalArgumentException {
        a((WebView) null);
    }

    void a(WebView webView) throws IllegalArgumentException {
        String str;
        List<VerificationScriptResource> list;
        if (this.f557e < 0 || (str = this.f566n) == null || str.equals("") || (list = this.f556d) == null) {
            return;
        }
        if (!list.isEmpty() || d() == 2) {
            k b2 = com.adcolony.sdk.a.b();
            Owner owner = Owner.NATIVE;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            int d2 = d();
            if (d2 == 0) {
                AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.VIDEO, impressionType, owner, owner, false), AdSessionContext.createNativeAdSessionContext(b2.t(), this.f566n, this.f556d, null, null));
                this.f553a = createAdSession;
                this.f558f = createAdSession.getAdSessionId();
                b("inject_javascript");
                return;
            }
            if (d2 == 1) {
                AdSession createAdSession2 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, impressionType, owner, null, false), AdSessionContext.createNativeAdSessionContext(b2.t(), this.f566n, this.f556d, null, null));
                this.f553a = createAdSession2;
                this.f558f = createAdSession2.getAdSessionId();
                b("inject_javascript");
                return;
            }
            if (d2 != 2) {
                return;
            }
            AdSession createAdSession3 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, impressionType, owner, null, false), AdSessionContext.createHtmlAdSessionContext(b2.t(), webView, "", null));
            this.f553a = createAdSession3;
            this.f558f = createAdSession3.getAdSessionId();
        }
    }

    void a(String str) {
        a(str, 0.0f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    void a(String str, float f2) {
        if (!com.adcolony.sdk.a.c() || this.f553a == null) {
            return;
        }
        if (this.f555c != null || str.equals("start") || str.equals("skip") || str.equals("continue") || str.equals("cancel")) {
            try {
                switch (str) {
                    case "start":
                        this.f554b.impressionOccurred();
                        MediaEvents mediaEvents = this.f555c;
                        if (mediaEvents != null) {
                            if (f2 <= 0.0f) {
                                f2 = this.f565m;
                            }
                            mediaEvents.start(f2, 1.0f);
                        }
                        b(str);
                        break;
                    case "first_quartile":
                        this.f555c.firstQuartile();
                        b(str);
                        break;
                    case "midpoint":
                        this.f555c.midpoint();
                        b(str);
                        break;
                    case "third_quartile":
                        this.f555c.thirdQuartile();
                        b(str);
                        break;
                    case "complete":
                        this.f563k = true;
                        this.f555c.complete();
                        b(str);
                        break;
                    case "continue":
                        b(str);
                        b();
                        break;
                    case "skip":
                    case "cancel":
                        MediaEvents mediaEvents2 = this.f555c;
                        if (mediaEvents2 != null) {
                            mediaEvents2.skipped();
                        }
                        b(str);
                        b();
                        break;
                    case "sound_mute":
                        this.f555c.volumeChange(0.0f);
                        b(str);
                        break;
                    case "sound_unmute":
                        this.f555c.volumeChange(1.0f);
                        b(str);
                        break;
                    case "pause":
                        if (!this.f559g && !this.f560h && !this.f563k) {
                            this.f555c.pause();
                            b(str);
                            this.f559g = true;
                            this.f560h = false;
                            break;
                        }
                        break;
                    case "resume":
                        if (this.f559g && !this.f563k) {
                            this.f555c.resume();
                            b(str);
                            this.f559g = false;
                            break;
                        }
                        break;
                    case "buffer_start":
                        this.f555c.bufferStart();
                        b(str);
                        break;
                    case "buffer_end":
                        this.f555c.bufferFinish();
                        b(str);
                        break;
                    case "in_video_engagement":
                    case "html5_interaction":
                        this.f555c.adUserInteraction(InteractionType.CLICK);
                        b(str);
                        if (this.f560h && !this.f559g && !this.f563k) {
                            this.f555c.pause();
                            b(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
                            this.f559g = true;
                            this.f560h = false;
                            break;
                        }
                        break;
                }
            } catch (IllegalArgumentException | IllegalStateException e2) {
                new e0.a().a("Recording IAB event for ").a(str).a(" caused " + e2.getClass()).a(e0.f364g);
            }
        }
    }
}
