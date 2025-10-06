package com.bytedance.sdk.openadsdk.core.p246g.p247a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.util.List;
import org.json.JSONObject;

/* compiled from: VastXmlParser.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.b */
/* loaded from: classes2.dex */
public abstract class AbstractC2905b {

    /* renamed from: a */
    public int f11012a;

    /* renamed from: b */
    protected final Context f11013b;

    /* renamed from: c */
    protected int f11014c;

    /* renamed from: d */
    protected double f11015d;

    /* renamed from: e */
    public int f11016e;

    /* renamed from: f */
    public a f11017f;

    /* compiled from: VastXmlParser.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.a.b$a */
    public static class a {

        /* renamed from: a */
        public int f11018a;

        /* renamed from: b */
        public int f11019b;

        /* renamed from: c */
        public boolean f11020c;
    }

    /* renamed from: a */
    public abstract C2898a mo15732a(String str, List<C2909c> list);

    public AbstractC2905b(Context context, int i2, int i3) {
        this.f11014c = 0;
        this.f11015d = 0.0d;
        if (i3 > 0 && i2 > 0) {
            this.f11015d = i2 / i3;
        }
        float m18390e = C3165ad.m18390e(context);
        if (m18390e != 0.0f && i2 > 0) {
            this.f11014c = (int) (i2 / m18390e);
        }
        this.f11013b = context.getApplicationContext();
    }

    /* renamed from: a */
    protected void m15736a(Exception exc, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i2);
            C3095b.m17787a().m17799a("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    protected boolean m15737a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    /* renamed from: b */
    protected String m15738b(String str, List<C2909c> list) {
        String str2;
        C2483b m13243a;
        int i2 = this.f11012a;
        if (i2 >= 5) {
            return null;
        }
        this.f11012a = i2 + 1;
        if (str == null) {
            return null;
        }
        try {
            C2485b m13207c = C3105c.m17819a().m17824b().m13207c();
            m13207c.m13248a(str);
            m13243a = m13207c.m13243a();
            str2 = m13243a.m13227d();
        } catch (Exception e2) {
            e = e2;
            str2 = null;
        }
        try {
            m13243a.m13221a();
        } catch (Exception e3) {
            e = e3;
            m15736a(e, 0);
            if (!list.isEmpty()) {
                C2909c.m15761b(list, EnumC2899a.WRAPPER_TIMEOUT, -1L, null);
            }
            return str2;
        }
        return str2;
    }
}
