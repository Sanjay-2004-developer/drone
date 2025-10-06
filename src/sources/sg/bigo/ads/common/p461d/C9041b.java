package sg.bigo.ads.common.p461d;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.common.p461d.p462a.C9040a;
import sg.bigo.ads.common.p461d.p463b.C9043b;
import sg.bigo.ads.common.p461d.p463b.InterfaceC9046e;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9121f;
import sg.bigo.ads.common.utils.C9131p;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.d.b */
/* loaded from: classes4.dex */
public final class C9041b implements InterfaceC9046e {

    /* renamed from: a */
    public final CopyOnWriteArrayList<C9039a> f26193a;

    /* renamed from: b */
    public final CopyOnWriteArrayList<C9039a> f26194b;

    /* renamed from: c */
    public final CopyOnWriteArrayList<C9039a> f26195c;

    /* renamed from: d */
    public final CopyOnWriteArrayList<C9039a> f26196d;

    /* renamed from: e */
    final b f26197e;

    /* renamed from: f */
    a f26198f;

    /* renamed from: g */
    private final C9040a f26199g;

    /* renamed from: sg.bigo.ads.common.d.b$a */
    class a implements Runnable {

        /* renamed from: a */
        WeakReference<C9039a> f26211a;

        public a(C9039a c9039a) {
            this.f26211a = new WeakReference<>(c9039a);
        }

        @Override // java.lang.Runnable
        public final void run() {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.f26211a == null || a.this.f26211a.get() == null) {
                        return;
                    }
                    C9041b.this.f26197e.mo30328b(a.this.f26211a.get());
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.common.d.b$b */
    public interface b {
        /* renamed from: a */
        void mo30325a(C9039a c9039a);

        /* renamed from: a */
        void mo30326a(C9039a c9039a, int i2, long j2);

        /* renamed from: a */
        void mo30327a(C9039a c9039a, String str, long j2, long j3);

        /* renamed from: b */
        void mo30328b(C9039a c9039a);
    }

    public C9041b(C9040a c9040a, b bVar) {
        this.f26197e = bVar;
        C9043b.m30330a();
        this.f26199g = c9040a;
        this.f26193a = new CopyOnWriteArrayList<>();
        this.f26194b = new CopyOnWriteArrayList<>();
        this.f26195c = new CopyOnWriteArrayList<>();
        this.f26196d = new CopyOnWriteArrayList<>();
    }

