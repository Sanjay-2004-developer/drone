package com.bytedance.sdk.openadsdk.core.g.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.List;
import org.json.JSONObject;

/* compiled from: VastXmlParser.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public int f6058a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f6059b;

    /* renamed from: c, reason: collision with root package name */
    protected int f6060c;

    /* renamed from: d, reason: collision with root package name */
    protected double f6061d;

    /* renamed from: e, reason: collision with root package name */
    public int f6062e;

    /* renamed from: f, reason: collision with root package name */
    public a f6063f;

    /* compiled from: VastXmlParser.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f6064a;

        /* renamed from: b, reason: collision with root package name */
        public int f6065b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f6066c;
    }

    public abstract com.bytedance.sdk.openadsdk.core.g.a a(String str, List<c> list);

    public b(Context context, int i2, int i3) {
        this.f6060c = 0;
        this.f6061d = 0.0d;
        if (i3 > 0 && i2 > 0) {
            this.f6061d = i2 / i3;
        }
        float e2 = ad.e(context);
        if (e2 != 0.0f && i2 > 0) {
            this.f6060c = (int) (i2 / e2);
        }
        this.f6059b = context.getApplicationContext();
    }

    protected void a(Exception exc, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i2);
            com.bytedance.sdk.openadsdk.j.b.a().a("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    protected boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    protected String b(String str, List<c> list) {
        String str2;
        com.bytedance.sdk.component.f.b a2;
        int i2 = this.f6058a;
        if (i2 >= 5) {
            return null;
        }
        this.f6058a = i2 + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.f.b.b c2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
            c2.a(str);
            a2 = c2.a();
            str2 = a2.d();
        } catch (Exception e2) {
            e = e2;
            str2 = null;
        }
        try {
            a2.a();
        } catch (Exception e3) {
            e = e3;
            a(e, 0);
            if (!list.isEmpty()) {
                c.b(list, com.bytedance.sdk.openadsdk.core.g.a.a.WRAPPER_TIMEOUT, -1L, null);
            }
            return str2;
        }
        return str2;
    }
}
