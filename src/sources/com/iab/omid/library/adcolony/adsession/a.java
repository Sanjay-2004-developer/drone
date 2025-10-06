package com.iab.omid.library.adcolony.adsession;

import android.view.View;
import com.iab.omid.library.adcolony.b.c;
import com.iab.omid.library.adcolony.b.f;
import com.iab.omid.library.adcolony.d.e;
import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;
import com.iab.omid.library.adcolony.publisher.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a extends AdSession {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f7801a = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: b, reason: collision with root package name */
    private final AdSessionContext f7802b;

    /* renamed from: c, reason: collision with root package name */
    private final AdSessionConfiguration f7803c;

    /* renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.adcolony.e.a f7805e;

    /* renamed from: f, reason: collision with root package name */
    private AdSessionStatePublisher f7806f;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7810j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7811k;

    /* renamed from: l, reason: collision with root package name */
    private PossibleObstructionListener f7812l;

    /* renamed from: d, reason: collision with root package name */
    private final List<c> f7804d = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private boolean f7807g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7808h = false;

    /* renamed from: i, reason: collision with root package name */
    private final String f7809i = UUID.randomUUID().toString();

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f7803c = adSessionConfiguration;
        this.f7802b = adSessionContext;
        c(null);
        this.f7806f = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.adcolony.publisher.a(adSessionContext.getWebView()) : new b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f7806f.a();
        com.iab.omid.library.adcolony.b.a.a().a(this);
        this.f7806f.a(adSessionConfiguration);
    }

    private c a(View view) {
        for (c cVar : this.f7804d) {
            if (cVar.a().get() == view) {
                return cVar;
            }
        }
        return null;
    }

    private void a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f7801a.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    private static void b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    private void c(View view) {
        this.f7805e = new com.iab.omid.library.adcolony.e.a(view);
    }

    private void d(View view) {
        Collection<a> b2 = com.iab.omid.library.adcolony.b.a.a().b();
        if (b2 == null || b2.isEmpty()) {
            return;
        }
        for (a aVar : b2) {
            if (aVar != this && aVar.e() == view) {
                aVar.f7805e.clear();
            }
        }
    }

    private void k() {
        if (this.f7810j) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void l() {
        if (this.f7811k) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    public List<c> a() {
        return this.f7804d;
    }

    public void a(List<com.iab.omid.library.adcolony.e.a> list) {
        if (b()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.adcolony.e.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f7812l.onPossibleObstructionsDetected(this.f7809i, arrayList);
        }
    }

    void a(JSONObject jSONObject) {
        l();
        getAdSessionStatePublisher().a(jSONObject);
        this.f7811k = true;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f7808h) {
            return;
        }
        b(view);
        a(str);
        if (a(view) == null) {
            this.f7804d.add(new c(view, friendlyObstructionPurpose, str));
        }
    }

    public boolean b() {
        return this.f7812l != null;
    }

    void c() {
        k();
        getAdSessionStatePublisher().g();
        this.f7810j = true;
    }

    void d() {
        l();
        getAdSessionStatePublisher().h();
        this.f7811k = true;
    }

    public View e() {
        return this.f7805e.get();
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f7808h) {
            throw new IllegalStateException("AdSession is finished");
        }
        e.a(errorType, "Error type is null");
        e.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f7807g && !this.f7808h;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void finish() {
        if (this.f7808h) {
            return;
        }
        this.f7805e.clear();
        removeAllFriendlyObstructions();
        this.f7808h = true;
        getAdSessionStatePublisher().f();
        com.iab.omid.library.adcolony.b.a.a().c(this);
        getAdSessionStatePublisher().b();
        this.f7806f = null;
        this.f7812l = null;
    }

    public boolean g() {
        return this.f7807g;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public String getAdSessionId() {
        return this.f7809i;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f7806f;
    }

    public boolean h() {
        return this.f7808h;
    }

    public boolean i() {
        return this.f7803c.isNativeImpressionOwner();
    }

    public boolean j() {
        return this.f7803c.isNativeMediaEventsOwner();
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f7808h) {
            return;
        }
        e.a(view, "AdView is null");
        if (e() == view) {
            return;
        }
        c(view);
        getAdSessionStatePublisher().i();
        d(view);
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f7808h) {
            return;
        }
        this.f7804d.clear();
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f7808h) {
            return;
        }
        b(view);
        c a2 = a(view);
        if (a2 != null) {
            this.f7804d.remove(a2);
        }
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f7812l = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void start() {
        if (this.f7807g) {
            return;
        }
        this.f7807g = true;
        com.iab.omid.library.adcolony.b.a.a().b(this);
        this.f7806f.a(f.a().d());
        this.f7806f.a(this, this.f7802b);
    }
}
