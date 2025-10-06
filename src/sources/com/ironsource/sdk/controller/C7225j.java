package com.ironsource.sdk.controller;

import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.precache.C7275e;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.j */
/* loaded from: classes3.dex */
class C7225j {

    /* renamed from: h */
    static final String f18042h = "controllerSourceData";

    /* renamed from: i */
    private static final String f18043i = "next_";

    /* renamed from: j */
    private static final String f18044j = "fallback_";

    /* renamed from: k */
    private static final String f18045k = "controllerSourceCode";

    /* renamed from: a */
    private long f18046a;

    /* renamed from: b */
    private int f18047b;

    /* renamed from: c */
    private c f18048c;

    /* renamed from: d */
    private d f18049d = d.NONE;

    /* renamed from: e */
    private String f18050e;

    /* renamed from: f */
    private String f18051f;

    /* renamed from: g */
    private C7275e f18052g;

    /* renamed from: com.ironsource.sdk.controller.j$a */
    class a extends JSONObject {
        a() throws JSONException {
            putOpt(C7198a.a.f17411h, Integer.valueOf(C7225j.this.f18047b));
            putOpt(C7225j.f18045k, Integer.valueOf(C7225j.this.f18049d.m23362a()));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.j$b */
    static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f18054a;

        static {
            int[] iArr = new int[c.values().length];
            f18054a = iArr;
            try {
                iArr[c.FETCH_FROM_SERVER_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18054a[c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18054a[c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.j$c */
    public enum c {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    /* renamed from: com.ironsource.sdk.controller.j$d */
    public enum d {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);


        /* renamed from: a */
        private int f18066a;

        d(int i2) {
            this.f18066a = i2;
        }

        /* renamed from: a */
        public int m23362a() {
            return this.f18066a;
        }
    }

    C7225j(JSONObject jSONObject, String str, String str2, C7275e c7275e) {
        int optInt = jSONObject.optInt(C7198a.a.f17411h, -1);
        this.f18047b = optInt;
        this.f18048c = m23342a(optInt);
        this.f18050e = str;
        this.f18051f = str2;
        this.f18052g = c7275e;
    }

    /* renamed from: a */
    private c m23342a(int i2) {
        return i2 != 1 ? i2 != 2 ? c.FETCH_FROM_SERVER_NO_FALLBACK : c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL : c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
    }

    /* renamed from: a */
    private void m23343a(d dVar) {
        C7172a m22876a = new C7172a().m22876a(C7199b.f17747x, Integer.valueOf(this.f18047b)).m22876a(C7199b.f17748y, Integer.valueOf(dVar.m23362a()));
        if (this.f18046a > 0) {
            m22876a.m22876a(C7199b.f17705A, Long.valueOf(System.currentTimeMillis() - this.f18046a));
        }
        C7177f.m22891a(C7179h.f17187w, m22876a.m22877a());
    }

    /* renamed from: a */
    private void m23344a(C7255d c7255d) {
        if (this.f18052g.m23726c()) {
            return;
        }
        this.f18052g.m23722a(c7255d, this.f18051f);
    }

    /* renamed from: a */
    private boolean m23345a() {
        try {
            if (m23353j()) {
                return IronSourceStorageUtils.renameFile(m23351h().getPath(), m23359g().getPath());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    private boolean m23347b() throws Exception {
        return IronSourceStorageUtils.renameFile(m23352i().getPath(), m23359g().getPath());
    }

    /* renamed from: c */
    private void m23348c() {
        try {
            C7255d m23359g = m23359g();
            if (m23359g.exists()) {
                C7255d m23351h = m23351h();
                if (m23351h.exists()) {
                    m23351h.delete();
                }
                IronSourceStorageUtils.renameFile(m23359g.getPath(), m23351h.getPath());
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    private void m23349d() {
        IronSourceStorageUtils.deleteFile(m23351h());
    }

    /* renamed from: e */
    private void m23350e() {
        IronSourceStorageUtils.deleteFile(m23359g());
    }

    /* renamed from: h */
    private C7255d m23351h() {
        return new C7255d(this.f18050e, "fallback_mobileController.html");
    }

    /* renamed from: i */
    private C7255d m23352i() {
        return new C7255d(this.f18050e, "next_mobileController.html");
    }

    /* renamed from: j */
    private boolean m23353j() {
        return m23351h().exists();
    }

    /* renamed from: l */
    private void m23354l() {
        C7172a m22876a = new C7172a().m22876a(C7199b.f17747x, Integer.valueOf(this.f18047b));
        if (this.f18046a > 0) {
            m22876a.m22876a(C7199b.f17705A, Long.valueOf(System.currentTimeMillis() - this.f18046a));
        }
        C7177f.m22891a(C7179h.f17188x, m22876a.m22877a());
    }

    /* renamed from: a */
    void m23355a(C7172a c7172a) {
        c7172a.m22876a(C7199b.f17747x, Integer.valueOf(this.f18047b));
        C7177f.m22891a(C7179h.f17186v, c7172a.m22877a());
        this.f18046a = System.currentTimeMillis();
    }

    /* renamed from: a */
    void m23356a(Runnable runnable) {
        if (m23361m()) {
            return;
        }
        if (this.f18048c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
            m23349d();
        }
        d dVar = d.CONTROLLER_FROM_SERVER;
        this.f18049d = dVar;
        m23343a(dVar);
        runnable.run();
    }

    /* renamed from: a */
    void m23357a(Runnable runnable, Runnable runnable2) {
        if (m23361m()) {
            return;
        }
        if (this.f18048c != c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK || !m23345a()) {
            m23354l();
            runnable2.run();
        } else {
            d dVar = d.FALLBACK_CONTROLLER_RECOVERY;
            this.f18049d = dVar;
            m23343a(dVar);
            runnable.run();
        }
    }

    /* renamed from: f */
    JSONObject m23358f() throws JSONException {
        return new a();
    }

    /* renamed from: g */
    C7255d m23359g() {
        return new C7255d(this.f18050e, C7198a.f17388g);
    }

    /* renamed from: k */
    boolean m23360k() {
        C7255d c7255d;
        int i2 = b.f18054a[this.f18048c.ordinal()];
        if (i2 == 1) {
            m23350e();
            c7255d = new C7255d(this.f18050e, SDKUtils.getFileName(this.f18051f));
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    try {
                        C7255d m23359g = m23359g();
                        C7255d m23352i = m23352i();
                        if (!m23352i.exists() && !m23359g.exists()) {
                            m23344a(new C7255d(this.f18050e, SDKUtils.getFileName(this.f18051f)));
                            return false;
                        }
                        if (!m23352i.exists() && m23359g.exists()) {
                            d dVar = d.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                            this.f18049d = dVar;
                            m23343a(dVar);
                            m23344a(new C7255d(this.f18050e, m23352i.getName()));
                            return true;
                        }
                        m23348c();
                        if (m23347b()) {
                            d dVar2 = d.PREPARED_CONTROLLER_LOADED;
                            this.f18049d = dVar2;
                            m23343a(dVar2);
                            m23349d();
                            m23344a(new C7255d(this.f18050e, m23352i.getName()));
                            return true;
                        }
                        if (m23345a()) {
                            d dVar3 = d.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                            this.f18049d = dVar3;
                            m23343a(dVar3);
                            m23344a(new C7255d(this.f18050e, m23352i.getName()));
                            return true;
                        }
                        m23344a(new C7255d(this.f18050e, SDKUtils.getFileName(this.f18051f)));
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            m23348c();
            c7255d = new C7255d(this.f18050e, SDKUtils.getFileName(this.f18051f));
        }
        m23344a(c7255d);
        return false;
    }

    /* renamed from: m */
    boolean m23361m() {
        return this.f18049d != d.NONE;
    }
}
