package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.applovin.sdk.AppLovinMediationProvider;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.mraid.C9320h;
import sg.bigo.ads.core.mraid.C9329q;
import sg.bigo.ads.core.mraid.p510a.C9313a;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p509h.C9303b;
import sg.bigo.ads.core.p509h.C9304c;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: sg.bigo.ads.core.mraid.c */
/* loaded from: classes4.dex */
public final class C9315c {

    /* renamed from: a */
    b f27638a;

    /* renamed from: b */
    C9327o f27639b;

    /* renamed from: c */
    boolean f27640c;

    /* renamed from: d */
    public boolean f27641d;

    /* renamed from: e */
    private final EnumC9326n f27642e;

    /* renamed from: f */
    private final C9320h f27643f;

    /* renamed from: g */
    private c f27644g;

    /* renamed from: h */
    private final WebViewClient f27645h;

    /* renamed from: sg.bigo.ads.core.mraid.c$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a */
        static final /* synthetic */ int[] f27652a;

        static {
            int[] iArr = new int[EnumC9319g.values().length];
            f27652a = iArr;
            try {
                iArr[EnumC9319g.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27652a[EnumC9319g.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27652a[EnumC9319g.UNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27652a[EnumC9319g.EXPAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27652a[EnumC9319g.USE_CUSTOM_CLOSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27652a[EnumC9319g.OPEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27652a[EnumC9319g.SET_ORIENTATION_PROPERTIES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27652a[EnumC9319g.PLAY_VIDEO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f27652a[EnumC9319g.STORE_PICTURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f27652a[EnumC9319g.CREATE_CALENDAR_EVENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f27652a[EnumC9319g.UNSPECIFIED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$a */
    public interface a extends b {
        /* renamed from: a */
        void mo31421a(String str, String str2);
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$b */
    public interface b {
        /* renamed from: a */
        void mo31422a();

        /* renamed from: a */
        void mo31423a(int i2, int i3, int i4, int i5, C9313a.a aVar, boolean z);

        /* renamed from: a */
        void mo31424a(String str);

        /* renamed from: a */
        void mo31425a(String str, Point point);

        /* renamed from: a */
        void mo31426a(String str, boolean z);

        /* renamed from: a */
        void mo31427a(C9314b c9314b);

        /* renamed from: a */
        void mo31428a(boolean z);

        /* renamed from: a */
        void mo31429a(boolean z, EnumC9321i enumC9321i);

        /* renamed from: a */
        boolean mo31430a(JsResult jsResult);

        /* renamed from: b */
        void mo31431b();

        /* renamed from: b */
        void mo31432b(boolean z);

        /* renamed from: c */
        void mo31433c();

        /* renamed from: d */
        boolean mo31434d();

        /* renamed from: e */
        void mo31435e();

        /* renamed from: f */
        void mo31436f();
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$c */
    public static class c extends C9303b {

        /* renamed from: a */
        boolean f27653a;

        /* renamed from: f */
        private a f27654f;

        /* renamed from: g */
        private C9329q f27655g;

        /* renamed from: h */
        private Point f27656h;

        /* renamed from: sg.bigo.ads.core.mraid.c$c$a */
        public interface a {
            /* renamed from: a */
            void mo31418a(C9314b c9314b);

            /* renamed from: a */
            void mo31419a(boolean z);
        }

        private c(Context context) {
            super(context);
            if (Build.VERSION.SDK_INT <= 22) {
                this.f27653a = getVisibility() == 0;
            } else {
                this.f27655g = new C9329q(this);
                this.f27655g.f27779d = new C9329q.b() { // from class: sg.bigo.ads.core.mraid.c.c.1
                    @Override // sg.bigo.ads.core.mraid.C9329q.b
                    /* renamed from: a */
                    public final void mo31439a(boolean z, C9314b c9314b) {
                        c.this.setMraidViewable(z);
                        c.m31437a(c.this, c9314b);
                    }
                };
            }
        }

        /* synthetic */ c(Context context, byte b2) {
            this(context);
        }

        /* renamed from: a */
        static /* synthetic */ void m31437a(c cVar, C9314b c9314b) {
            a aVar = cVar.f27654f;
            if (aVar != null) {
                aVar.mo31418a(c9314b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMraidViewable(boolean z) {
            if (this.f27653a == z) {
                return;
            }
            this.f27653a = z;
            a aVar = this.f27654f;
            if (aVar != null) {
                aVar.mo31419a(z);
            }
        }

        @Override // sg.bigo.ads.core.p509h.C9306e, android.webkit.WebView
        public final void destroy() {
            super.destroy();
            setWebChromeClient(null);
            setWebViewClient(null);
            this.f27655g = null;
            this.f27654f = null;
        }

        public final Point getLastClickPoint() {
            return this.f27656h;
        }

        @Override // android.webkit.WebView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 1) {
                this.f27656h = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        protected final void onVisibilityChanged(View view, int i2) {
            super.onVisibilityChanged(view, i2);
            if (this.f27655g == null) {
                setMraidViewable(i2 == 0);
            } else if (i2 != 0) {
                setMraidViewable(false);
            }
        }

        final void setVisibilityChangedListener(a aVar) {
            this.f27654f = aVar;
        }
    }

    C9315c(EnumC9326n enumC9326n) {
        this(enumC9326n, new C9320h());
    }

    private C9315c(EnumC9326n enumC9326n, C9320h c9320h) {
        this.f27641d = false;
        this.f27645h = new C9323k() { // from class: sg.bigo.ads.core.mraid.c.4
            @Override // sg.bigo.ads.core.mraid.C9323k, sg.bigo.ads.core.p509h.AbstractC9305d
            /* renamed from: a */
            public final void mo29866a(RenderProcessGoneDetail renderProcessGoneDetail) {
                C9315c c9315c = C9315c.this;
                C9080a.m30532a(0, "MraidBridge", (renderProcessGoneDetail == null || !renderProcessGoneDetail.didCrash()) ? "Render process is gone" : "Render process has crashed");
                c9315c.m31403a();
                if (c9315c.f27638a != null) {
                    c9315c.f27638a.mo31433c();
                }
            }

            @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                C9315c c9315c = C9315c.this;
                if (c9315c.f27640c) {
                    return;
                }
                c9315c.f27640c = true;
                if (c9315c.f27638a != null) {
                    c9315c.f27638a.mo31422a();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i2, String str, String str2) {
                C9080a.m30532a(0, "MraidBridge", "Error: ".concat(String.valueOf(str)));
                super.onReceivedError(webView, i2, str, str2);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return C9315c.this.m31417d(str);
            }
        };
        this.f27642e = enumC9326n;
        this.f27643f = c9320h;
    }

    /* renamed from: a */
    private static int m31392a(int i2, int i3) {
        if (i2 < i3 || i2 > 100000) {
            throw new C9316d("Integer parameter out of range: ".concat(String.valueOf(i2)));
        }
        return i2;
    }

    /* renamed from: a */
    private static String m31393a(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    /* renamed from: a */
    private static Map<String, String> m31394a(Uri uri) {
        HashMap hashMap = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            hashMap.put(str, TextUtils.join(",", uri.getQueryParameters(str)));
        }
        return hashMap;
    }

    /* renamed from: a */
    static c m31395a(Context context) {
        try {
            return new c(context, (byte) 0);
        } catch (Exception e2) {
            C9252a.m31116a(PathInterpolatorCompat.MAX_NUM_POINTS, IMediaPlayer.MEDIA_INFO_MEDIA_ACCURATE_SEEK_COMPLETE, Log.getStackTraceString(e2));
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m31396a(String str, boolean z) {
        return str == null ? z : m31402g(str);
    }

    /* renamed from: a */
    private static boolean m31397a(Map<String, String> map) {
        return m31396a(map.get("shouldUseCustomClose"), false);
    }

    /* renamed from: b */
    private static String m31398b(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    /* renamed from: d */
    private boolean m31399d() {
        C9327o c9327o = this.f27639b;
        if (c9327o != null) {
            return this.f27641d ? c9327o.f27767a.f27769a : c9327o.m31508a();
        }
        return false;
    }

    /* renamed from: e */
    private static String m31400e(String str) {
        if (str != null) {
            return str;
        }
        throw new C9316d("Parameter cannot be null");
    }

    /* renamed from: f */
    private static int m31401f(String str) {
        try {
            return Integer.parseInt(str, 10);
        } catch (NumberFormatException unused) {
            throw new C9316d("Invalid numeric parameter: ".concat(String.valueOf(str)));
        }
    }

    /* renamed from: g */
    private static boolean m31402g(String str) {
        if (C7069a.f16126e.equals(str)) {
            return true;
        }
        if ("false".equals(str)) {
            return false;
        }
        throw new C9316d("Invalid boolean parameter: ".concat(String.valueOf(str)));
    }

    /* renamed from: a */
    final void m31403a() {
        c cVar = this.f27644g;
        if (cVar != null) {
            cVar.setOnTouchListener(null);
            this.f27644g.setVisibilityChangedListener(null);
            this.f27644g.destroy();
            this.f27644g = null;
        }
    }

    /* renamed from: a */
    public final void m31404a(String str) {
        if (this.f27644g == null) {
            C9080a.m30532a(0, "MraidBridge", "MRAID bridge called setContentHtml before WebView was attached");
            return;
        }
        this.f27640c = false;
        C9080a.m30531a(0, 3, "MraidBridge", "MraidBridge setContentHtml");
        this.f27644g.loadDataWithBaseURL("https://mraid.bigo.sg", str, "text/html", null, null);
    }

    /* renamed from: a */
    final void m31405a(C9314b c9314b) {
        StringBuilder sb = new StringBuilder("mraidbridge.notifyExposureChangeEvent(");
        sb.append(String.valueOf(c9314b.f27635a) + ", " + C9314b.m31391a(c9314b.f27636b) + ", " + C9314b.m31390a(c9314b.f27637c));
        sb.append(");");
        m31415c(sb.toString());
    }

    /* renamed from: a */
    final void m31406a(c cVar) {
        this.f27644g = cVar;
        cVar.getSettings().setJavaScriptEnabled(true);
        if (this.f27642e == EnumC9326n.INTERSTITIAL) {
            cVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.f27644g.setScrollContainer(false);
        this.f27644g.setVerticalScrollBarEnabled(false);
        this.f27644g.setHorizontalScrollBarEnabled(false);
        this.f27644g.setBackgroundColor(0);
        this.f27644g.setWebViewClient(this.f27645h);
        this.f27644g.setWebChromeClient(new C9304c() { // from class: sg.bigo.ads.core.mraid.c.1
            @Override // sg.bigo.ads.core.p509h.C9304c
            /* renamed from: a */
            public final void mo31352a(WebView webView, String str, String str2) {
                super.mo31352a(webView, str, str2);
                if (C9315c.this.f27638a == null || !(C9315c.this.f27638a instanceof a)) {
                    return;
                }
                ((a) C9315c.this.f27638a).mo31421a(str, str2);
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return C9315c.this.f27638a != null ? C9315c.this.f27638a.mo31434d() : super.onConsoleMessage(consoleMessage);
            }

            @Override // sg.bigo.ads.core.p509h.C9304c, android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                return C9315c.this.f27638a != null ? C9315c.this.f27638a.mo31430a(jsResult) : super.onJsAlert(webView, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
            }
        });
        this.f27639b = new C9327o(this.f27644g.getContext());
        this.f27644g.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.c.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C9315c.this.f27639b.onTouchEvent(motionEvent);
                int action = motionEvent.getAction();
                if ((action != 0 && action != 1) || view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            }
        });
        this.f27644g.setVisibilityChangedListener(new c.a() { // from class: sg.bigo.ads.core.mraid.c.3
            @Override // sg.bigo.ads.core.mraid.C9315c.c.a
            /* renamed from: a */
            public final void mo31418a(C9314b c9314b) {
                if (C9315c.this.f27638a != null) {
                    C9315c.this.f27638a.mo31427a(c9314b);
                }
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.c.a
            /* renamed from: a */
            public final void mo31419a(boolean z) {
                if (C9315c.this.f27638a != null) {
                    C9315c.this.f27638a.mo31428a(z);
                }
            }
        });
    }

    /* renamed from: a */
    final void m31407a(EnumC9319g enumC9319g, String str) {
        m31415c("window.mraidbridge.notifyErrorEvent(" + JSONObject.quote(enumC9319g.f27726l) + ", " + JSONObject.quote(str) + ")");
    }

    /* renamed from: a */
    public final void m31408a(C9322j c9322j) {
        String str;
        StringBuilder sb = new StringBuilder("mraidbridge.setScreenSize(");
        sb.append(m31398b(c9322j.f27749b));
        sb.append(");mraidbridge.setMaxSize(");
        sb.append(m31398b(c9322j.f27751d));
        sb.append(");mraidbridge.setCurrentPosition(");
        sb.append(m31393a(c9322j.f27753f));
        sb.append(");mraidbridge.setDefaultPosition(");
        sb.append(m31393a(c9322j.f27755h));
        sb.append(");mraidbridge.setCurrentAppOrientation(");
        c cVar = this.f27644g;
        if (cVar == null) {
            str = "";
        } else {
            Context context = cVar.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            String str2 = context.getResources().getConfiguration().orientation == 2 ? "landscape" : "portrait";
            boolean z = false;
            if (activity == null) {
                C9080a.m30531a(0, 3, "MraidBridge", "Context is not an Activity, set locked to false");
            } else if (activity.getRequestedOrientation() != -1) {
                z = true;
            }
            str = "'" + str2 + "', " + z;
        }
        sb.append(str);
        sb.append(")");
        m31415c(sb.toString());
        m31415c("mraidbridge.notifySizeChangeEvent(" + m31398b(c9322j.f27753f) + ")");
    }

    /* renamed from: a */
    final void m31409a(EnumC9326n enumC9326n) {
        m31415c("mraidbridge.setPlacementType(" + JSONObject.quote(enumC9326n.toString().toLowerCase(Locale.US)) + ")");
    }

    /* renamed from: a */
    final void m31410a(EnumC9328p enumC9328p) {
        m31415c("mraidbridge.setState(" + JSONObject.quote(enumC9328p.toString().toLowerCase(Locale.US)) + ")");
    }

    /* renamed from: a */
    final void m31411a(boolean z) {
        m31415c("mraidbridge.setIsViewable(" + z + ")");
    }

    /* renamed from: a */
    final void m31412a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        m31415c("mraidbridge.setSupports(" + z + "," + z2 + "," + z3 + "," + z4 + "," + z5 + ")");
    }

    /* renamed from: b */
    public final void m31413b(String str) {
        c cVar = this.f27644g;
        if (cVar == null) {
            C9080a.m30532a(0, "MraidBridge", "MRAID bridge called setContentHtml while WebView was not attached");
        } else {
            this.f27640c = false;
            cVar.loadUrl(str);
        }
    }

    /* renamed from: b */
    final boolean m31414b() {
        c cVar = this.f27644g;
        return cVar != null && cVar.f27653a;
    }

    /* renamed from: c */
    final void m31415c(String str) {
        if (this.f27644g == null) {
            C9080a.m30532a(0, "MraidBridge", "Attempted to inject Javascript into MRAID WebView while was not attached:\n\t".concat(String.valueOf(str)));
        } else {
            C9080a.m30531a(0, 3, "MraidBridge", "Injecting Javascript into MRAID WebView:\n\t".concat(String.valueOf(str)));
            this.f27644g.loadUrl("javascript:".concat(String.valueOf(str)));
        }
    }

    /* renamed from: c */
    final boolean m31416c() {
        return this.f27644g != null;
    }

    /* renamed from: d */
    final boolean m31417d(String str) {
        Map<String, String> m31394a;
        C9313a.a aVar;
        C9313a.a aVar2;
        EnumC9321i enumC9321i;
        b bVar;
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return true;
            }
            String scheme = parse.getScheme();
            String host = parse.getHost();
            if (AppLovinMediationProvider.MOPUB.equals(scheme)) {
                if ("failLoad".equals(host) && this.f27642e == EnumC9326n.INLINE && (bVar = this.f27638a) != null) {
                    bVar.mo31431b();
                }
                return true;
            }
            if (m31399d() && !CampaignEx.JSON_KEY_MRAID.equals(scheme)) {
                try {
                    StringBuilder sb = new StringBuilder("mraid://open?url=");
                    try {
                        sb.append(URLEncoder.encode(str, C7963C.UTF8_NAME));
                        parse = Uri.parse(sb.toString());
                        host = parse.getHost();
                        scheme = parse.getScheme();
                    } catch (UnsupportedEncodingException unused) {
                        C9080a.m30532a(0, "MraidBridge", "Invalid MRAID URL encoding: ".concat(String.valueOf(str)));
                        m31407a(EnumC9319g.OPEN, "Non-mraid URL is invalid");
                        return false;
                    }
                } catch (UnsupportedEncodingException unused2) {
                }
            }
            if (!CampaignEx.JSON_KEY_MRAID.equals(scheme)) {
                C9327o c9327o = this.f27639b;
                return c9327o != null && c9327o.m31508a();
            }
            final EnumC9319g m31477a = EnumC9319g.m31477a(host);
            try {
                m31394a = m31394a(parse);
                if (m31477a.mo31478a(this.f27642e) && !m31399d()) {
                    throw new C9316d("Cannot execute this command unless the user clicks");
                }
            } catch (IllegalArgumentException | C9316d e2) {
                m31407a(m31477a, e2.getMessage());
            }
            if (this.f27638a == null) {
                throw new C9316d("Invalid state to execute this command");
            }
            if (this.f27644g == null) {
                throw new C9316d("The current WebView is being destroyed");
            }
            switch (AnonymousClass6.f27652a[m31477a.ordinal()]) {
                case 1:
                    this.f27638a.mo31436f();
                    break;
                case 2:
                    int m31392a = m31392a(m31401f(m31394a.get("width")), 0);
                    int m31392a2 = m31392a(m31401f(m31394a.get("height")), 0);
                    int m31392a3 = m31392a(m31401f(m31394a.get("offsetX")), -100000);
                    int m31392a4 = m31392a(m31401f(m31394a.get("offsetY")), -100000);
                    String str2 = m31394a.get("customClosePosition");
                    C9313a.a aVar3 = C9313a.a.TOP_RIGHT;
                    if (TextUtils.isEmpty(str2)) {
                        aVar2 = aVar3;
                    } else {
                        if (str2.equals(C7198a.e.f17474c)) {
                            aVar = C9313a.a.TOP_LEFT;
                        } else if (str2.equals(C7198a.e.f17473b)) {
                            aVar = C9313a.a.TOP_RIGHT;
                        } else if (str2.equals(TtmlNode.CENTER)) {
                            aVar = C9313a.a.CENTER;
                        } else if (str2.equals(C7198a.e.f17476e)) {
                            aVar = C9313a.a.BOTTOM_LEFT;
                        } else if (str2.equals(C7198a.e.f17475d)) {
                            aVar = C9313a.a.BOTTOM_RIGHT;
                        } else if (str2.equals("top-center")) {
                            aVar = C9313a.a.TOP_CENTER;
                        } else {
                            if (!str2.equals("bottom-center")) {
                                throw new C9316d("Invalid close position: ".concat(String.valueOf(str2)));
                            }
                            aVar = C9313a.a.BOTTOM_CENTER;
                        }
                        aVar2 = aVar;
                    }
                    this.f27638a.mo31423a(m31392a, m31392a2, m31392a3, m31392a4, aVar2, m31396a(m31394a.get("allowOffscreen"), true));
                    this.f27638a.mo31432b(false);
                    break;
                case 3:
                    this.f27638a.mo31435e();
                    break;
                case 4:
                    this.f27638a.mo31426a(m31394a.get("url"), m31397a(m31394a));
                    break;
                case 5:
                    this.f27638a.mo31432b(m31397a(m31394a));
                    break;
                case 6:
                    this.f27638a.mo31425a(m31400e(m31394a.get("url")), this.f27644g.getLastClickPoint());
                    break;
                case 7:
                    boolean m31402g = m31402g(m31394a.get("allowOrientationChange"));
                    String str3 = m31394a.get("forceOrientation");
                    if ("portrait".equals(str3)) {
                        enumC9321i = EnumC9321i.PORTRAIT;
                    } else if ("landscape".equals(str3)) {
                        enumC9321i = EnumC9321i.LANDSCAPE;
                    } else {
                        if (!"none".equals(str3)) {
                            throw new C9316d("Invalid orientation: ".concat(String.valueOf(str3)));
                        }
                        enumC9321i = EnumC9321i.NONE;
                    }
                    this.f27638a.mo31429a(m31402g, enumC9321i);
                    break;
                case 8:
                    this.f27638a.mo31424a(m31400e(m31394a.get("uri")));
                    break;
                case 9:
                    String m31400e = m31400e(m31394a.get("uri"));
                    C9320h c9320h = this.f27643f;
                    Context context = this.f27644g.getContext();
                    C9320h.c cVar = new C9320h.c() { // from class: sg.bigo.ads.core.mraid.c.5
                        @Override // sg.bigo.ads.core.mraid.C9320h.c
                        /* renamed from: a */
                        public final void mo31420a(C9316d c9316d) {
                            C9315c.this.m31407a(m31477a, c9316d.getMessage());
                        }
                    };
                    if (!C9320h.m31489c(context)) {
                        C9080a.m30532a(0, "MraidBridge", "Error downloading file - the device does not have an SD card mounted, or the Android permission is not granted.");
                        throw new C9316d("Error downloading file  - the device does not have an SD card mounted, or the Android permission is not granted.");
                    }
                    if (!(context instanceof Activity)) {
                        Toast.makeText(context, "Downloading image", 0).show();
                        c9320h.m31491a(context, m31400e, cVar);
                        break;
                    } else {
                        new AlertDialog.Builder(context).setTitle("Save Image").setMessage("Download image to Picture gallery?").setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).setPositiveButton("Okay", new DialogInterface.OnClickListener() { // from class: sg.bigo.ads.core.mraid.h.3

                            /* renamed from: a */
                            final /* synthetic */ Context f27734a;

                            /* renamed from: b */
                            final /* synthetic */ String f27735b;

                            /* renamed from: c */
                            final /* synthetic */ c f27736c;

                            AnonymousClass3(Context context2, String m31400e2, c cVar2) {
                                r2 = context2;
                                r3 = m31400e2;
                                r4 = cVar2;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                C9320h.this.m31491a(r2, r3, r4);
                            }
                        }).setCancelable(true).show();
                        break;
                    }
                case 10:
                    C9320h.m31480a(this.f27644g.getContext(), m31394a);
                    break;
                case 11:
                    throw new C9316d("Unspecified MRAID Javascript command");
            }
            m31415c("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(m31477a.f27726l) + ")");
            return true;
        } catch (Exception unused3) {
            return true;
        }
    }
}