    /* renamed from: a */
    private static C9039a m30309a(List<C9039a> list, String str, String str2) {
        if (C9132q.m30789a((CharSequence) str) || C9132q.m30789a((CharSequence) str2)) {
            return null;
        }
        for (C9039a c9039a : list) {
            if (TextUtils.equals(str, c9039a.f26171c) && TextUtils.equals(str2, c9039a.f26172d)) {
                return c9039a;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C9039a m30310a(List<C9039a> list, C9039a c9039a) {
        int indexOf = list.indexOf(c9039a);
        if (indexOf < 0) {
            return null;
        }
        try {
            return list.get(indexOf);
        } catch (Exception e2) {
            m30312a("getExistDownloadInfo e=" + e2.getMessage(), (C9039a) null);
            return null;
        }
    }

    /* renamed from: a */
    private static C9039a m30311a(List<C9039a> list, boolean z) {
        for (C9039a c9039a : list) {
            boolean z2 = true;
            if (z) {
                int i2 = c9039a.f26178j >= 3 ? 1800000 : 300000;
                if (c9039a.f26179k <= 0 || System.currentTimeMillis() - c9039a.f26179k <= i2) {
                    z2 = false;
                }
            }
            if (z2) {
                return c9039a;
            }
            m30312a("no download info execute.", c9039a);
        }
        return null;
    }

    /* renamed from: a */
    public static void m30312a(String str, C9039a c9039a) {
        C9080a.m30531a(0, 3, "DownloadManager", str + ", download info = " + (c9039a != null ? c9039a.toString() : null));
    }

    /* renamed from: a */
    private void m30313a(C9039a c9039a) {
        c9039a.f26180l = SystemClock.elapsedRealtime();
        m30312a("execute download start", c9039a);
        if (C9121f.m30733b(c9039a.f26171c, c9039a.f26172d)) {
            m30312a("executeDownload use local file", c9039a);
            C9121f.m30735c(c9039a.f26171c, c9039a.f26172d);
            c9039a.f26177i = 3;
            c9039a.f26176h = C9121f.m30727a(c9039a.m30301a(), 1);
            this.f26193a.remove(c9039a);
            this.f26194b.add(c9039a);
            this.f26197e.mo30326a(c9039a, 0, 0L);
            C9060c.m30441a(this.f26198f);
            m30316a();
            return;
        }
        if (!C9131p.m30774b()) {
            this.f26193a.remove(c9039a);
            this.f26197e.mo30327a(c9039a, "internal storage is not enough", SystemClock.elapsedRealtime() - c9039a.f26180l, 0L);
            C9060c.m30441a(this.f26198f);
            m30316a();
            return;
        }
        if (c9039a.f26185q && c9039a.f26186r > 0) {
            a aVar = new a(c9039a);
            this.f26198f = aVar;
            C9060c.m30440a(3, aVar, c9039a.f26186r * 1000);
        }
        C9043b.m30331a(c9039a);
        C9043b.m30332a(c9039a.f26169a, this);
        m30312a("execute downloader", c9039a);
        C9043b.m30336c(c9039a.f26169a);
    }

    /* renamed from: b */
    private boolean m30314b() {
        return this.f26193a.size() < this.f26199g.f26188a;
    }

    /* renamed from: a */
    public final C9039a m30315a(String str, String str2) {
        if (C9132q.m30789a((CharSequence) str) || C9132q.m30789a((CharSequence) str2)) {
            return null;
        }
        C9039a m30309a = m30309a(this.f26193a, str, str2);
        if (m30309a == null) {
            m30309a = m30309a(this.f26194b, str, str2);
        }
        if (m30309a == null) {
            m30309a = m30309a(this.f26195c, str, str2);
        }
        return m30309a == null ? m30309a(this.f26196d, str, str2) : m30309a;
    }

    /* renamed from: a */
    final void m30316a() {
        if (C9108a.m30652p()) {
            return;
        }
        m30312a("continue to execute download task", (C9039a) null);
        if (!m30314b()) {
            m30312a("no idle download thread", (C9039a) null);
            return;
        }
        C9039a m30311a = m30311a((List<C9039a>) this.f26195c, false);
        if (m30311a != null) {
            m30312a("waiting to downloading", m30311a);
            this.f26195c.remove(m30311a);
        }
        if (m30311a == null && (m30311a = m30311a((List<C9039a>) this.f26196d, true)) != null) {
            m30312a("failed to downloading", m30311a);
            this.f26196d.remove(m30311a);
        }
        if (m30311a == null) {
            m30312a("no download info execute.", (C9039a) null);
        } else {
            this.f26193a.add(m30311a);
            m30313a(m30311a);
        }
    }

    @Override // sg.bigo.ads.common.p461d.p463b.InterfaceC9046e
    /* renamed from: a */
    public final void mo30317a(String str) {
        final C9039a m30329a = C9043b.m30329a(str);
        if (m30329a == null) {
            m30312a("onStart info is null.", (C9039a) null);
        } else {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    C9041b.this.f26197e.mo30325a(m30329a);
                }
            });
        }
    }

