package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p165c.C2169d;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LayoutUnitSizeUtils.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.j */
/* loaded from: classes2.dex */
public class C2218j {

    /* renamed from: a */
    private static final Set<String> f7371a = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));

    /* renamed from: b */
    private static String f7372b;

    /* renamed from: a */
    public static C2209a.c m12038a(String str, String str2, String str3, boolean z, boolean z2, int i2, C2206h c2206h, double d2, int i3, double d3, String str4, C2161m c2161m) {
        int i4;
        int i5;
        int i6;
        float optDouble;
        float optDouble2;
        float optDouble3;
        float f2;
        float f3;
        String str5 = str;
        String m11456d = c2161m.m11456d();
        int m11459g = c2161m.m11459g();
        if (C2172d.m11569b() && i3 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new C2209a.c(0.0f, 0.0f);
        }
        C2209a.c cVar = new C2209a.c();
        if (str5.startsWith("<svg") || f7371a.contains(str2)) {
            try {
                if ("close".equals(str2)) {
                    float optDouble4 = (float) new JSONObject(str3).optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
                    cVar.f7349a = optDouble4;
                    cVar.f7350b = optDouble4;
                    return cVar;
                }
            } catch (Exception unused) {
            }
            cVar.f7349a = 10.0f;
            cVar.f7350b = 10.0f;
            return cVar;
        }
        if ("logo".equals(str2)) {
            if (!C2172d.m11569b() && ((!TextUtils.isEmpty(str) && str5.contains("adx:")) || m12044b())) {
                if (m12044b()) {
                    return m12036a(cVar, str5, str3, f7372b);
                }
                return m12036a(cVar, str5, str3, "");
            }
            cVar.f7349a = "union".equals(str5) ? 10.0f : 20.0f;
            cVar.f7350b = 10.0f;
            if (C2172d.m11569b()) {
                String str6 = str2 + str5;
                float m12043b = (float) m12043b(str3);
                if (str6.contains("logoad")) {
                    return m12037a(C2535s.m13523a(C2172d.m11568a(), "tt_logo_en"), str3);
                }
                cVar.f7350b = m12043b;
            }
            return cVar;
        }
        if ("development-name".equals(str2)) {
            str5 = C2535s.m13523a(C2172d.m11568a(), "tt_text_privacy_development") + str5;
        }
        if ("app-version".equals(str2)) {
            StringBuilder sb = new StringBuilder();
            i4 = m11459g;
            sb.append(C2535s.m13523a(C2172d.m11568a(), "tt_text_privacy_app_version"));
            sb.append(str5);
            str5 = sb.toString();
        } else {
            i4 = m11459g;
        }
        if ("score-count".equals(str2)) {
            try {
                i5 = Integer.parseInt(str5);
            } catch (NumberFormatException unused2) {
                i5 = 0;
            }
            if (C2172d.m11569b() && i5 < 0) {
                return new C2209a.c(0.0f, 0.0f);
            }
            return m12037a("(" + String.format(C2535s.m13523a(C2172d.m11568a(), "tt_comment_num"), Integer.valueOf(i5)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i6 = Integer.parseInt(str5);
            } catch (NumberFormatException unused3) {
                i6 = 0;
            }
            if (C2172d.m11569b() && i6 < 0) {
                return new C2209a.c(0.0f, 0.0f);
            }
            return m12037a("(" + String.format(new DecimalFormat("###,###,###").format(i6), Integer.valueOf(i6)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2)) {
            if (C2172d.m11569b()) {
                C2209a.c cVar2 = new C2209a.c();
                float m12043b2 = (float) m12043b(str3);
                cVar2.f7349a = m12043b2;
                cVar2.f7350b = m12043b2;
                return cVar2;
            }
            return m12037a(C2535s.m13523a(C2172d.m11568a(), "tt_reward_feedback"), str3);
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            if (c2161m.m11453a() && C2169d.m11557b(m11456d)) {
                return ((int) (d2 + 0.5d)) - i4 < 10 ? m12037a(String.format(C2535s.m13523a(C2172d.m11568a(), "tt_reward_full_skip"), "0"), str3) : m12037a(String.format(C2535s.m13523a(C2172d.m11568a(), "tt_reward_full_skip"), "00"), str3);
            }
            if (d2 < 10.0d) {
                return m12037a("0S", str3);
            }
            return m12037a("00S", str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return m12037a("| " + C2535s.m13523a(C2172d.m11568a(), "tt_reward_screen_skip_tx"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return m12037a("| " + String.format(C2535s.m13523a(C2172d.m11568a(), "tt_reward_full_skip_count_down"), "00"), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            C2209a.c m12037a = m12037a("| " + C2535s.m13523a(C2172d.m11568a(), "tt_reward_screen_skip_tx"), str3);
            if (C2172d.m11569b()) {
                try {
                    m12037a.f7350b = (float) ((m12037a.f7350b * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                m12037a.f7349a = m12037a.f7350b;
            }
            return m12037a;
        }
        if ("skip".equals(str2)) {
            return m12037a(C2535s.m13523a(C2172d.m11568a(), "tt_reward_screen_skip_tx"), str3);
        }
        if ("timedown".equals(str2)) {
            return m12037a("0.0", str3);
        }
        if ("text_star".equals(str2)) {
            if (C2172d.m11569b() && (d3 < 0.0d || d3 > 5.0d)) {
                return new C2209a.c(0.0f, 0.0f);
            }
            return m12037a("0.0", str3);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return m12037a("Permission list | Privacy policy", str3);
        }
        if ("arrowButton".equals(str2)) {
            return m12037a("Download", str3);
        }
        if ("title".equals(str2)) {
            try {
                return m12039a(str5.replace('\n', ' '), str3, true);
            } catch (Exception unused5) {
            }
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || "source".equals(str2) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2)) {
            return m12037a(str5, str3);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int length = str5.length();
            optDouble = (float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
            float optDouble5 = (float) jSONObject.optDouble("letterSpacing");
            optDouble2 = (float) jSONObject.optDouble("lineHeight");
            optDouble3 = (float) jSONObject.optDouble("maxWidth");
            f2 = (length * (optDouble + optDouble5)) - optDouble5;
            C2528l.m13490e("DynamicBaseWidget", "getDomSizeFromNative letterSpacing==" + optDouble5 + ",lineHeight==" + optDouble2 + ",maxWidth ==" + optDouble3 + ",totalStrLength" + f2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if ("muted".equals(str2)) {
            cVar.f7349a = optDouble;
            cVar.f7350b = optDouble;
            return cVar;
        }
        if ("star".equals(str2)) {
            if (C2172d.m11569b() && (d3 < 0.0d || d3 > 5.0d || i3 != 4)) {
                return new C2209a.c(0.0f, 0.0f);
            }
            C2209a.c m12037a2 = m12037a("str", str3);
            m12037a2.f7349a = optDouble * 5.0f;
            return m12037a2;
        }
        if ("icon".equals(str2)) {
            cVar.f7349a = optDouble;
            cVar.f7350b = optDouble;
            return cVar;
        }
        if (z) {
            int i7 = ((int) (f2 / optDouble3)) + 1;
            if (z2 && i7 >= i2) {
                i7 = i2;
            }
            f3 = (float) (optDouble2 * optDouble * i7 * 1.2d);
        } else {
            float f4 = (float) (optDouble2 * optDouble * 1.2d);
            if (f2 <= optDouble3) {
                optDouble3 = f2;
            }
            f3 = f4;
        }
        cVar.f7349a = optDouble3;
        cVar.f7350b = f3;
        return cVar;
    }

    /* renamed from: a */
    public static String m12041a(String str) {
        String[] split;
        return (TextUtils.isEmpty(str) || (split = str.split("adx:")) == null || split.length < 2) ? "" : split[1];
    }

    /* renamed from: a */
    private static C2209a.c m12036a(C2209a.c cVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            cVar.f7349a = 0.0f;
            cVar.f7350b = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = m12041a(str);
            }
            if (TextUtils.isEmpty(str3)) {
                cVar.f7349a = 0.0f;
                cVar.f7350b = 0.0f;
            } else {
                return m12037a(str3, str2);
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static C2209a.c m12037a(String str, String str2) {
        return m12039a(str, str2, false);
    }

    /* renamed from: a */
    public static C2209a.c m12039a(String str, String str2, boolean z) {
        C2209a.c cVar = new C2209a.c();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] m12042a = m12042a(str, (float) m12043b(str2), z);
            cVar.f7349a = m12042a[0];
            cVar.f7350b = m12042a[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                cVar.f7350b = 0.0f;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return cVar;
    }

    /* renamed from: b */
    public static double m12043b(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    /* renamed from: a */
    public static int[] m12042a(String str, float f2, boolean z) {
        int[] m12045b = m12045b(str, f2, z);
        return new int[]{C2170e.m11562b(C2172d.m11568a(), m12045b[0]), C2170e.m11562b(C2172d.m11568a(), m12045b[1])};
    }

    /* renamed from: b */
    public static int[] m12045b(String str, float f2, boolean z) {
        try {
            TextView textView = new TextView(C2172d.m11568a());
            textView.setTextSize(f2);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    /* renamed from: a */
    public static String m12040a() {
        return f7372b;
    }

    /* renamed from: b */
    public static boolean m12044b() {
        return !TextUtils.isEmpty(f7372b);
    }
}
