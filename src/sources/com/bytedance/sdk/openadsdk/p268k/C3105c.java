package com.bytedance.sdk.openadsdk.p268k;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2333d;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p206f.C2481a;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.p259f.C3066c;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.p269a.C3103c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.util.concurrent.TimeUnit;

/* compiled from: TTNetClient.java */
/* renamed from: com.bytedance.sdk.openadsdk.k.c */
/* loaded from: classes2.dex */
public class C3105c {

    /* renamed from: a */
    private static volatile C3105c f12660a;

    /* renamed from: b */
    private final Context f12661b;

    /* renamed from: c */
    private final C2481a f12662c;

    /* renamed from: d */
    private C3103c f12663d;

    /* renamed from: a */
    public static C3105c m17819a() {
        if (f12660a == null) {
            synchronized (C3105c.class) {
                if (f12660a == null) {
                    f12660a = new C3105c(C2985o.m16723a());
                }
            }
        }
        return f12660a;
    }

    private C3105c(Context context) {
        this.f12661b = context == null ? C2985o.m16723a() : context.getApplicationContext();
        C2481a m13218a = new C2481a.a().m13216a(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).m13219b(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).m13220c(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).m13217a(true).m13218a();
        this.f12662c = m13218a;
        AbstractC2333d mo12317a = m13218a.m13209e().mo12317a();
        if (mo12317a != null) {
            mo12317a.mo12319a(32);
        }
    }

    /* renamed from: b */
    public C2481a m17824b() {
        return this.f12662c;
    }

    /* renamed from: c */
    public C3103c m17825c() {
        m17820d();
        return this.f12663d;
    }

    /* renamed from: a */
    public void m17823a(String str, int i2, int i3, ImageView imageView, AbstractC2944q abstractC2944q) {
        C3067d.m17704a(str).mo12670a(i2).mo12678b(i3).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12668a(C3066c.m17702a(abstractC2944q, str, imageView));
    }

    /* renamed from: a */
    public void m17821a(int i2, final ImageView imageView, final AbstractC2944q abstractC2944q) {
        C3067d.m17704a(abstractC2944q.mo16370f()).mo12670a(i2).mo12678b(i2).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12668a(C3066c.m17702a(abstractC2944q, abstractC2944q.mo16370f(), imageView));
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.k.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (imageView.getDrawable() != null) {
                        Intent intent = new Intent();
                        String mo16374g = abstractC2944q.mo16374g();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(mo16374g));
                        try {
                            C2518b.m13432a(C2985o.m16723a(), intent, null);
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m17822a(C2941n c2941n, ImageView imageView, AbstractC2944q abstractC2944q) {
        if (c2941n == null || TextUtils.isEmpty(c2941n.m16133a()) || imageView == null) {
            return;
        }
        C3067d.m17703a(c2941n).mo12675a(EnumC2414u.BITMAP).mo12668a(C3066c.m17702a(abstractC2944q, c2941n.m16133a(), imageView));
    }

    /* renamed from: d */
    private void m17820d() {
        if (this.f12663d == null) {
            this.f12663d = new C3103c();
        }
    }
}
