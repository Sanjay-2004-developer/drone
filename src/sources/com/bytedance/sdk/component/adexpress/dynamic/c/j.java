package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.c.a;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LayoutUnitSizeUtils.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<String> f2749a = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));

    /* renamed from: b, reason: collision with root package name */
    private static String f2750b;

    public static a.c a(String str, String str2, String str3, boolean z, boolean z2, int i2, com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, double d2, int i3, double d3, String str4, m mVar) {
        int i4;
        int i5;
        int i6;
        float optDouble;
        float optDouble2;
        float optDouble3;
        float f2;
        float f3;
        String str5 = str;
        String d4 = mVar.d();
        int g2 = mVar.g();
        if (com.bytedance.sdk.component.adexpress.d.b() && i3 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new a.c(0.0f, 0.0f);
        }
        a.c cVar = new a.c();
        if (str5.startsWith("<svg") || f2749a.contains(str2)) {
            try {
                if ("close".equals(str2)) {
                    float optDouble4 = (float) new JSONObject(str3).optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
                    cVar.f2727a = optDouble4;
                    cVar.f2728b = optDouble4;
                    return cVar;
                }
            } catch (Exception unused) {
            }
            cVar.f2727a = 10.0f;
            cVar.f2728b = 10.0f;
            return cVar;
        }
        if ("logo".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.d.b() && ((!TextUtils.isEmpty(str) && str5.contains("adx:")) || b())) {
                if (b()) {
                    return a(cVar, str5, str3, f2750b);
                }
                return a(cVar, str5, str3, "");
            }
            cVar.f2727a = "union".equals(str5) ? 10.0f : 20.0f;
            cVar.f2728b = 10.0f;
            if (com.bytedance.sdk.component.adexpress.d.b()) {
                String str6 = str2 + str5;
                float b2 = (float) b(str3);
                if (str6.contains("logoad")) {
                    return a(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_logo_en"), str3);
                }
                cVar.f2728b = b2;
            }
            return cVar;
        }
        if ("development-name".equals(str2)) {
            str5 = s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_text_privacy_development") + str5;
        }
        if ("app-version".equals(str2)) {
            StringBuilder sb = new StringBuilder();
            i4 = g2;
            sb.append(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_text_privacy_app_version"));
            sb.append(str5);
            str5 = sb.toString();
        } else {
            i4 = g2;
        }
        if ("score-count".equals(str2)) {
            try {
                i5 = Integer.parseInt(str5);
            } catch (NumberFormatException unused2) {
                i5 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.d.b() && i5 < 0) {
                return new a.c(0.0f, 0.0f);
            }
            return a("(" + String.format(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_comment_num"), Integer.valueOf(i5)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i6 = Integer.parseInt(str5);
            } catch (NumberFormatException unused3) {
                i6 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.d.b() && i6 < 0) {
                return new a.c(0.0f, 0.0f);
            }
            return a("(" + String.format(new DecimalFormat("###,###,###").format(i6), Integer.valueOf(i6)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2)) {
            if (com.bytedance.sdk.component.adexpress.d.b()) {
                a.c cVar2 = new a.c();
                float b3 = (float) b(str3);
                cVar2.f2727a = b3;
                cVar2.f2728b = b3;
                return cVar2;
            }
            return a(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_feedback"), str3);
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            if (mVar.a() && com.bytedance.sdk.component.adexpress.c.d.b(d4)) {
                return ((int) (d2 + 0.5d)) - i4 < 10 ? a(String.format(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_full_skip"), "0"), str3) : a(String.format(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_full_skip"), "00"), str3);
            }
            if (d2 < 10.0d) {
                return a("0S", str3);
            }
            return a("00S", str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return a("| " + s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_screen_skip_tx"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return a("| " + String.format(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_full_skip_count_down"), "00"), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            a.c a2 = a("| " + s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_screen_skip_tx"), str3);
            if (com.bytedance.sdk.component.adexpress.d.b()) {
                try {
                    a2.f2728b = (float) ((a2.f2728b * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                a2.f2727a = a2.f2728b;
            }
            return a2;
        }
        if ("skip".equals(str2)) {
            return a(s.a(com.bytedance.sdk.component.adexpress.d.a(), "tt_reward_screen_skip_tx"), str3);
        }
        if ("timedown".equals(str2)) {
            return a("0.0", str3);
        }
        if ("text_star".equals(str2)) {
            if (com.bytedance.sdk.component.adexpress.d.b() && (d3 < 0.0d || d3 > 5.0d)) {
                return new a.c(0.0f, 0.0f);
            }
            return a("0.0", str3);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return a("Permission list | Privacy policy", str3);
        }
        if ("arrowButton".equals(str2)) {
            return a("Download", str3);
        }
        if ("title".equals(str2)) {
            try {
                return a(str5.replace('\n', ' '), str3, true);
            } catch (Exception unused5) {
            }
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || "source".equals(str2) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2)) {
            return a(str5, str3);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int length = str5.length();
            optDouble = (float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
            float optDouble5 = (float) jSONObject.optDouble("letterSpacing");
            optDouble2 = (float) jSONObject.optDouble("lineHeight");
            optDouble3 = (float) jSONObject.optDouble("maxWidth");
            f2 = (length * (optDouble + optDouble5)) - optDouble5;
            l.e("DynamicBaseWidget", "getDomSizeFromNative letterSpacing==" + optDouble5 + ",lineHeight==" + optDouble2 + ",maxWidth ==" + optDouble3 + ",totalStrLength" + f2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if ("muted".equals(str2)) {
            cVar.f2727a = optDouble;
            cVar.f2728b = optDouble;
            return cVar;
        }
        if ("star".equals(str2)) {
            if (com.bytedance.sdk.component.adexpress.d.b() && (d3 < 0.0d || d3 > 5.0d || i3 != 4)) {
                return new a.c(0.0f, 0.0f);
            }
            a.c a3 = a("str", str3);
            a3.f2727a = optDouble * 5.0f;
            return a3;
        }
        if ("icon".equals(str2)) {
            cVar.f2727a = optDouble;
            cVar.f2728b = optDouble;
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
        cVar.f2727a = optDouble3;
        cVar.f2728b = f3;
        return cVar;
    }

    public static String a(String str) {
        String[] split;
        return (TextUtils.isEmpty(str) || (split = str.split("adx:")) == null || split.length < 2) ? "" : split[1];
    }

    private static a.c a(a.c cVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            cVar.f2727a = 0.0f;
            cVar.f2728b = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = a(str);
            }
            if (TextUtils.isEmpty(str3)) {
                cVar.f2727a = 0.0f;
                cVar.f2728b = 0.0f;
            } else {
                return a(str3, str2);
            }
        }
        return cVar;
    }

    public static a.c a(String str, String str2) {
        return a(str, str2, false);
    }

    public static a.c a(String str, String str2, boolean z) {
        a.c cVar = new a.c();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] a2 = a(str, (float) b(str2), z);
            cVar.f2727a = a2[0];
            cVar.f2728b = a2[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                cVar.f2728b = 0.0f;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return cVar;
    }

    public static double b(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] a(String str, float f2, boolean z) {
        int[] b2 = b(str, f2, z);
        return new int[]{com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), b2[0]), com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), b2[1])};
    }

    public static int[] b(String str, float f2, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.d.a());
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

    public static String a() {
        return f2750b;
    }

    public static boolean b() {
        return !TextUtils.isEmpty(f2750b);
    }
}
