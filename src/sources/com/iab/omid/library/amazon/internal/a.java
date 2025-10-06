package com.iab.omid.library.amazon.internal;

import android.content.Context;
import com.iab.omid.library.amazon.internal.d;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements d.a {

    /* renamed from: f, reason: collision with root package name */
    private static a f7942f = new a(new d());

    /* renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.amazon.utils.f f7943a = new com.iab.omid.library.amazon.utils.f();

    /* renamed from: b, reason: collision with root package name */
    private Date f7944b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7945c;

    /* renamed from: d, reason: collision with root package name */
    private d f7946d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7947e;

    private a(d dVar) {
        this.f7946d = dVar;
    }

    public static a a() {
        return f7942f;
    }

    private void c() {
        if (!this.f7945c || this.f7944b == null) {
            return;
        }
        Iterator<com.iab.omid.library.amazon.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public void a(Context context) {
        if (this.f7945c) {
            return;
        }
        this.f7946d.a(context);
        this.f7946d.a(this);
        this.f7946d.e();
        this.f7947e = this.f7946d.c();
        this.f7945c = true;
    }

    @Override // com.iab.omid.library.amazon.internal.d.a
    public void a(boolean z) {
        if (!this.f7947e && z) {
            d();
        }
        this.f7947e = z;
    }

    public Date b() {
        Date date = this.f7944b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a2 = this.f7943a.a();
        Date date = this.f7944b;
        if (date == null || a2.after(date)) {
            this.f7944b = a2;
            c();
        }
    }
}
