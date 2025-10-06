package com.bytedance.sdk.openadsdk.k;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.b.a.d;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.f.a;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.concurrent.TimeUnit;

/* compiled from: TTNetClient.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f7381a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f7382b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bytedance.sdk.component.f.a f7383c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.k.a.c f7384d;

    public static c a() {
        if (f7381a == null) {
            synchronized (c.class) {
                if (f7381a == null) {
                    f7381a = new c(o.a());
                }
            }
        }
        return f7381a;
    }

    private c(Context context) {
        this.f7382b = context == null ? o.a() : context.getApplicationContext();
        com.bytedance.sdk.component.f.a a2 = new a.C0124a().a(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).b(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).c(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).a(true).a();
        this.f7383c = a2;
        d a3 = a2.e().a();
        if (a3 != null) {
            a3.a(32);
        }
    }

    public com.bytedance.sdk.component.f.a b() {
        return this.f7383c;
    }

    public com.bytedance.sdk.openadsdk.k.a.c c() {
        d();
        return this.f7384d;
    }

    public void a(String str, int i2, int i3, ImageView imageView, q qVar) {
        com.bytedance.sdk.openadsdk.f.d.a(str).a(i2).b(i3).d(ad.d(o.a())).c(ad.c(o.a())).a(u.BITMAP).a(com.bytedance.sdk.openadsdk.f.c.a(qVar, str, imageView));
    }

    public void a(int i2, final ImageView imageView, final q qVar) {
        com.bytedance.sdk.openadsdk.f.d.a(qVar.f()).a(i2).b(i2).d(ad.d(o.a())).c(ad.c(o.a())).a(u.BITMAP).a(com.bytedance.sdk.openadsdk.f.c.a(qVar, qVar.f(), imageView));
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.k.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (imageView.getDrawable() != null) {
                        Intent intent = new Intent();
                        String g2 = qVar.g();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(g2));
                        try {
                            com.bytedance.sdk.component.utils.b.a(o.a(), intent, null);
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    public void a(n nVar, ImageView imageView, q qVar) {
        if (nVar == null || TextUtils.isEmpty(nVar.a()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.f.d.a(nVar).a(u.BITMAP).a(com.bytedance.sdk.openadsdk.f.c.a(qVar, nVar.a(), imageView));
    }

    private void d() {
        if (this.f7384d == null) {
            this.f7384d = new com.bytedance.sdk.openadsdk.k.a.c();
        }
    }
}
