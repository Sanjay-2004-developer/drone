package com.iab.omid.library.vungle.adsession;

import android.view.View;
import com.iab.omid.library.vungle.internal.C6794a;
import com.iab.omid.library.vungle.internal.C6796c;
import com.iab.omid.library.vungle.internal.C6798e;
import com.iab.omid.library.vungle.internal.C6801h;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.publisher.C6807a;
import com.iab.omid.library.vungle.publisher.C6808b;
import com.iab.omid.library.vungle.utils.C6815g;
import com.iab.omid.library.vungle.weakreference.C6829a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.adsession.a */
/* loaded from: classes3.dex */
public class C6786a extends AdSession {

    /* renamed from: l */
    private static final Pattern f14414l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final AdSessionContext f14415a;

    /* renamed from: b */
    private final AdSessionConfiguration f14416b;

    /* renamed from: d */
    private C6829a f14418d;

    /* renamed from: e */
    private AdSessionStatePublisher f14419e;

    /* renamed from: i */
    private boolean f14423i;

    /* renamed from: j */
    private boolean f14424j;

    /* renamed from: k */
    private PossibleObstructionListener f14425k;

    /* renamed from: c */
    private final List<C6798e> f14417c = new ArrayList();

    /* renamed from: f */
    private boolean f14420f = false;

    /* renamed from: g */
    private boolean f14421g = false;

    /* renamed from: h */
    private final String f14422h = UUID.randomUUID().toString();

    C6786a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f14416b = adSessionConfiguration;
        this.f14415a = adSessionContext;
        m20270d(null);
        this.f14419e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6807a(adSessionContext.getWebView()) : new C6808b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f14419e.mo20391i();
        C6796c.m20314c().m20316a(this);
        this.f14419e.m20372a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m20264a() {
        if (this.f14423i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: a */
    private static void m20265a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: a */
    private void m20266a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f14414l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private C6798e m20267b(View view) {
        for (C6798e c6798e : this.f14417c) {
            if (c6798e.m20331c().get() == view) {
                return c6798e;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m20268b() {
        if (this.f14424j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: c */
    private void m20269c(View view) {
        Collection<C6786a> m20317b = C6796c.m20314c().m20317b();
        if (m20317b == null || m20317b.isEmpty()) {
            return;
        }
        for (C6786a c6786a : m20317b) {
            if (c6786a != this && c6786a.m20273c() == view) {
                c6786a.f14418d.clear();
            }
        }
    }

    /* renamed from: d */
    private void m20270d(View view) {
        this.f14418d = new C6829a(view);
    }

    /* renamed from: a */
    public void m20271a(List<C6829a> list) {
        if (m20275e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6829a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f14425k.onPossibleObstructionsDetected(this.f14422h, arrayList);
        }
    }

    /* renamed from: a */
    void m20272a(JSONObject jSONObject) {
        m20268b();
        getAdSessionStatePublisher().m20381a(jSONObject);
        this.f14424j = true;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f14421g) {
            return;
        }
        m20265a(view);
        m20266a(str);
        if (m20267b(view) == null) {
            this.f14417c.add(new C6798e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: c */
    public View m20273c() {
        return this.f14418d.get();
    }

    /* renamed from: d */
    public List<C6798e> m20274d() {
        return this.f14417c;
    }

    /* renamed from: e */
    public boolean m20275e() {
        return this.f14425k != null;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f14421g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6815g.m20431a(errorType, "Error type is null");
        C6815g.m20433a(str, "Message is null");
        getAdSessionStatePublisher().m20373a(errorType, str);
    }

    /* renamed from: f */
    public boolean m20276f() {
        return this.f14420f && !this.f14421g;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void finish() {
        if (this.f14421g) {
            return;
        }
        this.f14418d.clear();
        removeAllFriendlyObstructions();
        this.f14421g = true;
        getAdSessionStatePublisher().m20388f();
        C6796c.m20314c().m20318b(this);
        getAdSessionStatePublisher().mo20383b();
        this.f14419e = null;
        this.f14425k = null;
    }

    /* renamed from: g */
    public boolean m20277g() {
        return this.f14421g;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public String getAdSessionId() {
        return this.f14422h;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f14419e;
    }

    /* renamed from: h */
    public boolean m20278h() {
        return this.f14416b.isNativeImpressionOwner();
    }

    /* renamed from: i */
    public boolean m20279i() {
        return this.f14416b.isNativeMediaEventsOwner();
    }

    /* renamed from: j */
    public boolean m20280j() {
        return this.f14420f;
    }

    /* renamed from: k */
    void m20281k() {
        m20264a();
        getAdSessionStatePublisher().m20389g();
        this.f14423i = true;
    }

    /* renamed from: l */
    void m20282l() {
        m20268b();
        getAdSessionStatePublisher().m20390h();
        this.f14424j = true;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f14421g) {
            return;
        }
        C6815g.m20431a(view, "AdView is null");
        if (m20273c() == view) {
            return;
        }
        m20270d(view);
        getAdSessionStatePublisher().m20368a();
        m20269c(view);
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f14421g) {
            return;
        }
        this.f14417c.clear();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f14421g) {
            return;
        }
        m20265a(view);
        C6798e m20267b = m20267b(view);
        if (m20267b != null) {
            this.f14417c.remove(m20267b);
        }
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f14425k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void start() {
        if (this.f14420f) {
            return;
        }
        this.f14420f = true;
        C6796c.m20314c().m20319c(this);
        this.f14419e.m20369a(C6801h.m20355c().m20357b());
        this.f14419e.m20380a(C6794a.m20305a().m20309b());
        this.f14419e.mo20374a(this, this.f14415a);
    }
}
