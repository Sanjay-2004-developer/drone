package com.iab.omid.library.applovin.adsession;

import android.view.View;
import com.iab.omid.library.applovin.internal.c;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.internal.h;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.b;
import com.iab.omid.library.applovin.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a extends AdSession {

    /* renamed from: l, reason: collision with root package name */
    private static final Pattern f8039l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a, reason: collision with root package name */
    private final AdSessionContext f8040a;

    /* renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f8041b;

    /* renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.applovin.weakreference.a f8043d;

    /* renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f8044e;

    /* renamed from: h, reason: collision with root package name */
    private final String f8047h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8048i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8049j;

    /* renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f8050k;

    /* renamed from: c, reason: collision with root package name */
    private final List<e> f8042c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private boolean f8045f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f8046g = false;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f8041b = adSessionConfiguration;
        this.f8040a = adSessionContext;
        String uuid = UUID.randomUUID().toString();
        this.f8047h = uuid;
        d(null);
        this.f8044e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.applovin.publisher.a(uuid, adSessionContext.getWebView()) : new b(uuid, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f8044e.i();
        c.c().a(this);
        this.f8044e.a(adSessionConfiguration);
    }

    private void a() {
        if (this.f8048i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private static void a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    private void a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f8039l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    private e b(View view) {
        for (e eVar : this.f8042c) {
            if (eVar.c().get() == view) {
                return eVar;
            }
        }
        return null;
    }

    private void b() {
        if (this.f8049j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    private void c(View view) {
        Collection<a> b2 = c.c().b();
        if (b2 == null || b2.isEmpty()) {
            return;
        }
        for (a aVar : b2) {
            if (aVar != this && aVar.c() == view) {
                aVar.f8043d.clear();
            }
        }
    }

    private void d(View view) {
        this.f8043d = new com.iab.omid.library.applovin.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.applovin.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.applovin.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f8050k.onPossibleObstructionsDetected(this.f8047h, arrayList);
        }
    }

    void a(JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f8049j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f8046g) {
            return;
        }
        a(view);
        a(str);
        if (b(view) == null) {
            this.f8042c.add(new e(view, friendlyObstructionPurpose, str));
        }
    }

    public View c() {
        return this.f8043d.get();
    }

    public List<e> d() {
        return this.f8042c;
    }

    public boolean e() {
        return this.f8050k != null;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f8046g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f8045f && !this.f8046g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.f8046g) {
            return;
        }
        this.f8043d.clear();
        removeAllFriendlyObstructions();
        this.f8046g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f8044e = null;
        this.f8050k = null;
    }

    public boolean g() {
        return this.f8046g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public String getAdSessionId() {
        return this.f8047h;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f8044e;
    }

    public boolean h() {
        return this.f8041b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f8041b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f8045f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f8048i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f8049j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f8046g) {
            return;
        }
        g.a(view, "AdView is null");
        if (c() == view) {
            return;
        }
        d(view);
        getAdSessionStatePublisher().a();
        c(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f8046g) {
            return;
        }
        this.f8042c.clear();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f8046g) {
            return;
        }
        a(view);
        e b2 = b(view);
        if (b2 != null) {
            this.f8042c.remove(b2);
        }
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f8050k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f8045f) {
            return;
        }
        this.f8045f = true;
        c.c().c(this);
        this.f8044e.a(h.c().b());
        this.f8044e.a(com.iab.omid.library.applovin.internal.a.a().b());
        this.f8044e.a(this, this.f8040a);
    }
}
