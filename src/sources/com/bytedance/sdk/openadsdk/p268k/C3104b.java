package com.bytedance.sdk.openadsdk.p268k;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.Map;

/* compiled from: TTAdNetDepend.java */
/* renamed from: com.bytedance.sdk.openadsdk.k.b */
/* loaded from: classes2.dex */
public class C3104b implements InterfaceC2489b {

    /* renamed from: a */
    public static String f12658a = "sp_multi_ttadnet_config";

    /* renamed from: b */
    private final Context f12659b;

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: a */
    public Address mo13294a(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: b */
    public String mo13297b() {
        return "pangle_sdk";
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: c */
    public String mo13298c() {
        return DtbConstants.NATIVE_OS_NAME;
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: d */
    public int mo13299d() {
        return BuildConfig.VERSION_CODE;
    }

    public C3104b(Context context) {
        this.f12659b = context;
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: a */
    public int mo13293a() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: e */
    public String mo13300e() {
        return C2924j.m15949a(this.f12659b);
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: a */
    public String mo13295a(Context context, String str, String str2) {
        return C3141a.m18112b(f12658a, str, str2);
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: a */
    public void mo13296a(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        C3141a.m18104a(f12658a, entry.getKey(), (Integer) value);
                    } else if (value instanceof Long) {
                        C3141a.m18105a(f12658a, entry.getKey(), (Long) value);
                    } else if (value instanceof Float) {
                        C3141a.m18103a(f12658a, entry.getKey(), (Float) value);
                    } else if (value instanceof Boolean) {
                        C3141a.m18102a(f12658a, entry.getKey(), (Boolean) value);
                    } else if (value instanceof String) {
                        C3141a.m18106a(f12658a, entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b
    /* renamed from: f */
    public String[] mo13301f() {
        String[] strArr = {"tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com", "tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com"};
        String mo16845M = C2985o.m16727d().mo16845M();
        if (!TextUtils.isEmpty(mo16845M)) {
            return ("SG".equals(mo16845M) || "CN".equals(mo16845M)) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
        }
        int m18335p = C3164ac.m18335p();
        return (m18335p == 2 || m18335p == 1) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
    }
}
