package com.iab.omid.library.amazon.adsession;

import android.view.View;
import com.iab.omid.library.amazon.internal.c;
import com.iab.omid.library.amazon.internal.e;
import com.iab.omid.library.amazon.internal.h;
import com.iab.omid.library.amazon.publisher.AdSessionStatePublisher;
import com.iab.omid.library.amazon.publisher.b;
import com.iab.omid.library.amazon.utils.g;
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
    private static final Pattern f7913l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a, reason: collision with root package name */
    private final AdSessionContext f7914a;

    /* renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f7915b;

    /* renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.amazon.weakreference.a f7917d;

    /* renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f7918e;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7922i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7923j;

    /* renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f7924k;

    /* renamed from: c, reason: collision with root package name */
    private final List<e> f7916c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private boolean f7919f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7920g = false;

    /* renamed from: h, reason: collision with root package name */
    private final String f7921h = UUID.randomUUID().toString();

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f7915b = adSessionConfiguration;
        this.f7914a = adSessionContext;
        d(null);
        this.f7918e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.amazon.publisher.a(adSessionContext.getWebView()) : new b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f7918e.i();
        c.c().a(this);
        this.f7918e.a(adSessionConfiguration);
    }

    private void a() {
        if (this.f7922i) {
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
            if (!f7913l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    private e b(View view) {
        for (e eVar : this.f7916c) {
            if (eVar.c().get() == view) {
                return eVar;
            }
        }
        return null;
    }

    private void b() {
        if (this.f7923j) {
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
                aVar.f7917d.clear();
            }
        }
    }

    private void d(View view) {
        this.f7917d = new com.iab.omid.library.amazon.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.amazon.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.amazon.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f7924k.onPossibleObstructionsDetected(this.f7921h, arrayList);
        }
    }

    void a(JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f7923j = true;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f7920g) {
            return;
        }
        a(view);
        a(str);
        if (b(view) == null) {
            this.f7916c.add(new e(view, friendlyObstructionPurpose, str));
        }
    }

    public View c() {
        return this.f7917d.get();
    }

    public List<e> d() {
        return this.f7916c;
    }

    public boolean e() {
        return this.f7924k != null;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f7920g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f7919f && !this.f7920g;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void finish() {
        if (this.f7920g) {
            return;
        }
        this.f7917d.clear();
        removeAllFriendlyObstructions();
        this.f7920g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f7918e = null;
        this.f7924k = null;
    }

    public boolean g() {
        return this.f7920g;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public String getAdSessionId() {
        return this.f7921h;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f7918e;
    }

    public boolean h() {
        return this.f7915b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f7915b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f7919f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f7922i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f7923j = true;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f7920g) {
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

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f7920g) {
            return;
        }
        this.f7916c.clear();
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f7920g) {
            return;
        }
        a(view);
        e b2 = b(view);
        if (b2 != null) {
            this.f7916c.remove(b2);
        }
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f7924k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void start() {
        if (this.f7919f) {
            return;
        }
        this.f7919f = true;
        c.c().c(this);
        this.f7918e.a(h.c().b());
        this.f7918e.a(com.iab.omid.library.amazon.internal.a.a().b());
        this.f7918e.a(this, this.f7914a);
    }
}
