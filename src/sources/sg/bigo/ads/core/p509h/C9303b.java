package sg.bigo.ads.core.p509h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.core.h.b */
/* loaded from: classes4.dex */
public class C9303b extends C9306e {

    /* renamed from: a */
    private final a f27573a;

    /* renamed from: b */
    boolean f27574b;

    /* renamed from: c */
    public final b f27575c;

    /* renamed from: d */
    public c f27576d;

    /* renamed from: f */
    private C9304c f27577f;

    /* renamed from: sg.bigo.ads.core.h.b$a */
    static class a {

        /* renamed from: a */
        private final C9303b f27578a;

        /* renamed from: b */
        private final b f27579b;

        public a(C9303b c9303b, b bVar) {
            this.f27578a = c9303b;
            this.f27579b = bVar;
        }

        @JavascriptInterface
        public final void onCustomJSEventCallback(String str, String str2) {
            C9080a.m30531a(0, 3, "UniversalWebView", "onCustomJSEventCallback, eventType: " + str + ", eventJson: " + str2);
            C9304c customWebChromeClient = this.f27578a.getCustomWebChromeClient();
            if (customWebChromeClient != null) {
                customWebChromeClient.mo31352a(this.f27578a, str, str2);
            }
        }

        @JavascriptInterface
        public final void webCollect(String str) {
            String str2;
            b bVar = this.f27579b;
            if (bVar.f27580a == null) {
                bVar.f27580a = new ArrayList();
            }
            if (str.contains("notify") && !str.startsWith(C7198a.i.f17667d)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put(BidResponsed.KEY_CUR, SystemClock.elapsedRealtime());
                    str2 = jSONObject.toString();
                } catch (Exception unused) {
                }
                bVar.f27580a.add(str2);
                C9080a.m30531a(0, 3, "UniversalWebView", "webCollect: ".concat(String.valueOf(str)));
            }
            str2 = str;
            bVar.f27580a.add(str2);
            C9080a.m30531a(0, 3, "UniversalWebView", "webCollect: ".concat(String.valueOf(str)));
        }

        @JavascriptInterface
        public final void webStat(String str, String str2) {
            C9080a.m30531a(0, 3, "UniversalWebView", "statUniversalInfo, eventId: " + str + ", msgJson: " + str2);
        }
    }

    /* renamed from: sg.bigo.ads.core.h.b$b */
    public static class b {

        /* renamed from: a */
        List<String> f27580a;

        /* renamed from: b */
        List<String> f27581b;

        /* renamed from: c */
        public Boolean f27582c;

        /* renamed from: d */
        public Boolean f27583d;

        /* renamed from: e */
        public long f27584e = -1;

        /* renamed from: f */
        public long f27585f = -1;

        /* renamed from: g */
        public long f27586g = -1;

        /* renamed from: a */
        final boolean m31348a(String str) {
            List<String> list = this.f27581b;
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

    /* renamed from: sg.bigo.ads.core.h.b$c */
    public final class c {

        /* renamed from: b */
        private Boolean f27588b;

        private c() {
        }

        public /* synthetic */ c(C9303b c9303b, byte b2) {
            this();
        }

        /* renamed from: a */
        private static boolean m31349a(int[] iArr) {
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

        /* renamed from: a */
        public final Boolean m31350a() {
            C9080a.m30531a(0, 3, "UniversalWebView", "Try to check not blank by bit");
            if (this.f27588b != null) {
                C9080a.m30531a(0, 3, "UniversalWebView", "Has result for checking not blank by bit");
                return this.f27588b;
            }
            if (C9303b.this.f27589e) {
                C9080a.m30531a(0, 3, "UniversalWebView", "WebView is destroyed stop checking not blank by bit");
                return null;
            }
            int width = C9303b.this.getWidth();
            int height = C9303b.this.getHeight();
            if (width > 0 && height > 0) {
                try {
                    int[] iArr = new int[width * height];
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                    C9303b.this.draw(new Canvas(createBitmap));
                    createBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                    createBitmap.recycle();
                    this.f27588b = Boolean.valueOf(!m31349a(iArr));
                    C9080a.m30531a(0, 3, "UniversalWebView", "The result of current banner checking not blank by bit: " + this.f27588b);
                    return this.f27588b;
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    public C9303b(Context context) {
        super(context);
        this.f27574b = false;
        b bVar = new b();
        this.f27575c = bVar;
        a aVar = new a(this, bVar);
        this.f27573a = aVar;
        addJavascriptInterface(aVar, "bigossp");
    }

    /* renamed from: a */
    public static void m31346a(b bVar) {
        List<String> list;
        JSONObject optJSONObject;
        if (!C8996f.f26026a.mo29995i().mo30001a(0) || (list = bVar.f27580a) == null || list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            if (str.startsWith(C7198a.i.f17667d)) {
                sb.append(str.substring(1, str.length() - 1));
                sb.append(",");
            }
            sb.append(str);
            sb.append(",");
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray(C7198a.i.f17667d + sb.substring(0, sb.length() - 1) + C7198a.i.f17669e);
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
                    if (!"mayError".equals(optString) || ((optJSONObject = optJSONObject2.optJSONObject("params")) != null && bVar.m31348a(optJSONObject.optString("url")))) {
                        jSONArray.put(optJSONObject2);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                C9252a.m31116a(3002, 10113, jSONArray.toString());
            }
            if (jSONObject != null) {
                if (jSONObject2 != null) {
                    bVar.f27582c = Boolean.TRUE;
                    bVar.f27584e = jSONObject2.optLong(BidResponsed.KEY_CUR);
                } else {
                    bVar.f27582c = Boolean.FALSE;
                    bVar.f27584e = SystemClock.elapsedRealtime();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    final void m31347a(int i2, WebResourceRequest webResourceRequest, int i3, CharSequence charSequence) {
        if (webResourceRequest != null) {
            C9080a.m30531a(0, 3, "UniversalWebView", "dispatchResourceError, type: " + i2 + ", url: " + webResourceRequest.getUrl() + ", errorCode: " + i3 + ", desc: " + ((Object) charSequence));
            b bVar = this.f27575c;
            String valueOf = String.valueOf(webResourceRequest.getUrl());
            if (bVar.f27581b == null) {
                bVar.f27581b = new ArrayList();
            }
            bVar.f27581b.add(valueOf);
        }
    }

    public C9304c getCustomWebChromeClient() {
        return this.f27577f;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f27577f = webChromeClient instanceof C9304c ? (C9304c) webChromeClient : null;
        super.setWebChromeClient(webChromeClient);
    }
}
