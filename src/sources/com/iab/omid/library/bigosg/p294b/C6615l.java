package com.iab.omid.library.bigosg.p294b;

import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.bigosg.p293a.C6597d;
import com.iab.omid.library.bigosg.p296c.C6617a;
import com.iab.omid.library.bigosg.p296c.C6618b;
import com.iab.omid.library.bigosg.p296c.C6619c;
import com.iab.omid.library.bigosg.p296c.C6621e;
import com.iab.omid.library.bigosg.p296c.C6622f;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6630d;
import com.iab.omid.library.bigosg.p299f.C6632a;
import com.iab.omid.library.bigosg.p300g.AbstractC6634a;
import com.iab.omid.library.bigosg.p300g.C6635b;
import com.iab.omid.library.bigosg.p300g.C6636c;
import com.iab.omid.library.bigosg.p301h.C6637a;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.b.l */
/* loaded from: classes3.dex */
public final class C6615l extends AbstractC6605b {

    /* renamed from: i */
    private static final Pattern f13932i = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    public final C6606c f13933a;

    /* renamed from: c */
    public AbstractC6634a f13935c;

    /* renamed from: g */
    boolean f13939g;

    /* renamed from: h */
    public boolean f13940h;

    /* renamed from: j */
    private final C6607d f13941j;

    /* renamed from: k */
    private C6632a f13942k;

    /* renamed from: b */
    public final List<C6619c> f13934b = new ArrayList();

    /* renamed from: d */
    public boolean f13936d = false;

    /* renamed from: e */
    public boolean f13937e = false;

    /* renamed from: f */
    public String f13938f = UUID.randomUUID().toString();

    C6615l(C6606c c6606c, C6607d c6607d) {
        String str;
        Object obj;
        this.f13933a = c6606c;
        this.f13941j = c6607d;
        m19473d(null);
        this.f13935c = c6607d.f13894h == EnumC6608e.HTML ? new C6635b(c6607d.f13888b) : new C6636c(Collections.unmodifiableMap(c6607d.f13890d), c6607d.f13891e);
        this.f13935c.mo19529a();
        C6617a.m19483a().f13951a.add(this);
        AbstractC6634a abstractC6634a = this.f13935c;
        C6621e m19493a = C6621e.m19493a();
        WebView m19537c = abstractC6634a.m19537c();
        JSONObject jSONObject = new JSONObject();
        C6628b.m19513a(jSONObject, "impressionOwner", c6606c.f13882a);
        if (c6606c.f13885d == null || c6606c.f13886e == null) {
            str = "videoEventsOwner";
            obj = c6606c.f13883b;
        } else {
            C6628b.m19513a(jSONObject, "mediaEventsOwner", c6606c.f13883b);
            C6628b.m19513a(jSONObject, "creativeType", c6606c.f13885d);
            str = "impressionType";
            obj = c6606c.f13886e;
        }
        C6628b.m19513a(jSONObject, str, obj);
        C6628b.m19513a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(c6606c.f13884c));
        m19493a.m19500a(m19537c, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: c */
    private C6619c m19472c(View view) {
        for (C6619c c6619c : this.f13934b) {
            if (c6619c.f13960a.get() == view) {
                return c6619c;
            }
        }
        return null;
    }

    /* renamed from: d */
    private void m19473d(View view) {
        this.f13942k = new C6632a(view);
    }

    @Override // com.iab.omid.library.bigosg.p294b.AbstractC6605b
    /* renamed from: a */
    public final void mo19465a() {
        if (this.f13936d) {
            return;
        }
        this.f13936d = true;
        C6617a.m19483a().m19484a(this);
        this.f13935c.m19530a(C6622f.m19502a().f13971a);
        this.f13935c.mo19532a(this, this.f13941j);
    }

    @Override // com.iab.omid.library.bigosg.p294b.AbstractC6605b
    /* renamed from: a */
    public final void mo19466a(View view) {
        if (this.f13937e) {
            return;
        }
        C6630d.m19521a(view, "AdView is null");
        if (m19475e() == view) {
            return;
        }
        m19473d(view);
        this.f13935c.m19538d();
        Collection<C6615l> unmodifiableCollection = Collections.unmodifiableCollection(C6617a.m19483a().f13951a);
        if (unmodifiableCollection == null || unmodifiableCollection.size() <= 0) {
            return;
        }
        for (C6615l c6615l : unmodifiableCollection) {
            if (c6615l != this && c6615l.m19475e() == view) {
                c6615l.f13942k.clear();
            }
        }
    }

    @Override // com.iab.omid.library.bigosg.p294b.AbstractC6605b
    /* renamed from: b */
    public final void mo19467b() {
        if (this.f13937e) {
            return;
        }
        this.f13942k.clear();
        if (!this.f13937e) {
            this.f13934b.clear();
        }
        this.f13937e = true;
        C6621e.m19493a().m19500a(this.f13935c.m19537c(), "finishSession", new Object[0]);
        C6617a m19483a = C6617a.m19483a();
        boolean m19485b = m19483a.m19485b();
        m19483a.f13951a.remove(this);
        m19483a.f13952b.remove(this);
        if (m19485b && !m19483a.m19485b()) {
            C6622f m19502a = C6622f.m19502a();
            final C6637a m19539a = C6637a.m19539a();
            C6637a.m19545c();
            m19539a.f14005b.clear();
            C6637a.f14000a.post(new Runnable() { // from class: com.iab.omid.library.bigosg.h.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C6637a.this.f14009h.m19558b();
                }
            });
            C6618b m19486a = C6618b.m19486a();
            if (m19486a.f13954a != null && m19486a.f13955b != null) {
                m19486a.f13954a.unregisterReceiver(m19486a.f13955b);
                m19486a.f13955b = null;
            }
            m19486a.f13956c = false;
            m19486a.f13957d = false;
            m19486a.f13958e = null;
            C6597d c6597d = m19502a.f13972b;
            c6597d.f13860a.getContentResolver().unregisterContentObserver(c6597d);
        }
        this.f13935c.mo19536b();
        this.f13935c = null;
    }

    @Override // com.iab.omid.library.bigosg.p294b.AbstractC6605b
    /* renamed from: b */
    public final void mo19468b(View view) {
        EnumC6610g enumC6610g = EnumC6610g.OTHER;
        if (this.f13937e) {
            return;
        }
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
        if (m19472c(view) == null) {
            this.f13934b.add(new C6619c(view, enumC6610g));
        }
    }

    @Override // com.iab.omid.library.bigosg.p294b.AbstractC6605b
    /* renamed from: c */
    public final String mo19469c() {
        return this.f13938f;
    }

    /* renamed from: d */
    public final void m19474d() {
        if (this.f13940h) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: e */
    public final View m19475e() {
        return (View) this.f13942k.get();
    }

    /* renamed from: f */
    public final boolean m19476f() {
        return this.f13936d && !this.f13937e;
    }

    /* renamed from: g */
    public final boolean m19477g() {
        return EnumC6612i.NATIVE == this.f13933a.f13882a;
    }
}
