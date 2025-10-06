package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2734l;
import java.util.Map;

/* compiled from: OpenUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.p */
/* loaded from: classes2.dex */
public class C3181p {
    /* renamed from: a */
    public static void m18446a(Activity activity, String str, final AbstractC2944q abstractC2944q, final String str2) {
        if (!m18448a(activity, str)) {
            C2703c.m14209a(abstractC2944q, str2, 0, 7, false);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        final int m18287b = C3164ac.m18287b(activity, intent);
        C2518b.m13432a(activity, intent, new C2518b.a() { // from class: com.bytedance.sdk.openadsdk.utils.p.1
            @Override // com.bytedance.sdk.component.utils.C2518b.a
            /* renamed from: a */
            public void mo13433a() {
                C2703c.m14209a(AbstractC2944q.this, str2, m18287b, 0, true);
            }

            @Override // com.bytedance.sdk.component.utils.C2518b.a
            /* renamed from: a */
            public void mo13434a(Throwable th) {
                C2703c.m14210a(AbstractC2944q.this, str2, m18287b, 6, false, th.toString());
            }
        });
    }

    /* renamed from: b */
    public static boolean m18449b(Activity activity, String str, AbstractC2944q abstractC2944q, String str2) {
        if (!m18448a(activity, str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(parse);
        C2703c.m14223a(abstractC2944q, str2, "open_url_app", (Map<String, Object>) null);
        try {
            activity.startActivity(intent);
            C2734l.m14419a().m14425a(abstractC2944q, str2);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m18448a(Activity activity, String str) {
        return m18447a(activity) && !TextUtils.isEmpty(str);
    }

    /* renamed from: a */
    public static boolean m18447a(Activity activity) {
        if (activity == null || activity.isDestroyed()) {
            return false;
        }
        return !activity.isFinishing();
    }
}
