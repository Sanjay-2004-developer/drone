package com.applovin.impl.sdk.p101ad;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.applovin.impl.adview.AbstractC1504j;
import com.applovin.impl.adview.C1515u;
import com.applovin.impl.adview.C1519y;
import com.applovin.impl.sdk.C1700af;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.AbstractC1680b;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1714a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.ad.e */
/* loaded from: classes.dex */
public abstract class AbstractC1694e extends AppLovinAdImpl {
    private List<C1714a> aGA;
    private List<C1714a> aGB;
    private List<C1714a> aGC;
    private List<C1714a> aGD;
    private c aGE;
    private final List<Uri> aGw;
    private final AtomicBoolean aGx;
    private final AtomicBoolean aGy;
    private final AtomicReference<C1706c> aGz;

    /* renamed from: com.applovin.impl.sdk.ad.e$a */
    public enum a {
        UNSPECIFIED,
        DISMISS,
        DO_NOT_DISMISS
    }

    /* renamed from: com.applovin.impl.sdk.ad.e$b */
    public enum b {
        DEFAULT,
        ACTIVITY_PORTRAIT,
        ACTIVITY_LANDSCAPE
    }

    /* renamed from: com.applovin.impl.sdk.ad.e$d */
    public enum d {
        RESIZE_ASPECT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    /* renamed from: FA */
    public abstract void mo7118FA();

    /* renamed from: FD */
    public abstract String mo7119FD();

    public abstract AbstractC1680b getAdEventTracker();

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public abstract boolean isOpenMeasurementEnabled();

    /* renamed from: com.applovin.impl.sdk.ad.e$c */
    public class c {
        public final int aGN;
        public final int aGO;
        public final int aGP;
        public final int aGQ;
        public final int aGR;

        private c() {
            this.aGN = AppLovinSdkUtils.dpToPx(C1760n.getApplicationContext(), AbstractC1694e.this.m8561GO());
            this.aGO = AppLovinSdkUtils.dpToPx(C1760n.getApplicationContext(), AbstractC1694e.this.m8562GP());
            this.aGP = AppLovinSdkUtils.dpToPx(C1760n.getApplicationContext(), AbstractC1694e.this.m8563GQ());
            this.aGQ = AppLovinSdkUtils.dpToPx(C1760n.getApplicationContext(), ((Integer) AbstractC1694e.this.sdk.m9165a(C1709b.aMq)).intValue());
            this.aGR = AppLovinSdkUtils.dpToPx(C1760n.getApplicationContext(), ((Integer) AbstractC1694e.this.sdk.m9165a(C1709b.aMp)).intValue());
        }
    }

    public AbstractC1694e(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, C1760n c1760n) {
        super(jSONObject, jSONObject2, enumC1691b, c1760n);
        this.aGw = CollectionUtils.synchronizedList();
        this.aGx = new AtomicBoolean();
        this.aGy = new AtomicBoolean();
        this.aGz = new AtomicReference<>();
    }

