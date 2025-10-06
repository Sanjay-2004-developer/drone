package sg.bigo.ads.core.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.a.f;

/* loaded from: classes4.dex */
public class b extends e {

    /* renamed from: a, reason: collision with root package name */
    private final a f19697a;

    /* renamed from: b, reason: collision with root package name */
    boolean f19698b;

    /* renamed from: c, reason: collision with root package name */
    public final C0367b f19699c;

    /* renamed from: d, reason: collision with root package name */
    public c f19700d;

    /* renamed from: f, reason: collision with root package name */
    private sg.bigo.ads.core.h.c f19701f;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final b f19702a;

        /* renamed from: b, reason: collision with root package name */
        private final C0367b f19703b;

        public a(b bVar, C0367b c0367b) {
            this.f19702a = bVar;
            this.f19703b = c0367b;
        }

        @JavascriptInterface
        public final void onCustomJSEventCallback(String str, String str2) {
            sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "onCustomJSEventCallback, eventType: " + str + ", eventJson: " + str2);
            sg.bigo.ads.core.h.c customWebChromeClient = this.f19702a.getCustomWebChromeClient();
            if (customWebChromeClient != null) {
                customWebChromeClient.a(this.f19702a, str, str2);
            }
        }

        @JavascriptInterface
        public final void webCollect(String str) {
            String str2;
            C0367b c0367b = this.f19703b;
            if (c0367b.f19704a == null) {
                c0367b.f19704a = new ArrayList();
            }
            if (str.contains("notify") && !str.startsWith(a.i.f11175d)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put(BidResponsed.KEY_CUR, SystemClock.elapsedRealtime());
                    str2 = jSONObject.toString();
                } catch (Exception unused) {
                }
                c0367b.f19704a.add(str2);
                sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "webCollect: ".concat(String.valueOf(str)));
            }
            str2 = str;
            c0367b.f19704a.add(str2);
            sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "webCollect: ".concat(String.valueOf(str)));
        }

        @JavascriptInterface
        public final void webStat(String str, String str2) {
            sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "statUniversalInfo, eventId: " + str + ", msgJson: " + str2);
        }
    }

    /* renamed from: sg.bigo.ads.core.h.b$b, reason: collision with other inner class name */
    public static class C0367b {

        /* renamed from: a, reason: collision with root package name */
        List<String> f19704a;

        /* renamed from: b, reason: collision with root package name */
        List<String> f19705b;

        /* renamed from: c, reason: collision with root package name */
        public Boolean f19706c;

        /* renamed from: d, reason: collision with root package name */
        public Boolean f19707d;

        /* renamed from: e, reason: collision with root package name */
        public long f19708e = -1;

        /* renamed from: f, reason: collision with root package name */
        public long f19709f = -1;

        /* renamed from: g, reason: collision with root package name */
        public long f19710g = -1;

        final boolean a(String str) {
            List<String> list = this.f19705b;
            if (str != null && list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final class c {

        /* renamed from: b, reason: collision with root package name */
        private Boolean f19712b;

        private c() {
        }

        public /* synthetic */ c(b bVar, byte b2) {
            this();
        }

        private static boolean a(int[] iArr) {
            if (iArr.length <= 0) {
                return false;
            }
            int length = iArr.length;
            int i2 = length - 1;
            int i3 = 0;
            while (true) {
                int i4 = length / 2;
                if (i3 >= i4 || i2 < i4) {
                    return true;
                }
                if (iArr[i3] != iArr[i2]) {
                    return false;
                }
                i3++;
                i2--;
            }
        }

        public final Boolean a() {
            sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "Try to check not blank by bit");
            if (this.f19712b != null) {
                sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "Has result for checking not blank by bit");
                return this.f19712b;
            }
            if (b.this.f19713e) {
                sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "WebView is destroyed stop checking not blank by bit");
                return null;
            }
            int width = b.this.getWidth();
            int height = b.this.getHeight();
            if (width > 0 && height > 0) {
                try {
                    int[] iArr = new int[width * height];
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                    b.this.draw(new Canvas(createBitmap));
                    createBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                    createBitmap.recycle();
                    this.f19712b = Boolean.valueOf(!a(iArr));
                    sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "The result of current banner checking not blank by bit: " + this.f19712b);
                    return this.f19712b;
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    public b(Context context) {
        super(context);
        this.f19698b = false;
        C0367b c0367b = new C0367b();
        this.f19699c = c0367b;
        a aVar = new a(this, c0367b);
        this.f19697a = aVar;
        addJavascriptInterface(aVar, "bigossp");
    }

    public static void a(C0367b c0367b) {
        List<String> list;
        JSONObject optJSONObject;
        if (!f.f18255a.i().a(0) || (list = c0367b.f19704a) == null || list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            if (str.startsWith(a.i.f11175d)) {
                sb.append(str.substring(1, str.length() - 1));
                sb.append(",");
            }
            sb.append(str);
            sb.append(",");
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray(a.i.f11175d + sb.substring(0, sb.length() - 1) + a.i.f11176e);
            int length = jSONArray2.length();
            JSONObject jSONObject = null;
            JSONObject jSONObject2 = null;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject2 = jSONArray2.optJSONObject(i2);
                if (optJSONObject2 != null) {
                    String optString = optJSONObject2.optString("type");
                    if ("render_start".equals(optString)) {
                        jSONObject = optJSONObject2;
                    }
                    if ("render".equals(optString) && jSONObject2 == null) {
                        jSONObject2 = optJSONObject2;
                    }
                    if (!"mayError".equals(optString) || ((optJSONObject = optJSONObject2.optJSONObject("params")) != null && c0367b.a(optJSONObject.optString("url")))) {
                        jSONArray.put(optJSONObject2);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                sg.bigo.ads.core.d.a.a(3002, 10113, jSONArray.toString());
            }
            if (jSONObject != null) {
                if (jSONObject2 != null) {
                    c0367b.f19706c = Boolean.TRUE;
                    c0367b.f19708e = jSONObject2.optLong(BidResponsed.KEY_CUR);
                } else {
                    c0367b.f19706c = Boolean.FALSE;
                    c0367b.f19708e = SystemClock.elapsedRealtime();
                }
            }
        } catch (Exception unused) {
        }
    }

    final void a(int i2, WebResourceRequest webResourceRequest, int i3, CharSequence charSequence) {
        if (webResourceRequest != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "UniversalWebView", "dispatchResourceError, type: " + i2 + ", url: " + webResourceRequest.getUrl() + ", errorCode: " + i3 + ", desc: " + ((Object) charSequence));
            C0367b c0367b = this.f19699c;
            String valueOf = String.valueOf(webResourceRequest.getUrl());
            if (c0367b.f19705b == null) {
                c0367b.f19705b = new ArrayList();
            }
            c0367b.f19705b.add(valueOf);
        }
    }

    public sg.bigo.ads.core.h.c getCustomWebChromeClient() {
        return this.f19701f;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f19701f = webChromeClient instanceof sg.bigo.ads.core.h.c ? (sg.bigo.ads.core.h.c) webChromeClient : null;
        super.setWebChromeClient(webChromeClient);
    }
}
