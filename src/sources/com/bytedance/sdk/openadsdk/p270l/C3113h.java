package com.bytedance.sdk.openadsdk.p270l;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PlayablePlugin.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.h */
/* loaded from: classes2.dex */
public class C3113h {

    /* renamed from: aA */
    private String f12792aA;

    /* renamed from: aC */
    private JSONObject f12794aC;

    /* renamed from: aF */
    private float f12797aF;

    /* renamed from: aG */
    private int f12798aG;

    /* renamed from: aH */
    private int f12799aH;

    /* renamed from: aI */
    private int f12800aI;

    /* renamed from: aJ */
    private int f12801aJ;

    /* renamed from: aK */
    private int f12802aK;

    /* renamed from: aL */
    private int f12803aL;

    /* renamed from: aM */
    private int f12804aM;

    /* renamed from: aN */
    private int f12805aN;

    /* renamed from: aO */
    private int f12806aO;

    /* renamed from: aP */
    private int f12807aP;

    /* renamed from: aQ */
    private String f12808aQ;

    /* renamed from: aR */
    private boolean f12809aR;

    /* renamed from: aS */
    private boolean f12810aS;

    /* renamed from: aU */
    private boolean f12812aU;

    /* renamed from: aV */
    private boolean f12813aV;

    /* renamed from: aX */
    private String f12815aX;

    /* renamed from: aY */
    private String f12816aY;

    /* renamed from: aZ */
    private String f12817aZ;

    /* renamed from: ag */
    private JSONObject f12824ag;

    /* renamed from: ah */
    private int f12825ah;

    /* renamed from: aj */
    private a f12827aj;

    /* renamed from: ak */
    private Context f12828ak;

    /* renamed from: al */
    private WebView f12829al;

    /* renamed from: am */
    private WeakReference<View> f12830am;

    /* renamed from: an */
    private C3111f f12831an;

    /* renamed from: ao */
    private AbstractC3106a f12832ao;

    /* renamed from: ap */
    private InterfaceC3108c f12833ap;

    /* renamed from: at */
    private String f12837at;

    /* renamed from: au */
    private String f12838au;

    /* renamed from: av */
    private String f12839av;

    /* renamed from: ay */
    private String f12842ay;

    /* renamed from: az */
    private String f12843az;

    /* renamed from: ba */
    private String f12845ba;

    /* renamed from: i */
    private Runnable f12855i;

    /* renamed from: j */
    private Runnable f12856j;

    /* renamed from: k */
    private Runnable f12857k;

    /* renamed from: m */
    private Runnable f12859m;

    /* renamed from: n */
    private Runnable f12860n;

    /* renamed from: o */
    private C3107b f12861o;

    /* renamed from: f */
    private final String f12852f = "playable_stuck_check_ping";

    /* renamed from: g */
    private final String f12853g = "playable_apply_media_permission_callback";

    /* renamed from: h */
    private final Handler f12854h = new Handler(Looper.getMainLooper());

    /* renamed from: l */
    private final Handler f12858l = new Handler(Looper.getMainLooper());

    /* renamed from: p */
    private boolean f12862p = true;

    /* renamed from: q */
    private boolean f12863q = true;

    /* renamed from: r */
    private boolean f12864r = true;

    /* renamed from: a */
    public final String f12791a = "PL_sdk_playable_global_viewable";

    /* renamed from: b */
    public final String f12844b = "PL_sdk_page_screen_blank";

    /* renamed from: c */
    public final String f12849c = "PL_sdk_playable_destroy_analyze_summary";

    /* renamed from: d */
    public final String f12850d = "PL_sdk_playable_hardware_dialog_cancel";

    /* renamed from: e */
    public final String f12851e = "PL_sdk_playable_hardware_dialog_setting";

