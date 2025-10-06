package com.bytedance.sdk.openadsdk.core.p246g.p250c;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.EnumC2899a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: VastMacroHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.c.c */
/* loaded from: classes2.dex */
public class C2913c {

    /* renamed from: a */
    private final List<String> f11085a;

    /* renamed from: b */
    private final Map<EnumC2912b, String> f11086b;

    public C2913c(List<String> list) {
        this.f11085a = list;
        HashMap hashMap = new HashMap();
        this.f11086b = hashMap;
        hashMap.put(EnumC2912b.CACHEBUSTING, m15784b());
    }

    /* renamed from: a */
    public List<String> m15789a() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f11085a) {
            if (!TextUtils.isEmpty(str)) {
                for (EnumC2912b enumC2912b : EnumC2912b.values()) {
                    String str2 = this.f11086b.get(enumC2912b);
                    if (str2 == null) {
                        str2 = "";
                    }
                    str = str.replaceAll("\\[" + enumC2912b.name() + "\\]", str2);
                }
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public C2913c m15787a(EnumC2899a enumC2899a) {
        if (enumC2899a != null) {
            this.f11086b.put(EnumC2912b.ERRORCODE, enumC2899a.m15709a());
        }
        return this;
    }

    /* renamed from: a */
    public C2913c m15786a(long j2) {
        if (j2 >= 0) {
            String m15785b = m15785b(j2);
            if (!TextUtils.isEmpty(m15785b)) {
                this.f11086b.put(EnumC2912b.CONTENTPLAYHEAD, m15785b);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2913c m15788a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, C7963C.UTF8_NAME);
            } catch (Throwable unused) {
            }
            this.f11086b.put(EnumC2912b.ASSETURI, str);
        }
        return this;
    }

    /* renamed from: b */
    private String m15784b() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    /* renamed from: b */
    private String m15785b(long j2) {
        return String.format(Locale.getDefault(), "%02d:%02d:%02d.%03d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(j2)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j2) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j2) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j2 % 1000));
    }
}
