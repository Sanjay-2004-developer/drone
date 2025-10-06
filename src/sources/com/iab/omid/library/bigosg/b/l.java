package com.iab.omid.library.bigosg.b;

import android.view.View;
import android.webkit.WebView;
import com.ironsource.sdk.constants.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class l extends b {

    /* renamed from: i, reason: collision with root package name */
    private static final Pattern f8240i = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a, reason: collision with root package name */
    public final c f8241a;

    /* renamed from: c, reason: collision with root package name */
    public com.iab.omid.library.bigosg.g.a f8243c;

    /* renamed from: g, reason: collision with root package name */
    boolean f8247g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f8248h;

    /* renamed from: j, reason: collision with root package name */
    private final d f8249j;

    /* renamed from: k, reason: collision with root package name */
    private com.iab.omid.library.bigosg.f.a f8250k;

    /* renamed from: b, reason: collision with root package name */
    public final List<com.iab.omid.library.bigosg.c.c> f8242b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f8244d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8245e = false;

    /* renamed from: f, reason: collision with root package name */
    public String f8246f = UUID.randomUUID().toString();

    l(c cVar, d dVar) {
        String str;
        Object obj;
        this.f8241a = cVar;
        this.f8249j = dVar;
        d(null);
        this.f8243c = dVar.f8202h == e.HTML ? new com.iab.omid.library.bigosg.g.b(dVar.f8196b) : new com.iab.omid.library.bigosg.g.c(Collections.unmodifiableMap(dVar.f8198d), dVar.f8199e);
        this.f8243c.a();
        com.iab.omid.library.bigosg.c.a.a().f8259a.add(this);
        com.iab.omid.library.bigosg.g.a aVar = this.f8243c;
        com.iab.omid.library.bigosg.c.e a2 = com.iab.omid.library.bigosg.c.e.a();
        WebView c2 = aVar.c();
        JSONObject jSONObject = new JSONObject();
        com.iab.omid.library.bigosg.e.b.a(jSONObject, "impressionOwner", cVar.f8190a);
        if (cVar.f8193d == null || cVar.f8194e == null) {
            str = "videoEventsOwner";
            obj = cVar.f8191b;
        } else {
            com.iab.omid.library.bigosg.e.b.a(jSONObject, "mediaEventsOwner", cVar.f8191b);
            com.iab.omid.library.bigosg.e.b.a(jSONObject, "creativeType", cVar.f8193d);
            str = "impressionType";
            obj = cVar.f8194e;
        }
        com.iab.omid.library.bigosg.e.b.a(jSONObject, str, obj);
        com.iab.omid.library.bigosg.e.b.a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(cVar.f8192c));
        a2.a(c2, a.C0240a.f11074e, jSONObject);
    }

    private com.iab.omid.library.bigosg.c.c c(View view) {
        for (com.iab.omid.library.bigosg.c.c cVar : this.f8242b) {
            if (cVar.f8268a.get() == view) {
                return cVar;
            }
        }
        return null;
    }

    private void d(View view) {
        this.f8250k = new com.iab.omid.library.bigosg.f.a(view);
    }

    @Override // com.iab.omid.library.bigosg.b.b
    public final void a() {
        if (this.f8244d) {
            return;
        }
        this.f8244d = true;
        com.iab.omid.library.bigosg.c.a.a().a(this);
        this.f8243c.a(com.iab.omid.library.bigosg.c.f.a().f8279a);
        this.f8243c.a(this, this.f8249j);
    }

    @Override // com.iab.omid.library.bigosg.b.b
    public final void a(View view) {
        if (this.f8245e) {
            return;
        }
        com.iab.omid.library.bigosg.e.d.a(view, "AdView is null");
        if (e() == view) {
            return;
        }
        d(view);
        this.f8243c.d();
        Collection<l> unmodifiableCollection = Collections.unmodifiableCollection(com.iab.omid.library.bigosg.c.a.a().f8259a);
        if (unmodifiableCollection == null || unmodifiableCollection.size() <= 0) {
            return;
        }
        for (l lVar : unmodifiableCollection) {
            if (lVar != this && lVar.e() == view) {
                lVar.f8250k.clear();
            }
        }
    }

    @Override // com.iab.omid.library.bigosg.b.b
    public final void b() {
        if (this.f8245e) {
            return;
        }
        this.f8250k.clear();
        if (!this.f8245e) {
            this.f8242b.clear();
        }
        this.f8245e = true;
        com.iab.omid.library.bigosg.c.e.a().a(this.f8243c.c(), "finishSession", new Object[0]);
        com.iab.omid.library.bigosg.c.a a2 = com.iab.omid.library.bigosg.c.a.a();
        boolean b2 = a2.b();
        a2.f8259a.remove(this);
        a2.f8260b.remove(this);
        if (b2 && !a2.b()) {
            com.iab.omid.library.bigosg.c.f a3 = com.iab.omid.library.bigosg.c.f.a();
            final com.iab.omid.library.bigosg.h.a a4 = com.iab.omid.library.bigosg.h.a.a();
            com.iab.omid.library.bigosg.h.a.c();
            a4.f8313b.clear();
            com.iab.omid.library.bigosg.h.a.f8308a.post(new Runnable() { // from class: com.iab.omid.library.bigosg.h.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.f8317h.b();
                }
            });
            com.iab.omid.library.bigosg.c.b a5 = com.iab.omid.library.bigosg.c.b.a();
            if (a5.f8262a != null && a5.f8263b != null) {
                a5.f8262a.unregisterReceiver(a5.f8263b);
                a5.f8263b = null;
            }
            a5.f8264c = false;
            a5.f8265d = false;
            a5.f8266e = null;
            com.iab.omid.library.bigosg.a.d dVar = a3.f8280b;
            dVar.f8168a.getContentResolver().unregisterContentObserver(dVar);
        }
        this.f8243c.b();
        this.f8243c = null;
    }

    @Override // com.iab.omid.library.bigosg.b.b
    public final void b(View view) {
        g gVar = g.OTHER;
        if (this.f8245e) {
            return;
        }
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
        if (c(view) == null) {
            this.f8242b.add(new com.iab.omid.library.bigosg.c.c(view, gVar));
        }
    }

    @Override // com.iab.omid.library.bigosg.b.b
    public final String c() {
        return this.f8246f;
    }

    public final void d() {
        if (this.f8248h) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    public final View e() {
        return (View) this.f8250k.get();
    }

    public final boolean f() {
        return this.f8244d && !this.f8245e;
    }

    public final boolean g() {
        return i.NATIVE == this.f8241a.f8190a;
    }
}
