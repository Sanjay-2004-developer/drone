package com.bytedance.sdk.openadsdk.p278n;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TrackAdUrlUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a */
/* loaded from: classes2.dex */
public class C3146a {
    /* renamed from: a */
    private static int m18147a(int i2) {
        int i3 = 2;
        if (i2 != 2) {
            i3 = 3;
            if (i2 != 3) {
                i3 = 4;
                if (i2 != 4) {
                    i3 = 5;
                    if (i2 != 5 && i2 != 15) {
                        return -1;
                    }
                }
            }
        }
        return i3;
    }

    /* renamed from: a */
    public static List<String> m18149a(List<String> list, boolean z) {
        String m15949a = C2924j.m15949a(C2985o.m16723a());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(m15949a)) {
                next = next.replace("{UID}", m15949a).replace("__UID__", m15949a);
            }
            if (z) {
                next = m18148a(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String m18148a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e2) {
            C2528l.m13490e("TrackAdUrlUtils", e2.getMessage());
            return str;
        }
    }

    /* renamed from: a */
    public static List<String> m18150a(List<String> list, boolean z, AbstractC2944q abstractC2944q) {
        String m15949a = C2924j.m15949a(C2985o.m16723a());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(m15949a)) {
                next = next.replace("{UID}", m15949a).replace("__UID__", m15949a);
            }
            if (next.contains("__CID__") && abstractC2944q != null && !TextUtils.isEmpty(abstractC2944q.mo16250Y())) {
                next = next.replace("__CID__", abstractC2944q.mo16250Y());
            }
            if (next.contains("__CTYPE__") && abstractC2944q != null) {
                next = next.replace("__CTYPE__", String.valueOf(m18147a(abstractC2944q.mo16304ad())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", C3196a.m18517a().m18519b());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(C3164ac.m18295c()));
            }
            if (z) {
                next = m18148a(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
