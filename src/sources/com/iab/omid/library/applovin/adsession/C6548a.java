package com.iab.omid.library.applovin.adsession;

import android.view.View;
import com.iab.omid.library.applovin.internal.C6556a;
import com.iab.omid.library.applovin.internal.C6558c;
import com.iab.omid.library.applovin.internal.C6560e;
import com.iab.omid.library.applovin.internal.C6563h;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.C6569a;
import com.iab.omid.library.applovin.publisher.C6570b;
import com.iab.omid.library.applovin.utils.C6577g;
import com.iab.omid.library.applovin.weakreference.C6591a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.adsession.a */
/* loaded from: classes3.dex */
public class C6548a extends AdSession {

    /* renamed from: l */
    private static final Pattern f13731l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final AdSessionContext f13732a;

    /* renamed from: b */
    private final AdSessionConfiguration f13733b;

    /* renamed from: d */
    private C6591a f13735d;

    /* renamed from: e */
    private AdSessionStatePublisher f13736e;

    /* renamed from: h */
    private final String f13739h;

    /* renamed from: i */
    private boolean f13740i;

    /* renamed from: j */
    private boolean f13741j;

    /* renamed from: k */
    private PossibleObstructionListener f13742k;

    /* renamed from: c */
    private final List<C6560e> f13734c = new ArrayList();

    /* renamed from: f */
    private boolean f13737f = false;

    /* renamed from: g */
    private boolean f13738g = false;

    C6548a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f13733b = adSessionConfiguration;
        this.f13732a = adSessionContext;
        String uuid = UUID.randomUUID().toString();
        this.f13739h = uuid;
        m19217d(null);
        this.f13736e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6569a(uuid, adSessionContext.getWebView()) : new C6570b(uuid, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f13736e.mo19337i();
        C6558c.m19261c().m19263a(this);
        this.f13736e.m19318a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m19211a() {
        if (this.f13740i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: a */
    private static void m19212a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: a */
    private void m19213a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f13731l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private C6560e m19214b(View view) {
        for (C6560e c6560e : this.f13734c) {
            if (c6560e.m19278c().get() == view) {
                return c6560e;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m19215b() {
        if (this.f13741j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: c */
    private void m19216c(View view) {
        Collection<C6548a> m19264b = C6558c.m19261c().m19264b();
        if (m19264b == null || m19264b.isEmpty()) {
            return;
        }
        for (C6548a c6548a : m19264b) {
            if (c6548a != this && c6548a.m19220c() == view) {
                c6548a.f13735d.clear();
            }
        }
    }

    /* renamed from: d */
    private void m19217d(View view) {
        this.f13735d = new C6591a(view);
    }

    /* renamed from: a */
    public void m19218a(List<C6591a> list) {
        if (m19222e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6591a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f13742k.onPossibleObstructionsDetected(this.f13739h, arrayList);
        }
    }

    /* renamed from: a */
    void m19219a(JSONObject jSONObject) {
        m19215b();
        getAdSessionStatePublisher().m19327a(jSONObject);
        this.f13741j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f13738g) {
            return;
        }
        m19212a(view);
        m19213a(str);
        if (m19214b(view) == null) {
            this.f13734c.add(new C6560e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: c */
    public View m19220c() {
        return this.f13735d.get();
    }

    /* renamed from: d */
    public List<C6560e> m19221d() {
        return this.f13734c;
    }

    /* renamed from: e */
    public boolean m19222e() {
        return this.f13742k != null;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f13738g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6577g.m19377a(errorType, "Error type is null");
        C6577g.m19379a(str, "Message is null");
        getAdSessionStatePublisher().m19319a(errorType, str);
    }

    /* renamed from: f */
    public boolean m19223f() {
        return this.f13737f && !this.f13738g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.f13738g) {
            return;
        }
        this.f13735d.clear();
        removeAllFriendlyObstructions();
        this.f13738g = true;
        getAdSessionStatePublisher().m19334f();
        C6558c.m19261c().m19265b(this);
        getAdSessionStatePublisher().mo19329b();
        this.f13736e = null;
        this.f13742k = null;
    }

    /* renamed from: g */
    public boolean m19224g() {
        return this.f13738g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public String getAdSessionId() {
        return this.f13739h;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f13736e;
    }

    /* renamed from: h */
    public boolean m19225h() {
        return this.f13733b.isNativeImpressionOwner();
    }

    /* renamed from: i */
    public boolean m19226i() {
        return this.f13733b.isNativeMediaEventsOwner();
    }

    /* renamed from: j */
    public boolean m19227j() {
        return this.f13737f;
    }

    /* renamed from: k */
    void m19228k() {
        m19211a();
        getAdSessionStatePublisher().m19335g();
        this.f13740i = true;
    }

    /* renamed from: l */
    void m19229l() {
        m19215b();
        getAdSessionStatePublisher().m19336h();
        this.f13741j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f13738g) {
            return;
        }
        C6577g.m19377a(view, "AdView is null");
        if (m19220c() == view) {
            return;
        }
        m19217d(view);
        getAdSessionStatePublisher().m19314a();
        m19216c(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f13738g) {
            return;
        }
        this.f13734c.clear();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f13738g) {
            return;
        }
        m19212a(view);
        C6560e m19214b = m19214b(view);
        if (m19214b != null) {
            this.f13734c.remove(m19214b);
        }
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f13742k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f13737f) {
            return;
        }
        this.f13737f = true;
        C6558c.m19261c().m19266c(this);
        this.f13736e.m19315a(C6563h.m19301c().m19303b());
        this.f13736e.m19326a(C6556a.m19252a().m19256b());
        this.f13736e.mo19320a(this, this.f13732a);
    }
}
