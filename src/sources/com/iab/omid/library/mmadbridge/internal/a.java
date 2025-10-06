package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import com.iab.omid.library.mmadbridge.internal.d;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements d.a {

    /* renamed from: f, reason: collision with root package name */
    private static a f8626f = new a(new d());

    /* renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.mmadbridge.utils.f f8627a = new com.iab.omid.library.mmadbridge.utils.f();

    /* renamed from: b, reason: collision with root package name */
    private Date f8628b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8629c;

    /* renamed from: d, reason: collision with root package name */
    private d f8630d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8631e;

    private a(d dVar) {
        this.f8630d = dVar;
    }

    public static a a() {
        return f8626f;
    }

    private void c() {
        if (!this.f8629c || this.f8628b == null) {
            return;
        }
        Iterator<com.iab.omid.library.mmadbridge.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public void a(Context context) {
        if (this.f8629c) {
            return;
        }
        this.f8630d.a(context);
        this.f8630d.a(this);
        this.f8630d.e();
        this.f8631e = this.f8630d.c();
        this.f8629c = true;
    }

    @Override // com.iab.omid.library.mmadbridge.internal.d.a
    public void a(boolean z) {
        if (!this.f8631e && z) {
            d();
        }
        this.f8631e = z;
    }

    public Date b() {
        Date date = this.f8628b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a2 = this.f8627a.a();
        Date date = this.f8628b;
        if (date == null || a2.after(date)) {
            this.f8628b = a2;
            c();
        }
    }
}
