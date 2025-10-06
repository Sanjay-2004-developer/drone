package com.bytedance.sdk.openadsdk.core.g.c;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: VastMacroHelper.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f6131a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<b, String> f6132b;

    public c(List<String> list) {
        this.f6131a = list;
        HashMap hashMap = new HashMap();
        this.f6132b = hashMap;
        hashMap.put(b.CACHEBUSTING, b());
    }

    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f6131a) {
            if (!TextUtils.isEmpty(str)) {
                for (b bVar : b.values()) {
                    String str2 = this.f6132b.get(bVar);
                    if (str2 == null) {
                        str2 = "";
                    }
                    str = str.replaceAll("\\[" + bVar.name() + "\\]", str2);
                }
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public c a(com.bytedance.sdk.openadsdk.core.g.a.a aVar) {
        if (aVar != null) {
            this.f6132b.put(b.ERRORCODE, aVar.a());
        }
        return this;
    }

    public c a(long j2) {
        if (j2 >= 0) {
            String b2 = b(j2);
            if (!TextUtils.isEmpty(b2)) {
                this.f6132b.put(b.CONTENTPLAYHEAD, b2);
            }
        }
        return this;
    }

    public c a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, C.UTF8_NAME);
            } catch (Throwable unused) {
            }
            this.f6132b.put(b.ASSETURI, str);
        }
        return this;
    }

    private String b() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    private String b(long j2) {
        return String.format(Locale.getDefault(), "%02d:%02d:%02d.%03d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(j2)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j2) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j2) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j2 % 1000));
    }
}
