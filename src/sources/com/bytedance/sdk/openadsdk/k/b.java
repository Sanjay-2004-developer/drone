package com.bytedance.sdk.openadsdk.k;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.Map;

/* compiled from: TTAdNetDepend.java */
/* loaded from: classes2.dex */
public class b implements com.bytedance.sdk.component.f.c.b {

    /* renamed from: a, reason: collision with root package name */
    public static String f7379a = "sp_multi_ttadnet_config";

    /* renamed from: b, reason: collision with root package name */
    private final Context f7380b;

    @Override // com.bytedance.sdk.component.f.c.b
    public Address a(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public String b() {
        return "pangle_sdk";
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public String c() {
        return DtbConstants.NATIVE_OS_NAME;
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public int d() {
        return BuildConfig.VERSION_CODE;
    }

    public b(Context context) {
        this.f7380b = context;
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public int a() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public String e() {
        return j.a(this.f7380b);
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public String a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.d.a.b(f7379a, str, str2);
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public void a(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(f7379a, entry.getKey(), (Integer) value);
                    } else if (value instanceof Long) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(f7379a, entry.getKey(), (Long) value);
                    } else if (value instanceof Float) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(f7379a, entry.getKey(), (Float) value);
                    } else if (value instanceof Boolean) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(f7379a, entry.getKey(), (Boolean) value);
                    } else if (value instanceof String) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(f7379a, entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.f.c.b
    public String[] f() {
        String[] strArr = {"tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com", "tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com"};
        String M = o.d().M();
        if (!TextUtils.isEmpty(M)) {
            return ("SG".equals(M) || "CN".equals(M)) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
        }
        int p2 = ac.p();
        return (p2 == 2 || p2 == 1) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
    }
}