    @Override // sg.bigo.ads.common.p461d.p463b.InterfaceC9046e
    /* renamed from: a */
    public final void mo30318a(final String str, final String str2, final long j2) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.4
            @Override // java.lang.Runnable
            public final void run() {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C9039a m30329a = C9043b.m30329a(str);
                if (m30329a == null) {
                    return;
                }
                C9041b.m30312a("download failed", m30329a);
                m30329a.f26177i = 4;
                if (!m30329a.f26181m) {
                    m30329a.f26178j++;
                }
                m30329a.f26179k = System.currentTimeMillis();
                C9041b.this.f26197e.mo30327a(m30329a, str2, elapsedRealtime - m30329a.f26180l, j2);
                C9060c.m30441a(C9041b.this.f26198f);
                C9041b.m30312a("download failed update fail count", m30329a);
                C9041b.this.f26193a.remove(m30329a);
                C9041b.this.f26196d.add(m30329a);
                C9041b.m30312a("downloading to failed", m30329a);
                C9041b.this.m30316a();
            }
        });
    }

    /* renamed from: a */
    public final void m30319a(C9039a c9039a, boolean z) {
        m30312a("start the download, force=".concat(String.valueOf(z)), c9039a);
        if (C9121f.m30732b(c9039a.m30301a())) {
            m30312a("downloaded and exist local file", c9039a);
            C9121f.m30735c(c9039a.f26171c, c9039a.f26172d);
            this.f26197e.mo30326a(c9039a, 0, 0L);
            C9060c.m30441a(this.f26198f);
            return;
        }
        if (m30310a(this.f26193a, c9039a) != null) {
            m30312a("downloading", c9039a);
            return;
        }
        if (this.f26199g.m30307b()) {
            this.f26197e.mo30327a(c9039a, "Unable to download media file.", 0L, 0L);
            C9060c.m30441a(this.f26198f);
            return;
        }
        C9039a m30310a = m30310a(this.f26195c, c9039a);
        if (m30310a != null) {
            m30312a("waiting", c9039a);
            m30310a.f26170b = c9039a.f26170b;
            if (!z && !m30314b()) {
                m30312a("waiting not executing", c9039a);
                return;
            }
        }
        C9039a m30310a2 = m30310a(this.f26196d, c9039a);
        if (m30310a2 != null) {
            m30312a(C7198a.h.f17621t, c9039a);
            this.f26196d.remove(m30310a2);
            m30310a2.f26170b = c9039a.f26170b;
            m30310a2.f26177i = 0;
            c9039a = m30310a2;
        }
        if (!m30314b() && !z) {
            m30312a("join download waiting queue", c9039a);
            this.f26195c.add(c9039a);
        } else {
            m30312a("execute download", c9039a);
            c9039a.f26181m = z;
            this.f26193a.add(c9039a);
            m30313a(c9039a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        if ((r2 == 5) != false) goto L33;
     */
    @Override // sg.bigo.ads.common.p461d.p463b.InterfaceC9046e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo30320b(java.lang.String r9) {
        /*
            r8 = this;
            sg.bigo.ads.common.d.a r9 = sg.bigo.ads.common.p461d.p463b.C9043b.m30329a(r9)
            if (r9 != 0) goto Ld
            java.lang.String r9 = "onLoading info is null."
            r0 = 0
            m30312a(r9, r0)
            return
        Ld:
            int r0 = r9.f26177i
            r1 = 1
            if (r0 == r1) goto L19
            java.lang.String r0 = "onLoading"
            m30312a(r0, r9)
            r9.f26177i = r1
        L19:
            long r2 = r9.f26176h
            r4 = 0
            r0 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L3b
            long r2 = r9.f26174f
            long r4 = r9.f26175g
            long r2 = r2 - r4
            r4 = 100
            long r2 = r2 * r4
            long r4 = r9.f26176h
            r6 = 10
            long r4 = r4 * r6
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L3b
            long r2 = r9.f26174f
            r9.f26175g = r2
            r2 = 1
            goto L3c
        L3b:
            r2 = 0
        L3c:
            if (r2 == 0) goto L7e
            boolean r2 = r9.m30303c()
            if (r2 == 0) goto L7e
            android.content.Context r2 = sg.bigo.ads.common.p456b.C9025a.f26104a
            int r2 = sg.bigo.ads.common.p479q.C9114c.m30687a(r2)
            r3 = 3
            if (r2 != r3) goto L4f
            r3 = 1
            goto L50
        L4f:
            r3 = 0
        L50:
            if (r3 != 0) goto L62
            r3 = 4
            if (r2 != r3) goto L57
            r3 = 1
            goto L58
        L57:
            r3 = 0
        L58:
            if (r3 != 0) goto L62
            r3 = 5
            if (r2 != r3) goto L5f
            r2 = 1
            goto L60
        L5f:
            r2 = 0
        L60:
            if (r2 == 0) goto L63
        L62:
            r0 = 1
        L63:
            if (r0 == 0) goto L7e
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r9.f26180l
            long r2 = r2 - r4
            java.lang.String r0 = "partial download callback"
            m30312a(r0, r9)
            sg.bigo.ads.common.d.b$a r0 = r8.f26198f
            sg.bigo.ads.common.p465f.C9060c.m30441a(r0)
            sg.bigo.ads.common.d.b$2 r0 = new sg.bigo.ads.common.d.b$2
            r0.<init>()
            sg.bigo.ads.common.p465f.C9060c.m30439a(r1, r0)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.p461d.C9041b.mo30320b(java.lang.String):void");
    }

    @Override // sg.bigo.ads.common.p461d.p463b.InterfaceC9046e
    /* renamed from: c */
    public final void mo30321c(String str) {
        C9039a m30329a = C9043b.m30329a(str);
        if (m30329a != null) {
            m30329a.f26177i = 2;
        }
    }

    @Override // sg.bigo.ads.common.p461d.p463b.InterfaceC9046e
    /* renamed from: d */
    public final void mo30322d(final String str) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.3
            @Override // java.lang.Runnable
            public final void run() {
                C9039a m30329a = C9043b.m30329a(str);
                if (m30329a == null) {
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C9041b.m30312a("download succeed", m30329a);
                m30329a.f26177i = 3;
                C9041b.this.f26193a.remove(m30329a);
                C9041b.this.f26194b.add(m30329a);
                C9041b.this.f26197e.mo30326a(m30329a, 1, elapsedRealtime - m30329a.f26180l);
                C9060c.m30441a(C9041b.this.f26198f);
                C9041b.m30312a("downloading to downloaded", m30329a);
                C9043b.m30335b(m30329a.f26169a);
                C9041b.this.m30316a();
            }
        });
    }
}
