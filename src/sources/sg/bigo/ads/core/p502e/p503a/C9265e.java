package sg.bigo.ads.core.p502e.p503a;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.common.p457c.p459b.AbstractC9034c;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p502e.C9260a;

/* renamed from: sg.bigo.ads.core.e.a.e */
/* loaded from: classes4.dex */
public final class C9265e extends AbstractC9034c {

    /* renamed from: i */
    public int f27441i;

    /* renamed from: j */
    public long f27442j;

    /* renamed from: k */
    public int f27443k;

    /* renamed from: l */
    public long f27444l;

    /* renamed from: m */
    public int f27445m;

    /* renamed from: n */
    public long f27446n;

    /* renamed from: o */
    public int f27447o;

    /* renamed from: p */
    public long f27448p;

    /* renamed from: q */
    final C9019o f27449q;

    /* renamed from: r */
    public CopyOnWriteArrayList<C9264d> f27450r;

    /* renamed from: s */
    public CopyOnWriteArrayList<C9264d> f27451s;

    /* renamed from: t */
    public CopyOnWriteArrayList<C9264d> f27452t;

    /* renamed from: u */
    public CopyOnWriteArrayList<C9264d> f27453u;

    public C9265e(C9019o c9019o, Cursor cursor) {
        super(cursor);
        this.f27441i = 0;
        this.f27442j = 0L;
        this.f27443k = 0;
        this.f27444l = 0L;
        this.f27445m = 0;
        this.f27446n = 0L;
        this.f27447o = 0;
        this.f27448p = 0L;
        this.f27449q = c9019o;
        this.f26163c = 1;
    }

    public C9265e(C9019o c9019o, Map<String, String> map) {
        super(map);
        this.f27441i = 0;
        this.f27442j = 0L;
        this.f27443k = 0;
        this.f27444l = 0L;
        this.f27445m = 0;
        this.f27446n = 0L;
        this.f27447o = 0;
        this.f27448p = 0L;
        this.f27449q = c9019o;
        this.f26163c = 1;
    }

    /* renamed from: a */
    private void m31237a(final String str, final C9264d c9264d) {
        String str2 = c9264d.f27431b;
        if (!c9264d.m31232b()) {
            int i2 = this.f27441i;
            if ("click_track".equals(str)) {
                i2 = this.f27443k;
            } else if ("nurl_track".equals(str)) {
                i2 = this.f27445m;
            } else if ("lurl_track".equals(str)) {
                i2 = this.f27447o;
            }
            int i3 = i2;
            String m31234d = c9264d.m31234d();
            c9264d.m31231a();
            C9260a.m31203a(str, m31234d, str2, this.f26162b, i3, this.f26168h, new C9260a.a() { // from class: sg.bigo.ads.core.e.a.e.1
                @Override // sg.bigo.ads.core.p502e.C9260a.a
                /* renamed from: a */
                public final void mo31205a() {
                    C9263c.m31218a().m31226b(C9265e.this);
                }

                @Override // sg.bigo.ads.core.p502e.C9260a.a
                /* renamed from: a */
                public final boolean mo31206a(int i4) {
                    return C9265e.this.f27449q.m30240a(i4);
                }

                @Override // sg.bigo.ads.core.p502e.C9260a.a
                /* renamed from: b */
                public final void mo31207b() {
                    CopyOnWriteArrayList<C9264d> copyOnWriteArrayList;
                    if ("impl_track".equals(str)) {
                        copyOnWriteArrayList = C9265e.this.f27450r;
                    } else if ("click_track".equals(str)) {
                        copyOnWriteArrayList = C9265e.this.f27451s;
                    } else {
                        if (!"nurl_track".equals(str)) {
                            if ("lurl_track".equals(str)) {
                                copyOnWriteArrayList = C9265e.this.f27453u;
                            }
                            C9263c.m31218a().m31226b(C9265e.this);
                        }
                        copyOnWriteArrayList = C9265e.this.f27452t;
                    }
                    copyOnWriteArrayList.remove(c9264d);
                    C9263c.m31218a().m31226b(C9265e.this);
                }
            });
            return;
        }
        if ("impl_track".equals(str)) {
            this.f27450r.remove(c9264d);
            return;
        }
        if ("click_track".equals(str)) {
            this.f27451s.remove(c9264d);
        } else if ("nurl_track".equals(str)) {
            this.f27452t.remove(c9264d);
        } else if ("lurl_track".equals(str)) {
            this.f27453u.remove(c9264d);
        }
    }

    /* renamed from: a */
    private static boolean m31238a(List<C9264d> list) {
        return list != null && list.size() == 0;
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: a */
    public final void mo30279a(String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f27450r = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f27450r.add(new C9264d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    final boolean m31239a(int i2) {
        return this.f27449q.m30242b(i2);
    }

    /* renamed from: a */
    final boolean m31240a(List<C9264d> list, int i2) {
        return list == null || list.size() == 0 || !m31239a(i2);
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: b */
    public final String mo30280b() {
        if (this.f27450r == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C9264d> it = this.f27450r.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f27432c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: b */
    public final void mo30281b(String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f27451s = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f27451s.add(new C9264d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: c */
    public final String mo30282c() {
        if (this.f27451s == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C9264d> it = this.f27451s.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f27432c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: c */
    public final void mo30283c(String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f27452t = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f27452t.add(new C9264d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: d */
    public final String mo30284d() {
        if (this.f27452t == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C9264d> it = this.f27452t.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f27432c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: d */
    public final void mo30285d(String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f27453u = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f27453u.add(new C9264d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: e */
    public final String mo30286e() {
        if (this.f27453u == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C9264d> it = this.f27453u.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f27432c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.p457c.p459b.AbstractC9034c
    /* renamed from: f */
    public final long mo30287f() {
        return Math.max(Math.max(this.f27442j, this.f27444l), this.f26164d);
    }

    /* renamed from: g */
    public final boolean m31241g() {
        return m31238a(this.f27450r) && m31238a(this.f27451s) && m31238a(this.f27452t) && m31238a(this.f27453u);
    }

    /* renamed from: h */
    final void m31242h() {
        Iterator<C9264d> it = this.f27450r.iterator();
        while (it.hasNext()) {
            m31237a("impl_track", it.next());
        }
    }

    /* renamed from: i */
    final int m31243i() {
        Iterator<C9264d> it = this.f27451s.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            m31237a("click_track", it.next());
        }
        return i2;
    }

    /* renamed from: j */
    final int m31244j() {
        Iterator<C9264d> it = this.f27452t.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            m31237a("nurl_track", it.next());
        }
        return i2;
    }

    /* renamed from: k */
    final int m31245k() {
        Iterator<C9264d> it = this.f27453u.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            m31237a("lurl_track", it.next());
        }
        return i2;
    }
}