    /* renamed from: s */
    private Set<String> f12865s = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));

    /* renamed from: t */
    private String f12866t = null;

    /* renamed from: u */
    private String f12867u = "embeded_ad";

    /* renamed from: v */
    private boolean f12868v = true;

    /* renamed from: w */
    private boolean f12869w = true;

    /* renamed from: x */
    private boolean f12870x = true;

    /* renamed from: y */
    private boolean f12871y = false;

    /* renamed from: z */
    private String f12872z = "";

    /* renamed from: A */
    private long f12765A = 10;

    /* renamed from: B */
    private long f12766B = 10;

    /* renamed from: C */
    private int f12767C = 700;

    /* renamed from: D */
    private long f12768D = 0;

    /* renamed from: E */
    private long f12769E = 0;

    /* renamed from: F */
    private long f12770F = -1;

    /* renamed from: G */
    private long f12771G = -1;

    /* renamed from: H */
    private long f12772H = -1;

    /* renamed from: I */
    private long f12773I = -1;

    /* renamed from: J */
    private long f12774J = -1;

    /* renamed from: K */
    private long f12775K = -1;

    /* renamed from: L */
    private long f12776L = -1;

    /* renamed from: M */
    private String f12777M = "";

    /* renamed from: N */
    private String f12778N = "";

    /* renamed from: O */
    private String f12779O = "";

    /* renamed from: P */
    private String f12780P = "";

    /* renamed from: Q */
    private int f12781Q = 0;

    /* renamed from: R */
    private int f12782R = 0;

    /* renamed from: S */
    private boolean f12783S = false;

    /* renamed from: T */
    private int f12784T = 0;

    /* renamed from: U */
    private int f12785U = -1;

    /* renamed from: V */
    private int f12786V = 0;

    /* renamed from: W */
    private int f12787W = 0;

    /* renamed from: X */
    private int f12788X = 0;

    /* renamed from: Y */
    private String f12789Y = null;

    /* renamed from: Z */
    private boolean f12790Z = false;

    /* renamed from: aa */
    private int f12818aa = 0;

    /* renamed from: ab */
    private int f12819ab = 0;

    /* renamed from: ac */
    private int f12820ac = 0;

    /* renamed from: ad */
    private int f12821ad = 0;

    /* renamed from: ae */
    private long f12822ae = 0;

    /* renamed from: af */
    private long f12823af = 0;

    /* renamed from: ai */
    private int f12826ai = 0;

    /* renamed from: aq */
    private int f12834aq = 0;

    /* renamed from: ar */
    private int f12835ar = 0;

    /* renamed from: as */
    private JSONObject f12836as = new JSONObject();

    /* renamed from: aw */
    private Map<String, String> f12840aw = new HashMap();

    /* renamed from: ax */
    private JSONObject f12841ax = new JSONObject();

    /* renamed from: aB */
    private String f12793aB = "";

    /* renamed from: aD */
    private float f12795aD = 0.0f;

    /* renamed from: aE */
    private float f12796aE = 0.0f;

    /* renamed from: aT */
    private boolean f12811aT = false;

    /* renamed from: aW */
    private boolean f12814aW = false;

    /* renamed from: bb */
    private boolean f12846bb = false;

    /* renamed from: bc */
    private List<JSONObject> f12847bc = new ArrayList();

    /* renamed from: bd */
    private ViewTreeObserver.OnGlobalLayoutListener f12848bd = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.l.h.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                View view = (View) C3113h.this.f12830am.get();
                if (view == null) {
                    return;
                }
                C3113h.this.m17899b(view);
            } catch (Throwable th) {
                C3112g.m17887a("PlayablePlugin", "onSizeChanged error", th);
            }
        }
    };

    /* compiled from: PlayablePlugin.java */
    /* renamed from: com.bytedance.sdk.openadsdk.l.h$a */
    public enum a {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    /* renamed from: F */
    public void m17922F() {
    }

    /* renamed from: G */
    public void m17923G() {
    }

    /* renamed from: M */
    public String m17929M() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    /* renamed from: a */
    public void m17939a(JSONObject jSONObject) {
    }

    /* renamed from: b */
    public void m17947b(JSONObject jSONObject) {
    }

    /* renamed from: c */
    public void m17951c(String str, String str2) {
    }

    /* renamed from: l */
    static /* synthetic */ int m17915l(C3113h c3113h) {
        int i2 = c3113h.f12781Q;
        c3113h.f12781Q = i2 + 1;
        return i2;
    }

    /* renamed from: m */
    static /* synthetic */ int m17916m(C3113h c3113h) {
        int i2 = c3113h.f12782R;
        c3113h.f12782R = i2 + 1;
        return i2;
    }

    private C3113h(Context context, WebView webView, InterfaceC3108c interfaceC3108c, AbstractC3106a abstractC3106a, a aVar) {
        this.f12825ah = -2;
        this.f12825ah = 0;
        this.f12827aj = aVar;
        this.f12829al = webView;
        C3114i.m18003a(webView);
        m17937a(webView);
        m17895a(context, interfaceC3108c, abstractC3106a);
    }

    /* renamed from: a */
    private void m17895a(Context context, InterfaceC3108c interfaceC3108c, AbstractC3106a abstractC3106a) {
        this.f12866t = UUID.randomUUID().toString();
        this.f12828ak = context;
        this.f12832ao = abstractC3106a;
        this.f12833ap = interfaceC3108c;
        C3115j.m18010a(abstractC3106a);
        this.f12831an = new C3111f(this);
        m17889N();
    }

    /* renamed from: N */
    private void m17889N() {
        this.f12861o = new C3107b(this, this.f12767C);
        this.f12855i = new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.3
            @Override // java.lang.Runnable
            public void run() {
                if (C3113h.this.f12869w) {
                    C3113h.this.f12869w = false;
                    C3113h.this.f12854h.removeCallbacks(C3113h.this.f12856j);
                    C3113h.this.m17935a(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.f12856j = new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.4
            @Override // java.lang.Runnable
            public void run() {
                if (C3113h.this.f12869w) {
                    C3113h.this.f12869w = false;
                    C3113h.this.f12854h.removeCallbacks(C3113h.this.f12855i);
                    C3113h.this.m17935a(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.f12859m = new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.5
            @Override // java.lang.Runnable
            public void run() {
                C3112g.m17886a("mCheckJSRunnable", " ====Scheduled Task=== " + System.currentTimeMillis());
                if (C3113h.this.f12829al != null) {
                    C3113h.this.f12829al.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.l.h.5.1
                        @Override // android.webkit.ValueCallback
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (C3113h.this.f12861o != null) {
                                C3113h.this.f12861o.m17863a(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (C3113h.this.f12858l != null) {
                    C3113h.this.f12858l.postDelayed(this, 500L);
                }
            }
        };
        this.f12860n = new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.6
            @Override // java.lang.Runnable
            public void run() {
                C3112g.m17886a("mCheckJSRunnable", " ====Lynx detect scheduled tasks=== " + System.currentTimeMillis());
                C3113h.this.m17938a("playable_stuck_check_ping", new JSONObject());
                if (C3113h.this.f12858l != null) {
                    C3113h.this.f12858l.postDelayed(this, 500L);
                }
            }
        };
        this.f12857k = new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.7
            @Override // java.lang.Runnable
            public void run() {
                if (C3113h.this.f12823af <= 0) {
                    C3113h.this.m17944b(1, "Clicking on the hot zone causes the program to freeze.");
                } else {
                    if (C3113h.this.f12823af - C3113h.this.f12822ae <= C3113h.this.f12767C) {
                        C3113h.this.m17925I();
                        C3113h.this.f12822ae = 0L;
                        C3113h.this.f12823af = 0L;
                        return;
                    }
                    C3113h.this.m17944b(1, "Clicking on the hot zone causes the program to freeze.");
                }
            }
        };
    }

    /* renamed from: k */
    private boolean m17914k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    /* renamed from: a */
    public void m17937a(View view) {
        if (view == null) {
            return;
        }
        try {
            this.f12830am = new WeakReference<>(view);
            m17899b(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f12848bd);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m17899b(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.f12834aq == view.getWidth() && this.f12835ar == view.getHeight()) {
                return;
            }
            this.f12834aq = view.getWidth();
            this.f12835ar = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f12834aq);
            jSONObject.put("height", this.f12835ar);
            m17938a("resize", jSONObject);
            this.f12836as = jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    /* renamed from: a */
    public Context m17930a() {
        return this.f12828ak;
    }

    /* renamed from: a */
    public C3113h m17933a(String str, String str2) {
        this.f12840aw.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public Map<String, String> m17943b() {
        return this.f12840aw;
    }

    /* renamed from: a */
    public C3113h m17932a(String str) {
        this.f12837at = str;
        return this;
    }

    /* renamed from: b */
    public C3113h m17941b(String str) {
        this.f12838au = str;
        return this;
    }

    /* renamed from: c */
    public JSONObject m17950c() {
        return this.f12794aC;
    }

    /* renamed from: c */
    public C3113h m17948c(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.f12794aC = jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "setPlayableStyle error", th);
        }
        return this;
    }

    /* renamed from: d */
    public String m17955d() {
        return this.f12838au;
    }

    /* renamed from: e */
    public String m17960e() {
        return this.f12837at;
    }

    /* renamed from: d */
    public C3113h m17954d(String str) {
        this.f12839av = str;
        return this;
    }

    /* renamed from: f */
    public String m17962f() {
        return this.f12839av;
    }

    /* renamed from: e */
    public C3113h m17958e(String str) {
        this.f12808aQ = str;
        return this;
    }

    /* renamed from: g */
    public String m17964g() {
        return this.f12808aQ;
    }

    /* renamed from: a */
    public C3113h m17934a(boolean z) {
        this.f12809aR = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.f12809aR);
            m17938a("volumeChange", jSONObject);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    /* renamed from: h */
    public boolean m17969h() {
        return this.f12809aR;
    }

    /* renamed from: b */
    public C3113h m17942b(boolean z) {
        int i2;
        int i3;
        if (this.f12810aS == z) {
            return this;
        }
        this.f12810aS = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.f12810aS) {
                jSONObject.put("playable_background_show_type", this.f12819ab);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        m17952c(this.f12810aS ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.f12771G == -1 && this.f12810aS) {
            this.f12771G = System.currentTimeMillis();
            m17952c("PL_sdk_page_show", (JSONObject) null);
            AbstractC3106a abstractC3106a = this.f12832ao;
            if (abstractC3106a != null && (((i3 = this.f12825ah) == 0 || i3 == 1 || i3 == 2) && this.f12871y)) {
                abstractC3106a.m17826a(0);
            }
        }
        if (this.f12771G != -1 && !this.f12810aS && !this.f12811aT) {
            this.f12811aT = true;
            AbstractC3106a abstractC3106a2 = this.f12832ao;
            if (abstractC3106a2 != null && (((i2 = this.f12825ah) == 0 || i2 == 1 || i2 == 2) && this.f12871y)) {
                abstractC3106a2.m17826a(1);
            }
        }
        if (this.f12810aS) {
            this.f12770F = System.currentTimeMillis();
        } else if (this.f12770F != -1) {
            long currentTimeMillis = System.currentTimeMillis() - this.f12770F;
            C3112g.m17886a("PlayablePlugin", "playable show time +" + currentTimeMillis);
            this.f12768D = this.f12768D + currentTimeMillis;
            this.f12770F = -1L;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("viewStatus", this.f12810aS);
            m17938a(C7198a.g.f17511a0, jSONObject2);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "setViewable error", th);
        }
        if (this.f12810aS) {
            m17925I();
        } else {
            m17926J();
        }
        return this;
    }

    /* renamed from: i */
    public boolean m17972i() {
        return this.f12810aS;
    }

    /* renamed from: c */
    public C3113h m17949c(boolean z) {
        this.f12812aU = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f12812aU);
            m17938a("change_playable_click", jSONObject);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    /* renamed from: j */
    public JSONObject m17973j() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f12812aU);
            return jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    /* renamed from: k */
    public Set<String> m17976k() {
        return this.f12831an.m17881a();
    }

    /* renamed from: l */
    public JSONObject m17978l() {
        try {
            boolean m17869a = C3110e.m17869a(this.f12828ak, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", m17869a);
            return jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* renamed from: m */
    public JSONObject m17980m() {
        try {
            boolean m17869a = C3110e.m17869a(this.f12828ak, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", m17869a);
            return jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* renamed from: n */
    public JSONObject m17982n() {
        boolean m17869a;
        boolean m17869a2;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                m17869a = C3110e.m17869a(this.f12828ak, "android.permission.READ_MEDIA_IMAGES");
                m17869a2 = true;
            } else {
                m17869a = C3110e.m17869a(this.f12828ak, "android.permission.READ_EXTERNAL_STORAGE");
                m17869a2 = C3110e.m17869a(this.f12828ak, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", m17869a);
            jSONObject.put("isHasWrite", m17869a2);
            if (!m17869a || !m17869a2) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* renamed from: c */
    public void m17953c(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a == null || abstractC3106a.m17841g(jSONObject) || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        int optInt = jSONObject.optInt("resource_type", -1);
        String optString2 = jSONObject.optString("resource_name", "playable_media");
        if (optInt == 1) {
            m17945b(optString2, optString);
        } else if (optInt == 2) {
            m17951c(optString2, optString);
        }
    }

    /* renamed from: d */
    public void m17957d(JSONObject jSONObject) {
        if (this.f12832ao != null) {
            try {
                this.f12832ao.m17829a(jSONObject.optBoolean("isPrevent", false));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: o */
    public JSONObject m17984o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.f12827aj.ordinal());
            jSONObject.put("safe_area_top_height", this.f12795aD);
            jSONObject.put("safe_area_bottom_height", this.f12796aE);
            jSONObject.put("playable_enter_from", this.f12787W);
            jSONObject.put("playable_retry_count", this.f12786V);
            jSONObject.put("playable_card_session", this.f12777M);
            jSONObject.put("playable_video_session", this.f12778N);
            jSONObject.put("playable_network_type", m17986p());
            jSONObject.put("aweme_id", this.f12780P);
            return jSONObject;
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public void m17938a(String str, JSONObject jSONObject) {
        if (C3112g.m17888a()) {
            StringBuilder sb = new StringBuilder("CALL JS [");
            sb.append(str);
            sb.append("] ");
            sb.append(jSONObject != null ? jSONObject.toString() : "");
            C3112g.m17886a("PlayablePlugin", sb.toString());
        }
        InterfaceC3108c interfaceC3108c = this.f12833ap;
        if (interfaceC3108c != null) {
            interfaceC3108c.mo13881a(str, jSONObject);
        }
    }

    /* renamed from: b */
    public void m17945b(String str, String str2) {
        Bitmap m17866a;
        if (TextUtils.isEmpty(str2) || (m17866a = C3110e.m17866a(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.f12828ak.getContentResolver(), m17866a, str, "");
    }

    /* renamed from: p */
    public String m17986p() {
        AbstractC3106a abstractC3106a;
        if (TextUtils.isEmpty(this.f12779O) && (abstractC3106a = this.f12832ao) != null) {
            this.f12779O = abstractC3106a.mo13886a().toString();
        }
        return this.f12779O;
    }

    /* renamed from: q */
    public AbstractC3106a m17988q() {
        return this.f12832ao;
    }

    /* renamed from: r */
    public JSONObject m17990r() {
        if (this.f12836as.isNull("width")) {
            View view = this.f12830am.get();
            if (view == null) {
                return this.f12836as;
            }
            m17899b(view);
        }
        return this.f12836as;
    }

    /* renamed from: s */
    public JSONObject m17991s() {
        return this.f12841ax;
    }

    /* renamed from: e */
    public C3113h m17959e(JSONObject jSONObject) {
        this.f12841ax = jSONObject;
        return this;
    }

    /* renamed from: f */
    public C3113h m17961f(String str) {
        Uri parse;
        String scheme;
        int indexOf;
        String decode;
        this.f12793aB = str;
        try {
            parse = Uri.parse(str);
            scheme = parse.getScheme();
        } catch (Throwable unused) {
        }
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            String host = parse.getHost();
            if (!C7198a.h.f17567K.equalsIgnoreCase(host) && (host == null || !host.contains(C7198a.h.f17567K))) {
                if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.f12825ah == -1) {
                        m17931a(2);
                    } else {
                        m17931a(1);
                    }
                }
                this.f12842ay = str;
                return this;
            }
            m17931a(0);
            String queryParameter = parse.getQueryParameter("url");
            if (!TextUtils.isEmpty(queryParameter) && (decode = Uri.decode(queryParameter)) != null) {
                int indexOf2 = decode.indexOf("?");
                str = indexOf2 != -1 ? decode.substring(0, indexOf2) : decode;
            }
            this.f12842ay = str;
            return this;
        }
        m17931a(0);
        if (str != null && (indexOf = str.indexOf("?")) != -1) {
            str = str.substring(0, indexOf);
        }
        this.f12842ay = str;
        return this;
    }

    /* renamed from: a */
    public C3113h m17931a(int i2) {
        this.f12825ah = i2;
        return this;
    }

    /* renamed from: t */
    public JSONObject m17992t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.f12797aF);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.f12798aG);
            jSONObject2.put("height", this.f12799aH);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.f12801aJ);
            jSONObject3.put("y", this.f12800aI);
            jSONObject3.put("width", this.f12802aK);
            jSONObject3.put("height", this.f12803aL);
            jSONObject.put(C7198a.h.f17567K, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.f12805aN);
            jSONObject4.put("y", this.f12804aM);
            jSONObject4.put("width", this.f12806aO);
            jSONObject4.put("height", this.f12807aP);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    /* renamed from: u */
    public void m17993u() {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.mo14804b();
        }
    }

    /* renamed from: v */
    public void m17994v() {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17831b(true);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f12774J > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.f12774J);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.f12772H > 0) {
                long currentTimeMillis = System.currentTimeMillis() - this.f12772H;
                this.f12776L = currentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", currentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            m17952c("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: f */
    public void m17963f(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f12789Y = jSONObject.optString("section");
        }
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17845i(jSONObject);
        }
    }

    /* renamed from: w */
    public void m17995w() {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17834d();
        }
        this.f12785U = 2;
    }

    /* renamed from: x */
    public void m17996x() {
        this.f12790Z = true;
    }

    /* renamed from: y */
    public void m17997y() {
        if (this.f12832ao != null) {
            if (this.f12827aj == a.FEED_AWEME) {
                int i2 = this.f12785U;
                if (i2 == 0 || i2 == 1) {
                    return;
                }
                this.f12832ao.m17836e();
                return;
            }
            this.f12832ao.m17836e();
        }
    }

    /* renamed from: z */
    public void m17998z() {
        if (this.f12832ao != null) {
            if (this.f12827aj == a.FEED_AWEME) {
                int i2 = this.f12785U;
                if (i2 == 0 || i2 == 1) {
                    return;
                }
                this.f12832ao.m17838f();
                return;
            }
            this.f12832ao.m17838f();
        }
    }

    /* renamed from: g */
    public void m17966g(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17847j(jSONObject);
        }
    }

    /* renamed from: h */
    public void m17968h(JSONObject jSONObject) {
        this.f12824ag = jSONObject;
        this.f12788X++;
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17849k(jSONObject);
        }
        m17926J();
        this.f12854h.removeCallbacks(this.f12857k);
        if (this.f12870x) {
            this.f12775K = System.currentTimeMillis();
            this.f12822ae = System.currentTimeMillis();
            this.f12823af = 0L;
            int i2 = this.f12825ah;
            if (i2 == 0) {
                WebView webView = this.f12829al;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.l.h.8
                        @Override // android.webkit.ValueCallback
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            C3113h.this.f12823af = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i2 == 1 || i2 == 2) {
                m17938a("playable_stuck_check_ping", new JSONObject());
            }
            this.f12854h.postDelayed(this.f12857k, this.f12767C);
        }
    }

    /* renamed from: A */
    public void m17917A() {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17840g();
        }
    }

    /* renamed from: B */
    public void m17918B() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f12774J > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.f12774J);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.f12772H > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.f12772H);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            m17952c("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: i */
    public void m17971i(JSONObject jSONObject) {
        m17944b(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    /* renamed from: C */
    public void m17919C() {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17844i();
        }
    }

    /* renamed from: j */
    public void m17975j(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17850l(jSONObject);
        }
    }

    /* renamed from: D */
    public void m17920D() {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17846j();
        }
    }

    /* renamed from: k */
    public void m17977k(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17851m(jSONObject);
        }
    }

    /* renamed from: E */
    public void m17921E() {
        C3107b c3107b;
        this.f12823af = System.currentTimeMillis();
        int i2 = this.f12825ah;
        if ((i2 == 1 || i2 == 2) && (c3107b = this.f12861o) != null) {
            c3107b.m17863a(System.currentTimeMillis());
        }
    }

    /* renamed from: l */
    public JSONObject m17979l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            return m17978l();
        }
        if (optInt != 2) {
            return optInt != 3 ? jSONObject2 : m17982n();
        }
        return m17980m();
    }

    /* renamed from: m */
    public JSONObject m17981m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt != 1) {
            if (optInt != 2) {
                if (optInt == 3) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        jSONObject2.put("result", C3110e.m17867a(this.f12828ak));
                    } else {
                        jSONObject2.put("result", false);
                    }
                }
                return jSONObject2;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject2.put("result", C3110e.m17870b(this.f12828ak, "android.permission.CAMERA"));
            } else {
                jSONObject2.put("result", false);
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            jSONObject2.put("result", C3110e.m17870b(this.f12828ak, "android.permission.RECORD_AUDIO"));
        } else {
            jSONObject2.put("result", false);
        }
        return jSONObject2;
    }

    /* renamed from: g */
    public void m17965g(String str) {
        int i2;
        int i3;
        this.f12826ai = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.f12772H = currentTimeMillis;
            long j2 = this.f12771G;
            jSONObject.put("playable_page_show_duration", j2 != -1 ? currentTimeMillis - j2 : 0L);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        m17952c("PL_sdk_html_load_start", jSONObject);
        if (this.f12868v && ((i2 = this.f12825ah) == 0 || i2 == 1 || i2 == 2)) {
            this.f12854h.postDelayed(this.f12855i, this.f12765A * 1000);
            if (m17914k(this.f12842ay) || (i3 = this.f12825ah) == 1 || i3 == 2) {
                this.f12854h.postDelayed(this.f12856j, this.f12766B * 1000);
            }
            this.f12868v = false;
        }
        if (this.f12863q) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (C3110e.m17868a(this.f12828ak, C3110e.f12693l)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (C3110e.m17870b(this.f12828ak, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C3110e.m17868a(this.f12828ak, C3110e.f12692k)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C3110e.m17868a(this.f12828ak, C3110e.f12691j)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C3110e.m17868a(this.f12828ak, C3110e.f12690i)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C3110e.m17868a(this.f12828ak, C3110e.f12689h)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (C3110e.m17870b(this.f12828ak, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C3110e.m17868a(this.f12828ak, C3110e.f12688g)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (C3110e.m17867a(this.f12828ak)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                m17952c("PL_sdk_hardware_detect", jSONObject2);
                this.f12863q = false;
            } catch (Throwable th2) {
                C3112g.m17887a("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    /* renamed from: h */
    public void m17967h(String str) {
        WebView webView;
        this.f12826ai = 2;
        this.f12843az = str;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.f12773I = currentTimeMillis;
            long j2 = this.f12772H;
            jSONObject.put("playable_html_load_start_duration", j2 != -1 ? currentTimeMillis - j2 : 0L);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "reportUrlLoadFinish error", th);
        }
        m17952c("PL_sdk_html_load_finish", jSONObject);
        this.f12854h.removeCallbacks(this.f12855i);
        try {
            if (this.f12825ah == 0) {
                if (this.f12862p && (webView = this.f12829al) != null) {
                    this.f12862p = false;
                    webView.evaluateJavascript(m17929M(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.l.h.9
                        @Override // android.webkit.ValueCallback
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str2) {
                            C3112g.m17886a("Playable_CrashMonitor", "load inject js=" + str2);
                        }
                    });
                }
                m17925I();
            }
        } catch (Throwable th2) {
            C3112g.m17887a("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    /* renamed from: H */
    public void m17924H() {
        this.f12854h.removeCallbacks(this.f12855i);
        this.f12854h.removeCallbacks(this.f12856j);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f12772H > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.f12772H);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            m17952c("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17832c();
        }
    }

    /* renamed from: n */
    public void m17983n(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean optBoolean = jSONObject.optBoolean("success", true);
            if (optBoolean) {
                this.f12826ai = 3;
                m17925I();
            } else {
                this.f12826ai = -2;
                AbstractC3106a abstractC3106a = this.f12832ao;
                if (abstractC3106a != null) {
                    abstractC3106a.m17831b(false);
                }
            }
            if (optBoolean || !this.f12869w) {
                return;
            }
            this.f12869w = false;
            this.f12854h.removeCallbacks(this.f12855i);
            this.f12854h.removeCallbacks(this.f12856j);
            m17935a(4, "CaseRenderFail");
        }
    }

    /* renamed from: c */
    private void m17902c(int i2, String str) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17827a(i2, str);
        }
    }

    /* renamed from: a */
    protected void m17935a(int i2, String str) {
        m17926J();
        m17902c(i2, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i2);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "reportRenderFatal error", th);
        }
        m17952c("PL_sdk_global_faild", jSONObject);
    }

    /* renamed from: b */
    public void m17944b(int i2, String str) {
        C3112g.m17886a("Playable_CrashMonitor", "-- Detected that the page is stuck for more than 2s and needs to be reported " + i2);
        this.f12785U = i2;
        if (this.f12824ag == null) {
            this.f12824ag = new JSONObject();
        }
        try {
            this.f12824ag.put("playable_stuck_type", i2);
            this.f12824ag.put("playable_stuck_reason", str);
            if (this.f12775K > 0) {
                this.f12824ag.put("playable_stuck_duration", System.currentTimeMillis() - this.f12775K);
            } else {
                this.f12824ag.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        m17952c("PL_sdk_page_stuck", this.f12824ag);
        m17926J();
        if (this.f12832ao != null) {
            if (i2 == 2) {
                this.f12824ag = new JSONObject();
            }
            this.f12832ao.m17842h(this.f12824ag);
        }
    }

    /* renamed from: b */
    protected void m17946b(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m17907e(str, jSONObject);
    }

    /* renamed from: d */
    private String m17904d(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.f12792aA) && !TextUtils.isEmpty(this.f12793aB)) {
            Uri parse = Uri.parse(this.f12793aB);
            String host = parse.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                queryParameter = parse.getQueryParameter("surl");
                queryParameter2 = parse.getQueryParameter("playable_hash");
            } else {
                queryParameter = "";
                queryParameter2 = "";
            }
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme(parse.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                appendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.f12792aA = appendQueryParameter.toString();
        }
        return this.f12792aA;
    }

    /* renamed from: e */
    private String m17906e(String str, String str2) {
        String format = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.f12842ay = format;
        return format;
    }

    /* renamed from: O */
    private void m17890O() {
        String str;
        if (this.f12841ax == null || (str = this.f12842ay) == null || str.contains("/cid_")) {
            return;
        }
        String optString = this.f12841ax.optString(BidResponsedEx.KEY_CID);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        String host = Uri.parse(this.f12842ay).getHost();
        if (TextUtils.isEmpty(host)) {
            this.f12842ay += "/cid_" + optString;
            return;
        }
        this.f12842ay = this.f12842ay.replace(host, host + "/cid_" + optString);
    }

    /* renamed from: e */
    private void m17907e(String str, JSONObject jSONObject) {
        try {
            int i2 = this.f12825ah;
            if (i2 == 0) {
                if (this.f12827aj != a.LAND_PAGE && !m17914k(this.f12842ay)) {
                    m17890O();
                }
                jSONObject.put("playable_url", this.f12842ay);
            } else {
                if (i2 != 3 && i2 != 4) {
                    if (i2 == 1 || i2 == 2) {
                        jSONObject.put("playable_url", m17904d(this.f12815aX, this.f12816aY));
                    }
                }
                jSONObject.put("playable_url", m17906e(this.f12817aZ, this.f12845ba));
            }
            jSONObject.put("playable_render_type", this.f12825ah);
            if (this.f12832ao != null) {
                if (this.f12825ah == 0 && (this.f12827aj != a.LAND_PAGE || m17914k(this.f12842ay))) {
                    C3112g.m17886a("PlayablePlugin", "reportJSSDKEvent by ActionProxy");
                    this.f12832ao.mo13887a(jSONObject);
                } else if (this.f12825ah != 0) {
                    C3112g.m17886a("PlayablePlugin", "reportJSSDKEvent by ActionProxy");
                    this.f12832ao.mo13887a(jSONObject);
                } else {
                    C3112g.m17886a("PlayablePlugin", "reportJSSDKEvent error no not playable url");
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: c */
    public void m17952c(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.f12783S && this.f12782R > 0) {
                this.f12783S = true;
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.f12810aS);
            jSONObject.put("playable_session_id", this.f12866t);
            int i2 = this.f12825ah;
            if (i2 == 0) {
                if (this.f12827aj != a.LAND_PAGE && !m17914k(this.f12842ay)) {
                    m17890O();
                }
                jSONObject.put("playable_url", this.f12842ay);
            } else {
                if (i2 != 3 && i2 != 4) {
                    if (i2 == 1 || i2 == 2) {
                        jSONObject.put("playable_url", m17904d(this.f12815aX, this.f12816aY));
                    }
                }
                jSONObject.put("playable_url", m17906e(this.f12817aZ, this.f12845ba));
            }
            jSONObject.put("playable_full_url", this.f12793aB);
            jSONObject.put("playable_replay_count", this.f12784T);
            jSONObject.put("playable_is_prerender", this.f12813aV);
            jSONObject.put("playable_is_preload", this.f12783S);
            jSONObject.put("playable_render_type", this.f12825ah);
            jSONObject.put("playable_scenes_type", this.f12827aj.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.f12815aX) ? "" : this.f12815aX);
            if (!TextUtils.isEmpty(this.f12816aY)) {
                str2 = this.f12816aY;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.f12817aZ);
            jSONObject.put("playable_minigamelite_schema", this.f12845ba);
            jSONObject.put("playable_is_debug", this.f12814aW);
            jSONObject.put("playable_retry_count", this.f12786V);
            jSONObject.put("playable_enter_from", this.f12787W);
            jSONObject.put("playable_sequence", this.f12788X);
            jSONObject.put("playable_current_section", this.f12789Y);
            jSONObject.put("is_playable_finish", this.f12790Z);
            jSONObject.put("playable_card_session", this.f12777M);
            jSONObject.put("playable_video_session", this.f12778N);
            jSONObject.put("playable_network_type", m17986p());
            jSONObject.put("playable_lynx_version", this.f12872z);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put("tag", this.f12867u);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.f12841ax.opt(BidResponsedEx.KEY_CID));
            jSONObject2.put("log_extra", this.f12841ax.opt("log_extra"));
            int i3 = this.f12825ah;
            if (i3 != -1 && i3 != -2) {
                if (this.f12832ao != null) {
                    List<JSONObject> list = this.f12847bc;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.f12847bc.iterator();
                        while (it.hasNext()) {
                            JSONObject optJSONObject = it.next().optJSONObject("ad_extra_data");
                            if (optJSONObject != null) {
                                optJSONObject.put("playable_render_type", this.f12825ah);
                                optJSONObject.put("playable_url", this.f12842ay);
                            }
                            this.f12832ao.mo13887a(optJSONObject);
                        }
                        this.f12847bc.clear();
                    }
                    if (this.f12825ah == 0 && (this.f12827aj != a.LAND_PAGE || m17914k(this.f12842ay))) {
                        C3112g.m17886a("PlayablePlugin", "reportEvent by ActionProxy");
                        this.f12832ao.mo13887a(jSONObject);
                        return;
                    } else if (this.f12825ah != 0) {
                        C3112g.m17886a("PlayablePlugin", "reportEvent by ActionProxy");
                        this.f12832ao.mo13887a(jSONObject);
                        return;
                    } else {
                        C3112g.m17886a("PlayablePlugin", "reportEvent error no not playable url");
                        return;
                    }
                }
                C3112g.m17886a("PlayablePlugin", "reportEvent error no impl");
                return;
            }
            if (this.f12847bc == null) {
                this.f12847bc = new ArrayList();
            }
            this.f12847bc.add(jSONObject2);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "reportEvent error", th);
        }
    }

    /* renamed from: i */
    public void m17970i(String str) {
        this.f12854h.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.10
            @Override // java.lang.Runnable
            public void run() {
                C3113h.m17915l(C3113h.this);
            }
        });
    }

    /* renamed from: j */
    public void m17974j(String str) {
        this.f12854h.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.h.2
            @Override // java.lang.Runnable
            public void run() {
                C3113h.m17916m(C3113h.this);
            }
        });
    }

    /* renamed from: I */
    public void m17925I() {
        if (this.f12870x) {
            this.f12775K = System.currentTimeMillis();
            if (this.f12827aj == a.FEED_AWEME) {
                if (this.f12810aS && this.f12826ai == 3) {
                    C3107b c3107b = this.f12861o;
                    if (c3107b != null && c3107b.m17864b()) {
                        m17891P();
                        return;
                    } else {
                        if (this.f12861o == null) {
                            this.f12861o = new C3107b(this, this.f12767C);
                            m17891P();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.f12810aS && this.f12826ai == 2) {
                C3107b c3107b2 = this.f12861o;
                if (c3107b2 != null && c3107b2.m17864b()) {
                    m17891P();
                } else if (this.f12861o == null) {
                    this.f12861o = new C3107b(this, this.f12767C);
                    m17891P();
                }
            }
        }
    }

    /* renamed from: P */
    private void m17891P() {
        Runnable runnable;
        Runnable runnable2;
        this.f12861o.m17863a(System.currentTimeMillis());
        Handler handler = this.f12858l;
        if (handler != null) {
            int i2 = this.f12825ah;
            if (i2 == 0 && (runnable2 = this.f12859m) != null) {
                handler.post(runnable2);
            } else if ((i2 == 1 || i2 == 2) && (runnable = this.f12860n) != null) {
                handler.post(runnable);
            }
            this.f12861o.m17862a(500);
        }
    }

    /* renamed from: J */
    public void m17926J() {
        try {
            C3107b c3107b = this.f12861o;
            if (c3107b != null) {
                c3107b.m17861a();
            }
            Handler handler = this.f12858l;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            C3112g.m17886a("Playable_CrashMonitor", "The stuttering detection has been paused due to a crash.-- " + th);
        }
    }

    /* renamed from: K */
    public void m17927K() {
        this.f12834aq = 0;
        this.f12835ar = 0;
        this.f12797aF = 0.0f;
        this.f12798aG = 0;
        this.f12799aH = 0;
        this.f12800aI = 0;
        this.f12801aJ = 0;
        this.f12802aK = 0;
        this.f12803aL = 0;
        this.f12804aM = 0;
        this.f12805aN = 0;
        this.f12806aO = 0;
        this.f12807aP = 0;
    }

    /* renamed from: L */
    public void m17928L() {
        if (this.f12846bb) {
            return;
        }
        this.f12846bb = true;
        this.f12769E = 0L;
        this.f12863q = true;
        m17927K();
        try {
            View view = this.f12830am.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f12848bd);
            }
        } catch (Throwable unused) {
        }
        try {
            this.f12831an.m17883b();
        } catch (Throwable unused2) {
        }
        try {
            C3107b c3107b = this.f12861o;
            if (c3107b != null) {
                c3107b.m17861a();
                this.f12861o = null;
            }
            Handler handler = this.f12858l;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            C3112g.m17886a("Playable_CrashMonitor", "crash -- " + th);
        }
        try {
            if (!TextUtils.isEmpty(this.f12842ay)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.f12781Q);
                jSONObject.put("playable_hit_times", this.f12782R);
                int i2 = this.f12781Q;
                if (i2 > 0) {
                    jSONObject.put("playable_hit_ratio", this.f12782R / (i2 * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                m17952c("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.f12842ay)) {
                if (this.f12770F != -1) {
                    long currentTimeMillis = System.currentTimeMillis() - this.f12770F;
                    C3112g.m17886a("PlayablePlugin", "playable show time +" + currentTimeMillis);
                    this.f12768D = this.f12768D + currentTimeMillis;
                    this.f12770F = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.f12768D);
                m17952c("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused4) {
        }
        this.f12854h.removeCallbacks(this.f12855i);
        this.f12854h.removeCallbacks(this.f12856j);
        this.f12854h.removeCallbacksAndMessages(null);
    }

    /* renamed from: a */
    public void m17936a(int i2, String str, String str2) {
        this.f12826ai = -1;
        this.f12843az = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i2);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
        } catch (Throwable th) {
            C3112g.m17887a("PlayablePlugin", "onWebReceivedError error", th);
        }
        m17952c("PL_sdk_html_load_error", jSONObject);
        if (this.f12869w) {
            this.f12869w = false;
            this.f12854h.removeCallbacks(this.f12855i);
            this.f12854h.removeCallbacks(this.f12856j);
            m17935a(1, "ContainerLoadFail");
        }
    }

    /* renamed from: a */
    public void m17940a(boolean z, String str, int i2) {
        if (z) {
            this.f12826ai = -1;
            this.f12843az = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i2);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
            } catch (Throwable th) {
                C3112g.m17887a("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            m17952c("PL_sdk_html_load_error", jSONObject);
            if (this.f12869w) {
                this.f12869w = false;
                this.f12854h.removeCallbacks(this.f12855i);
                this.f12854h.removeCallbacks(this.f12856j);
                m17935a(1, "ContainerLoadFail");
            }
        }
    }

    /* renamed from: o */
    protected void m17985o(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17835d(jSONObject);
        }
    }

    /* renamed from: p */
    protected void m17987p(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17837e(jSONObject);
        }
    }

    /* renamed from: q */
    protected void m17989q(JSONObject jSONObject) {
        AbstractC3106a abstractC3106a = this.f12832ao;
        if (abstractC3106a != null) {
            abstractC3106a.m17839f(jSONObject);
        }
    }

    /* renamed from: d */
    public JSONObject m17956d(String str, JSONObject jSONObject) {
        long currentTimeMillis = System.currentTimeMillis();
        if (C3112g.m17888a()) {
            StringBuilder sb = new StringBuilder("PlayablePlugin JSB-REQ [");
            sb.append(str);
            sb.append("] ");
            sb.append(jSONObject != null ? jSONObject.toString() : "");
            C3112g.m17886a("PlayablePlugin", sb.toString());
        }
        JSONObject m17882a = this.f12831an.m17882a(str, jSONObject);
        if (C3112g.m17888a()) {
            StringBuilder sb2 = new StringBuilder("PlayablePlugin JSB-RSP [");
            sb2.append(str);
            sb2.append("] time:");
            sb2.append(System.currentTimeMillis() - currentTimeMillis);
            sb2.append(" ");
            sb2.append(m17882a != null ? m17882a.toString() : "");
            C3112g.m17886a("PlayablePlugin", sb2.toString());
        }
        return m17882a;
    }

    /* renamed from: a */
    public static C3113h m17893a(Context context, WebView webView, InterfaceC3108c interfaceC3108c, AbstractC3106a abstractC3106a) {
        if (webView == null || interfaceC3108c == null || abstractC3106a == null) {
            return null;
        }
        return new C3113h(context, webView, interfaceC3108c, abstractC3106a, a.LAND_PAGE);
    }
}
