package com.mbridge.msdk.foundation.same.net.p352h;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.same.net.p348d.C7641a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonRequestParams.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.h.d */
/* loaded from: classes3.dex */
public final class C7663d {

    /* renamed from: a */
    public static String f20788a = "a";

    /* renamed from: b */
    public static String f20789b = "d";

    /* renamed from: c */
    public static String f20790c = "e";

    /* renamed from: d */
    public static String f20791d = "f";

    /* renamed from: e */
    public static String f20792e = "g";

    /* renamed from: f */
    public static String f20793f = "h";

    /* renamed from: g */
    public static String f20794g = "i";

    /* renamed from: h */
    public static String f20795h = "coppa";

    /* renamed from: i */
    private static final String f20796i = "d";

    /* renamed from: j */
    private Map<String, String> f20797j = new LinkedHashMap();

    /* renamed from: k */
    private Map<String, C7641a> f20798k = new LinkedHashMap();

    /* renamed from: a */
    public final void m25843a(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        this.f20797j.put(str, str2);
    }

    /* renamed from: a */
    public final String m25841a() {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : this.f20797j.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append(URLEncoder.encode(entry.getKey(), C7963C.UTF8_NAME));
                sb.append(C7198a.i.f17663b);
                sb.append(URLEncoder.encode(entry.getValue(), C7963C.UTF8_NAME));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public final void m25842a(String str) {
        this.f20797j.remove(str);
        this.f20798k.remove(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(28);
        try {
            for (Map.Entry<String, String> entry : this.f20797j.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append(URLEncoder.encode(entry.getKey(), C7963C.UTF8_NAME));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), C7963C.UTF8_NAME));
            }
            for (Map.Entry<String, C7641a> entry2 : this.f20798k.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append(URLEncoder.encode(entry2.getKey(), C7963C.UTF8_NAME));
                sb.append('=');
                sb.append(URLEncoder.encode("FILE_NAME_" + entry2.getValue().m25794a().getName(), C7963C.UTF8_NAME));
            }
        } catch (UnsupportedEncodingException e2) {
            C7712aa.m26198d(f20796i, e2.getMessage());
        }
        return sb.toString();
    }

    /* renamed from: b */
    public final JSONObject m25844b() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.f20797j.entrySet()) {
                jSONObject.put(URLEncoder.encode(entry.getKey(), C7963C.UTF8_NAME), URLEncoder.encode(entry.getValue(), C7963C.UTF8_NAME));
            }
            for (Map.Entry<String, C7641a> entry2 : this.f20798k.entrySet()) {
                jSONObject.put(URLEncoder.encode(entry2.getKey(), C7963C.UTF8_NAME), URLEncoder.encode("FILE_NAME_" + entry2.getValue().m25794a().getName(), C7963C.UTF8_NAME));
            }
        } catch (UnsupportedEncodingException unused) {
        } catch (JSONException e2) {
            C7712aa.m26198d(f20796i, e2.getMessage());
        }
        return jSONObject;
    }

    /* renamed from: c */
    public final Map<String, String> m25845c() {
        return this.f20797j;
    }
}
