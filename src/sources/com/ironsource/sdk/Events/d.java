package com.ironsource.sdk.Events;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class d implements com.ironsource.eventsTracker.c {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, Object> f10841a = new HashMap();

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        String f10842a;

        /* renamed from: b, reason: collision with root package name */
        String f10843b;

        /* renamed from: c, reason: collision with root package name */
        String f10844c;

        /* renamed from: d, reason: collision with root package name */
        Context f10845d;

        /* renamed from: e, reason: collision with root package name */
        String f10846e;

        b a(Context context) {
            this.f10845d = context;
            return this;
        }

        b a(String str) {
            this.f10843b = str;
            return this;
        }

        public d a() {
            return new d(this);
        }

        b b(String str) {
            this.f10844c = str;
            return this;
        }

        b c(String str) {
            this.f10842a = str;
            return this;
        }

        b d(String str) {
            this.f10846e = str;
            return this;
        }
    }

    private d(b bVar) {
        a(bVar);
        a(bVar.f10845d);
    }

    private void a(Context context) {
        f10841a.put(com.ironsource.sdk.constants.b.f11196e, com.ironsource.network.c.b(context));
    }

    private void a(b bVar) {
        Context context = bVar.f10845d;
        com.ironsource.sdk.utils.a b2 = com.ironsource.sdk.utils.a.b(context);
        f10841a.put(com.ironsource.sdk.constants.b.f11200i, SDKUtils.encodeString(b2.e()));
        f10841a.put(com.ironsource.sdk.constants.b.f11201j, SDKUtils.encodeString(b2.f()));
        f10841a.put(com.ironsource.sdk.constants.b.f11202k, Integer.valueOf(b2.a()));
        f10841a.put(com.ironsource.sdk.constants.b.f11203l, SDKUtils.encodeString(b2.d()));
        f10841a.put(com.ironsource.sdk.constants.b.f11204m, SDKUtils.encodeString(b2.c()));
        f10841a.put(com.ironsource.sdk.constants.b.f11195d, SDKUtils.encodeString(context.getPackageName()));
        f10841a.put(com.ironsource.sdk.constants.b.f11197f, SDKUtils.encodeString(bVar.f10843b));
        f10841a.put("sessionid", SDKUtils.encodeString(bVar.f10842a));
        f10841a.put(com.ironsource.sdk.constants.b.f11193b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        f10841a.put(com.ironsource.sdk.constants.b.f11205n, "prod");
        f10841a.put("origin", "n");
        if (TextUtils.isEmpty(bVar.f10846e)) {
            return;
        }
        f10841a.put(com.ironsource.sdk.constants.b.f11199h, SDKUtils.encodeString(bVar.f10846e));
    }

    public static void a(String str) {
        f10841a.put(com.ironsource.sdk.constants.b.f11196e, SDKUtils.encodeString(str));
    }

    @Override // com.ironsource.eventsTracker.c
    public Map<String, Object> a() {
        return f10841a;
    }
}