    /* renamed from: Gb */
    public b m8573Gb() {
        String upperCase = getStringFromAdObject("ad_target", b.DEFAULT.toString()).toUpperCase(Locale.ENGLISH);
        if ("ACTIVITY_PORTRAIT".equalsIgnoreCase(upperCase)) {
            return b.ACTIVITY_PORTRAIT;
        }
        if ("ACTIVITY_LANDSCAPE".equalsIgnoreCase(upperCase)) {
            return b.ACTIVITY_LANDSCAPE;
        }
        return b.DEFAULT;
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        return JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.adObjectLock) {
            JSONArray jSONArray = JsonUtils.getJSONArray(this.adObject, "omid_verification_script_resources", null);
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
                    try {
                        URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                        String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                        String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                        if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                            arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                        } else {
                            arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                        }
                    } catch (Throwable th) {
                        this.sdk.m9105BN();
                        if (C1820x.m10022Fn()) {
                            this.sdk.m9105BN().m10032c("DirectAd", "Failed to parse OMID verification script resource", th);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean shouldInjectOpenMeasurementScriptDuringCaching() {
        return getBooleanFromAdObject("iopmsdc", false);
    }

    /* renamed from: Gc */
    public long m8574Gc() {
        return getLongFromAdObject("close_delay", 0L);
    }

    /* renamed from: Gd */
    public long m8575Gd() {
        return TimeUnit.SECONDS.toMillis(getLongFromAdObject("close_delay_max_buffering_time_seconds", 5L));
    }

    /* renamed from: Ge */
    public long m8576Ge() {
        List<Integer> m8577Gf = m8577Gf();
        long longFromAdObject = getLongFromAdObject("close_delay_graphic", (m8577Gf == null || m8577Gf.size() <= 0) ? 0L : m8577Gf.get(0).intValue());
        if (longFromAdObject == -1 || longFromAdObject == -2) {
            return 0L;
        }
        return longFromAdObject;
    }

    /* renamed from: Gf */
    public List<Integer> m8577Gf() {
        return getIntegerListFromAdObject("multi_close_delay_graphic", null);
    }

    /* renamed from: Gg */
    public AbstractC1504j.a m8578Gg() {
        List<Integer> m8540Gi = m8540Gi();
        int intFromAdObject = getIntFromAdObject("close_style", (m8540Gi == null || m8540Gi.size() <= 0) ? -1 : m8540Gi.get(0).intValue());
        return intFromAdObject == -1 ? m8542aO(hasVideoUrl()) : m8626gC(intFromAdObject);
    }

    /* renamed from: Gh */
    public List<AbstractC1504j.a> m8579Gh() {
        List<Integer> m8540Gi = m8540Gi();
        if (m8540Gi == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(m8540Gi.size());
        Iterator<Integer> it = m8540Gi.iterator();
        while (it.hasNext()) {
            arrayList.add(m8626gC(it.next().intValue()));
        }
        return arrayList;
    }

    /* renamed from: Gi */
    private List<Integer> m8540Gi() {
        return getIntegerListFromAdObject("multi_close_style", null);
    }

    /* renamed from: Gj */
    public AbstractC1504j.a m8580Gj() {
        int intFromAdObject = getIntFromAdObject("skip_style", -1);
        return intFromAdObject == -1 ? m8578Gg() : m8626gC(intFromAdObject);
    }

    /* renamed from: Gk */
    public boolean m8581Gk() {
        return getBooleanFromAdObject("dismiss_on_skip", false);
    }

    /* renamed from: Gl */
    public boolean m8582Gl() {
        return getBooleanFromAdObject("fire_postbacks_from_webview", false);
    }

    /* renamed from: Gm */
    public boolean m8583Gm() {
        return getBooleanFromAdObject("html_resources_cached", false);
    }

    /* renamed from: aN */
    public void m8624aN(boolean z) {
        try {
            synchronized (this.adObjectLock) {
                this.adObject.put("html_resources_cached", z);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    public void m8627k(Uri uri) {
        this.aGw.add(uri);
    }

    /* renamed from: Gn */
    public List<Uri> m8584Gn() {
        return this.aGw;
    }

    /* renamed from: Go */
    public String m8585Go() {
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("video_button_properties", null);
        return jsonObjectFromAdObject != null ? JsonUtils.getString(jsonObjectFromAdObject, "video_button_html", "") : "";
    }

    /* renamed from: Gp */
    public C1515u m8586Gp() {
        return new C1515u(getJsonObjectFromAdObject("video_button_properties", null), this.sdk);
    }

    /* renamed from: Gq */
    public boolean mo7125Gq() {
        return getBooleanFromAdObject("video_clickable", false);
    }

    /* renamed from: Gr */
    public boolean m8587Gr() {
        return getBooleanFromAdObject("lock_current_orientation", false);
    }

    /* renamed from: Gs */
    public boolean m8588Gs() {
        return getBooleanFromAdObject("bvde", (Boolean) this.sdk.m9165a(C1709b.aQA));
    }

    /* renamed from: Gt */
    public int m8589Gt() {
        return getIntFromAdObject("countdown_length", 0);
    }

    /* renamed from: Gu */
    public int m8590Gu() {
        return getColorFromAdObject("countdown_color", -922746881);
    }

    /* renamed from: Gv */
    public a m8591Gv() {
        String stringFromAdObject = getStringFromAdObject("poststitial_dismiss_type", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            if ("dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return a.DISMISS;
            }
            if ("no_dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return a.DO_NOT_DISMISS;
            }
        }
        return a.UNSPECIFIED;
    }

    /* renamed from: Gw */
    public List<String> m8592Gw() {
        String stringFromAdObject = getStringFromAdObject("required_html_resources", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.emptyList();
    }

    /* renamed from: Gx */
    public List<String> m8593Gx() {
        String stringFromAdObject = getStringFromAdObject("resource_cache_prefix", null);
        if (stringFromAdObject != null) {
            return CollectionUtils.explode(stringFromAdObject);
        }
        return this.sdk.m9178b(C1709b.aLN);
    }

    /* renamed from: Gy */
    public boolean m8594Gy() {
        return getBooleanFromAdObject("sruifwvc", false);
    }

    /* renamed from: Gz */
    public boolean m8595Gz() {
        return getBooleanFromAdObject("require_interaction_for_click", false);
    }

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    /* renamed from: GA */
    public boolean m8547GA() {
        return getBooleanFromAdObject("sscomt", false);
    }

    /* renamed from: GB */
    public String m8548GB() {
        return getStringFromFullResponse("event_id", null);
    }

    /* renamed from: GC */
    public boolean m8549GC() {
        return getBooleanFromAdObject("progress_bar_enabled", false);
    }

    /* renamed from: GD */
    public int m8550GD() {
        return getColorFromAdObject("progress_bar_color", -922746881);
    }

    /* renamed from: GE */
    public int m8551GE() {
        int m9897U;
        synchronized (this.adObjectLock) {
            m9897U = AbstractC1812u.m9897U(this.adObject);
        }
        return m9897U;
    }

    /* renamed from: GF */
    public int m8552GF() {
        synchronized (this.adObjectLock) {
            int i2 = JsonUtils.getInt(this.adObject, "graphic_completion_percent", -1);
            if (i2 < 0 || i2 > 100) {
                return 90;
            }
            return i2;
        }
    }

    /* renamed from: GG */
    public int m8553GG() {
        return getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    /* renamed from: GH */
    public long m8554GH() {
        return getLongFromAdObject("postitial_progress_bar_total_ms", -1L);
    }

    /* renamed from: GI */
    public int m8555GI() {
        return getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    /* renamed from: GJ */
    public int m8556GJ() {
        return getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    /* renamed from: GK */
    public boolean m8557GK() {
        return getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", false);
    }

    /* renamed from: GL */
    public boolean m8558GL() {
        return getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", false);
    }

    /* renamed from: GM */
    public boolean m8559GM() {
        return getBooleanFromAdObject("forward_lifecycle_events_to_webview", false);
    }

    /* renamed from: GN */
    public c m8560GN() {
        if (this.aGE == null) {
            this.aGE = new c();
        }
        return this.aGE;
    }

    /* renamed from: GO */
    public int m8561GO() {
        return getIntFromAdObject("close_button_size", ((Integer) this.sdk.m9165a(C1709b.aMS)).intValue());
    }

    /* renamed from: GP */
    public int m8562GP() {
        return getIntFromAdObject("close_button_top_margin", ((Integer) this.sdk.m9165a(C1709b.aMT)).intValue());
    }

    /* renamed from: GQ */
    public int m8563GQ() {
        return getIntFromAdObject("close_button_horizontal_margin", ((Integer) this.sdk.m9165a(C1709b.aMR)).intValue());
    }

    /* renamed from: GR */
    public boolean m8564GR() {
        return getBooleanFromAdObject("lhs_close_button", (Boolean) this.sdk.m9165a(C1709b.aMQ));
    }

    /* renamed from: GS */
    public boolean m8565GS() {
        return getBooleanFromAdObject("lhs_skip_button", (Boolean) this.sdk.m9165a(C1709b.aNd));
    }

    /* renamed from: GT */
    public long m8566GT() {
        long longFromAdObject = getLongFromAdObject("report_reward_duration", -1L);
        if (longFromAdObject >= 0) {
            return TimeUnit.SECONDS.toMillis(longFromAdObject);
        }
        return -1L;
    }

    /* renamed from: GU */
    public int m8567GU() {
        return getIntFromAdObject("report_reward_percent", -1);
    }

    /* renamed from: GV */
    public boolean m8568GV() {
        return getBooleanFromAdObject("report_reward_percent_include_close_delay", true);
    }

    /* renamed from: GW */
    public AtomicBoolean m8569GW() {
        return this.aGx;
    }

    /* renamed from: GX */
    public boolean m8570GX() {
        return getBooleanFromAdObject("show_nia", false);
    }

    /* renamed from: GY */
    public String m8571GY() {
        return getStringFromAdObject("nia_title", "");
    }

    /* renamed from: GZ */
    public String m8572GZ() {
        return getStringFromAdObject("nia_message", "");
    }

    /* renamed from: Ha */
    public String m8597Ha() {
        return getStringFromAdObject("nia_button_title", "");
    }

    /* renamed from: Hb */
    public boolean m8598Hb() {
        return getBooleanFromAdObject("avoms", false);
    }

    /* renamed from: Hc */
    public boolean m8599Hc() {
        return getBooleanFromAdObject("show_rewarded_interstitial_overlay_alert", Boolean.valueOf(AppLovinAdType.AUTO_INCENTIVIZED == getType()));
    }

    /* renamed from: Hd */
    public String m8600Hd() {
        return getStringFromAdObject("text_rewarded_inter_alert_title", "Watch a video to earn a reward!");
    }

    /* renamed from: He */
    public String m8601He() {
        return getStringFromAdObject("text_rewarded_inter_alert_body", "");
    }

    /* renamed from: Hf */
    public String m8602Hf() {
        return getStringFromAdObject("text_rewarded_inter_alert_ok_action", "OK!");
    }

    /* renamed from: Hg */
    public List<C1714a> m8603Hg() {
        List<C1714a> m9907a;
        List<C1714a> list = this.aGA;
        if (list != null) {
            return list;
        }
        synchronized (this.adObjectLock) {
            m9907a = AbstractC1812u.m9907a("video_end_urls", this.adObject, getClCode(), m8541Hk(), this.sdk);
            this.aGA = m9907a;
        }
        return m9907a;
    }

    /* renamed from: Hh */
    public List<C1714a> m8604Hh() {
        List<C1714a> m9907a;
        List<C1714a> list = this.aGB;
        if (list != null) {
            return list;
        }
        synchronized (this.adObjectLock) {
            m9907a = AbstractC1812u.m9907a("ad_closed_urls", this.adObject, getClCode(), (String) null, this.sdk);
            this.aGB = m9907a;
        }
        return m9907a;
    }

    /* renamed from: Hi */
    public List<C1714a> m8605Hi() {
        List<C1714a> m9907a;
        List<C1714a> list = this.aGC;
        if (list != null) {
            return list;
        }
        synchronized (this.adObjectLock) {
            m9907a = AbstractC1812u.m9907a("app_killed_urls", this.adObject, getClCode(), (String) null, this.sdk);
            this.aGC = m9907a;
        }
        return m9907a;
    }

    /* renamed from: a */
    public List<C1714a> m8622a(MotionEvent motionEvent, boolean z, boolean z2) {
        List<C1714a> m9910a;
        synchronized (this.adObjectLock) {
            m9910a = AbstractC1812u.m9910a("click_tracking_urls", this.adObject, m8544c(motionEvent, z, z2), m8543b(motionEvent, z, z2), m8606Hl(), m8582Gl(), this.sdk);
        }
        return m9910a;
    }

    /* renamed from: a */
    public List<C1714a> m8621a(MotionEvent motionEvent, boolean z) {
        List<C1714a> m9910a;
        synchronized (this.adObjectLock) {
            m9910a = AbstractC1812u.m9910a("video_click_tracking_urls", this.adObject, m8544c(motionEvent, true, z), null, m8606Hl(), m8582Gl(), this.sdk);
        }
        return m9910a.isEmpty() ? m8622a(motionEvent, true, z) : m9910a;
    }

    /* renamed from: Hj */
    public List<C1714a> mo7126Hj() {
        List<C1714a> m9909a;
        List<C1714a> list = this.aGD;
        if (list != null) {
            return list;
        }
        synchronized (this.adObjectLock) {
            m9909a = AbstractC1812u.m9909a("imp_urls", this.adObject, getClCode(), null, null, m8606Hl(), m8582Gl(), this.sdk);
            this.aGD = m9909a;
        }
        return m9909a;
    }

    public List<String> getPrivacySandboxImpressionAttributionUrls() {
        List<String> stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        String clCode = getClCode();
        Iterator<String> it = stringListFromAdObject.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().replace("{CLCODE}", clCode));
        }
        return arrayList;
    }

    /* renamed from: Hk */
    private String m8541Hk() {
        String stringFromAdObject = getStringFromAdObject("video_end_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* renamed from: b */
    private String m8543b(MotionEvent motionEvent, boolean z, boolean z2) {
        String stringFromAdObject = getStringFromAdObject("click_tracking_url", null);
        Map<String, String> m8544c = m8544c(motionEvent, z, z2);
        if (stringFromAdObject != null) {
            return StringUtils.replace(stringFromAdObject, m8544c);
        }
        return null;
    }

    /* renamed from: c */
    private Map<String, String> m8544c(MotionEvent motionEvent, boolean z, boolean z2) {
        Point m9661Y = C1799h.m9661Y(C1760n.getApplicationContext());
        HashMap hashMap = new HashMap(7);
        hashMap.put("{CLCODE}", getClCode());
        hashMap.put("{CLICK_X}", String.valueOf(motionEvent != null ? motionEvent.getRawX() : -1.0f));
        hashMap.put("{CLICK_Y}", String.valueOf(motionEvent != null ? motionEvent.getRawY() : -1.0f));
        hashMap.put("{SCREEN_WIDTH}", String.valueOf(m9661Y.x));
        hashMap.put("{SCREEN_HEIGHT}", String.valueOf(m9661Y.y));
        hashMap.put("{IS_VIDEO_CLICK}", String.valueOf(z));
        hashMap.put("{IS_INSTALL}", String.valueOf(z2));
        return hashMap;
    }

    /* renamed from: d */
    public List<String> m8625d(MotionEvent motionEvent, boolean z, boolean z2) {
        List<String> stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        Map<String, String> m8544c = m8544c(motionEvent, z, z2);
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        Iterator<String> it = stringListFromAdObject.iterator();
        while (it.hasNext()) {
            arrayList.add(StringUtils.replace(it.next(), m8544c));
        }
        return arrayList;
    }

    /* renamed from: Hl */
    public Map<String, String> m8606Hl() {
        HashMap hashMap = new HashMap();
        try {
            hashMap.putAll(JsonUtils.toStringMap(getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject())));
        } catch (JSONException e2) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("DirectAd", "Failed to retrieve http headers forx postbacks", e2);
            }
        }
        if (getBooleanFromAdObject("use_webview_ua_for_postbacks", false)) {
            hashMap.put("User-Agent", C1700af.m8651Fy());
        }
        return hashMap;
    }

    /* renamed from: Hm */
    public boolean m8607Hm() {
        return getBooleanFromAdObject("playback_requires_user_action", true);
    }

    /* renamed from: Hn */
    public String m8608Hn() {
        String stringFromAdObject = getStringFromAdObject("base_url", "/");
        if ("null".equalsIgnoreCase(stringFromAdObject)) {
            return null;
        }
        return stringFromAdObject;
    }

    /* renamed from: Ho */
    public boolean m8609Ho() {
        return getBooleanFromAdObject("web_contents_debugging_enabled", Boolean.valueOf("com.applovin.apps.test.playables".equals(C1760n.getApplicationContext().getPackageName())));
    }

    /* renamed from: Hp */
    public C1519y m8610Hp() {
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("web_view_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new C1519y(jsonObjectFromAdObject);
        }
        return null;
    }

    /* renamed from: Hq */
    public int m8611Hq() {
        int i2;
        if (AbstractC1812u.m9953c(getSize())) {
            i2 = 1;
        } else {
            i2 = ((Boolean) this.sdk.m9165a(C1709b.aQu)).booleanValue() ? 0 : -1;
        }
        return getIntFromAdObject("whalt", i2);
    }

    /* renamed from: Hr */
    public List<String> m8612Hr() {
        return CollectionUtils.explode(getStringFromAdObject("wls", ""));
    }

    /* renamed from: Hs */
    public List<String> m8613Hs() {
        return CollectionUtils.explode(getStringFromAdObject("wlh", null));
    }

    /* renamed from: Ht */
    public Uri m8614Ht() {
        String stringFromAdObject = getStringFromAdObject("play_image", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: l */
    public void m8628l(Uri uri) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "play_image", uri.toString());
        }
    }

    /* renamed from: Hu */
    public Uri m8615Hu() {
        String stringFromAdObject = getStringFromAdObject("pause_image", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: m */
    public void m8629m(Uri uri) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "pause_image", uri.toString());
        }
    }

    /* renamed from: Hv */
    public Uri m8616Hv() {
        String stringFromAdObject = getStringFromAdObject("mute_image", "https://assets.applovin.com/sound_off.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: n */
    public void m8630n(Uri uri) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "mute_image", uri.toString());
        }
    }

    /* renamed from: Hw */
    public Uri m8617Hw() {
        String stringFromAdObject = getStringFromAdObject("unmute_image", "https://assets.applovin.com/sound_on.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: o */
    public void m8631o(Uri uri) {
        synchronized (this.adObjectLock) {
            JsonUtils.putObject(this.adObject, "unmute_image", uri);
        }
    }

    /* renamed from: yf */
    public boolean m8632yf() {
        return this.aGy.get();
    }

    /* renamed from: yg */
    public void m8633yg() {
        this.aGy.set(true);
    }

    /* renamed from: a */
    public void m8623a(C1706c c1706c) {
        this.aGz.set(c1706c);
    }

    /* renamed from: yh */
    public C1706c m8634yh() {
        return this.aGz.getAndSet(null);
    }

    /* renamed from: Hx */
    public boolean m8618Hx() {
        String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.SHOULD_USE_EXOPLAYER);
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return getBooleanFromAdObject("suep", false);
    }

    /* renamed from: Hy */
    public boolean m8619Hy() {
        return getBooleanFromAdObject("upiosp", false);
    }

    /* renamed from: Hz */
    public boolean m8620Hz() {
        return getBooleanFromAdObject("web_video", false);
    }

    /* renamed from: HA */
    public d m8596HA() {
        String stringFromAdObject = getStringFromAdObject("video_gravity", null);
        if ("top".equals(stringFromAdObject)) {
            return d.TOP;
        }
        if ("bottom".equals(stringFromAdObject)) {
            return d.BOTTOM;
        }
        if (TtmlNode.LEFT.equals(stringFromAdObject)) {
            return d.LEFT;
        }
        if (TtmlNode.RIGHT.equals(stringFromAdObject)) {
            return d.RIGHT;
        }
        return d.RESIZE_ASPECT;
    }

    /* renamed from: FF */
    public boolean mo7120FF() {
        this.sdk.m9105BN();
        if (!C1820x.m10022Fn()) {
            return false;
        }
        this.sdk.m9105BN().m10036i("DirectAd", "Attempting to invoke isVideoStream() from base ad class");
        return false;
    }

    /* renamed from: FI */
    public Uri mo7122FI() {
        this.sdk.m9105BN();
        if (!C1820x.m10022Fn()) {
            return null;
        }
        this.sdk.m9105BN().m10036i("DirectAd", "Attempting to invoke getVideoUri() from base ad class");
        return null;
    }

    /* renamed from: FK */
    public Uri mo7123FK() {
        this.sdk.m9105BN();
        if (!C1820x.m10022Fn()) {
            return null;
        }
        this.sdk.m9105BN().m10036i("DirectAd", "Attempting to invoke getClickDestinationUri() from base ad class");
        return null;
    }

    /* renamed from: FL */
    public Uri mo7124FL() {
        this.sdk.m9105BN();
        if (!C1820x.m10022Fn()) {
            return null;
        }
        this.sdk.m9105BN().m10036i("DirectAd", "Attempting to invoke getVideoClickDestinationUri() from base ad class");
        return null;
    }

    /* renamed from: aO */
    private AbstractC1504j.a m8542aO(boolean z) {
        return z ? AbstractC1504j.a.WHITE_ON_TRANSPARENT : AbstractC1504j.a.WHITE_ON_BLACK;
    }

    /* renamed from: gC */
    protected AbstractC1504j.a m8626gC(int i2) {
        if (i2 == 1) {
            return AbstractC1504j.a.WHITE_ON_TRANSPARENT;
        }
        if (i2 == 2) {
            return AbstractC1504j.a.INVISIBLE;
        }
        if (i2 == 3) {
            return AbstractC1504j.a.TRANSPARENT_SKIP;
        }
        return AbstractC1504j.a.WHITE_ON_BLACK;
    }
}
