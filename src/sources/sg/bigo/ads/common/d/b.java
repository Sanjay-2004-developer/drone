package sg.bigo.ads.common.d;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.common.d.b.e;
import sg.bigo.ads.common.utils.f;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<sg.bigo.ads.common.d.a> f18421a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<sg.bigo.ads.common.d.a> f18422b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList<sg.bigo.ads.common.d.a> f18423c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList<sg.bigo.ads.common.d.a> f18424d;

    /* renamed from: e, reason: collision with root package name */
    final InterfaceC0342b f18425e;

    /* renamed from: f, reason: collision with root package name */
    a f18426f;

    /* renamed from: g, reason: collision with root package name */
    private final sg.bigo.ads.common.d.a.a f18427g;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        WeakReference<sg.bigo.ads.common.d.a> f18439a;

        public a(sg.bigo.ads.common.d.a aVar) {
            this.f18439a = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.f18439a == null || a.this.f18439a.get() == null) {
                        return;
                    }
                    b.this.f18425e.b(a.this.f18439a.get());
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.common.d.b$b, reason: collision with other inner class name */
    public interface InterfaceC0342b {
        void a(sg.bigo.ads.common.d.a aVar);

        void a(sg.bigo.ads.common.d.a aVar, int i2, long j2);

        void a(sg.bigo.ads.common.d.a aVar, String str, long j2, long j3);

        void b(sg.bigo.ads.common.d.a aVar);
    }

    public b(sg.bigo.ads.common.d.a.a aVar, InterfaceC0342b interfaceC0342b) {
        this.f18425e = interfaceC0342b;
        sg.bigo.ads.common.d.b.b.a();
        this.f18427g = aVar;
        this.f18421a = new CopyOnWriteArrayList<>();
        this.f18422b = new CopyOnWriteArrayList<>();
        this.f18423c = new CopyOnWriteArrayList<>();
        this.f18424d = new CopyOnWriteArrayList<>();
    }

    private static sg.bigo.ads.common.d.a a(List<sg.bigo.ads.common.d.a> list, String str, String str2) {
        if (q.a((CharSequence) str) || q.a((CharSequence) str2)) {
            return null;
        }
        for (sg.bigo.ads.common.d.a aVar : list) {
            if (TextUtils.equals(str, aVar.f18399c) && TextUtils.equals(str2, aVar.f18400d)) {
                return aVar;
            }
        }
        return null;
    }

    private static sg.bigo.ads.common.d.a a(List<sg.bigo.ads.common.d.a> list, sg.bigo.ads.common.d.a aVar) {
        int indexOf = list.indexOf(aVar);
        if (indexOf < 0) {
            return null;
        }
        try {
            return list.get(indexOf);
        } catch (Exception e2) {
            a("getExistDownloadInfo e=" + e2.getMessage(), (sg.bigo.ads.common.d.a) null);
            return null;
        }
    }

    private static sg.bigo.ads.common.d.a a(List<sg.bigo.ads.common.d.a> list, boolean z) {
        for (sg.bigo.ads.common.d.a aVar : list) {
            boolean z2 = true;
            if (z) {
                int i2 = aVar.f18406j >= 3 ? 1800000 : 300000;
                if (aVar.f18407k <= 0 || System.currentTimeMillis() - aVar.f18407k <= i2) {
                    z2 = false;
                }
            }
            if (z2) {
                return aVar;
            }
            a("no download info execute.", aVar);
        }
        return null;
    }

    public static void a(String str, sg.bigo.ads.common.d.a aVar) {
        sg.bigo.ads.common.k.a.a(0, 3, "DownloadManager", str + ", download info = " + (aVar != null ? aVar.toString() : null));
    }

    private void a(sg.bigo.ads.common.d.a aVar) {
        aVar.f18408l = SystemClock.elapsedRealtime();
        a("execute download start", aVar);
        if (f.b(aVar.f18399c, aVar.f18400d)) {
            a("executeDownload use local file", aVar);
            f.c(aVar.f18399c, aVar.f18400d);
            aVar.f18405i = 3;
            aVar.f18404h = f.a(aVar.a(), 1);
            this.f18421a.remove(aVar);
            this.f18422b.add(aVar);
            this.f18425e.a(aVar, 0, 0L);
            sg.bigo.ads.common.f.c.a(this.f18426f);
            a();
            return;
        }
        if (!p.b()) {
            this.f18421a.remove(aVar);
            this.f18425e.a(aVar, "internal storage is not enough", SystemClock.elapsedRealtime() - aVar.f18408l, 0L);
            sg.bigo.ads.common.f.c.a(this.f18426f);
            a();
            return;
        }
        if (aVar.f18413q && aVar.f18414r > 0) {
            a aVar2 = new a(aVar);
            this.f18426f = aVar2;
            sg.bigo.ads.common.f.c.a(3, aVar2, aVar.f18414r * 1000);
        }
        sg.bigo.ads.common.d.b.b.a(aVar);
        sg.bigo.ads.common.d.b.b.a(aVar.f18397a, this);
        a("execute downloader", aVar);
        sg.bigo.ads.common.d.b.b.c(aVar.f18397a);
    }

    private boolean b() {
        return this.f18421a.size() < this.f18427g.f18416a;
    }

    public final sg.bigo.ads.common.d.a a(String str, String str2) {
        if (q.a((CharSequence) str) || q.a((CharSequence) str2)) {
            return null;
        }
        sg.bigo.ads.common.d.a a2 = a(this.f18421a, str, str2);
        if (a2 == null) {
            a2 = a(this.f18422b, str, str2);
        }
        if (a2 == null) {
            a2 = a(this.f18423c, str, str2);
        }
        return a2 == null ? a(this.f18424d, str, str2) : a2;
    }

    final void a() {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        a("continue to execute download task", (sg.bigo.ads.common.d.a) null);
        if (!b()) {
            a("no idle download thread", (sg.bigo.ads.common.d.a) null);
            return;
        }
        sg.bigo.ads.common.d.a a2 = a((List<sg.bigo.ads.common.d.a>) this.f18423c, false);
        if (a2 != null) {
            a("waiting to downloading", a2);
            this.f18423c.remove(a2);
        }
        if (a2 == null && (a2 = a((List<sg.bigo.ads.common.d.a>) this.f18424d, true)) != null) {
            a("failed to downloading", a2);
            this.f18424d.remove(a2);
        }
        if (a2 == null) {
            a("no download info execute.", (sg.bigo.ads.common.d.a) null);
        } else {
            this.f18421a.add(a2);
            a(a2);
        }
    }

    @Override // sg.bigo.ads.common.d.b.e
    public final void a(String str) {
        final sg.bigo.ads.common.d.a a2 = sg.bigo.ads.common.d.b.b.a(str);
        if (a2 == null) {
            a("onStart info is null.", (sg.bigo.ads.common.d.a) null);
        } else {
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.f18425e.a(a2);
                }
            });
        }
    }

    @Override // sg.bigo.ads.common.d.b.e
    public final void a(final String str, final String str2, final long j2) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.4
            @Override // java.lang.Runnable
            public final void run() {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                sg.bigo.ads.common.d.a a2 = sg.bigo.ads.common.d.b.b.a(str);
                if (a2 == null) {
                    return;
                }
                b.a("download failed", a2);
                a2.f18405i = 4;
                if (!a2.f18409m) {
                    a2.f18406j++;
                }
                a2.f18407k = System.currentTimeMillis();
                b.this.f18425e.a(a2, str2, elapsedRealtime - a2.f18408l, j2);
                sg.bigo.ads.common.f.c.a(b.this.f18426f);
                b.a("download failed update fail count", a2);
                b.this.f18421a.remove(a2);
                b.this.f18424d.add(a2);
                b.a("downloading to failed", a2);
                b.this.a();
            }
        });
    }

    public final void a(sg.bigo.ads.common.d.a aVar, boolean z) {
        a("start the download, force=".concat(String.valueOf(z)), aVar);
        if (f.b(aVar.a())) {
            a("downloaded and exist local file", aVar);
            f.c(aVar.f18399c, aVar.f18400d);
            this.f18425e.a(aVar, 0, 0L);
            sg.bigo.ads.common.f.c.a(this.f18426f);
            return;
        }
        if (a(this.f18421a, aVar) != null) {
            a("downloading", aVar);
            return;
        }
        if (this.f18427g.b()) {
            this.f18425e.a(aVar, "Unable to download media file.", 0L, 0L);
            sg.bigo.ads.common.f.c.a(this.f18426f);
            return;
        }
        sg.bigo.ads.common.d.a a2 = a(this.f18423c, aVar);
        if (a2 != null) {
            a("waiting", aVar);
            a2.f18398b = aVar.f18398b;
            if (!z && !b()) {
                a("waiting not executing", aVar);
                return;
            }
        }
        sg.bigo.ads.common.d.a a3 = a(this.f18424d, aVar);
        if (a3 != null) {
            a(a.h.t, aVar);
            this.f18424d.remove(a3);
            a3.f18398b = aVar.f18398b;
            a3.f18405i = 0;
            aVar = a3;
        }
        if (!b() && !z) {
            a("join download waiting queue", aVar);
            this.f18423c.add(aVar);
        } else {
            a("execute download", aVar);
            aVar.f18409m = z;
            this.f18421a.add(aVar);
            a(aVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        if ((r2 == 5) != false) goto L33;
     */
    @Override // sg.bigo.ads.common.d.b.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r9) {
        /*
            r8 = this;
            sg.bigo.ads.common.d.a r9 = sg.bigo.ads.common.d.b.b.a(r9)
            if (r9 != 0) goto Ld
            java.lang.String r9 = "onLoading info is null."
            r0 = 0
            a(r9, r0)
            return
        Ld:
            int r0 = r9.f18405i
            r1 = 1
            if (r0 == r1) goto L19
            java.lang.String r0 = "onLoading"
            a(r0, r9)
            r9.f18405i = r1
        L19:
            long r2 = r9.f18404h
            r4 = 0
            r0 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L3b
            long r2 = r9.f18402f
            long r4 = r9.f18403g
            long r2 = r2 - r4
            r4 = 100
            long r2 = r2 * r4
            long r4 = r9.f18404h
            r6 = 10
            long r4 = r4 * r6
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L3b
            long r2 = r9.f18402f
            r9.f18403g = r2
            r2 = 1
            goto L3c
        L3b:
            r2 = 0
        L3c:
            if (r2 == 0) goto L7e
            boolean r2 = r9.c()
            if (r2 == 0) goto L7e
            android.content.Context r2 = sg.bigo.ads.common.b.a.f18332a
            int r2 = sg.bigo.ads.common.q.c.a(r2)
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
            long r4 = r9.f18408l
            long r2 = r2 - r4
            java.lang.String r0 = "partial download callback"
            a(r0, r9)
            sg.bigo.ads.common.d.b$a r0 = r8.f18426f
            sg.bigo.ads.common.f.c.a(r0)
            sg.bigo.ads.common.d.b$2 r0 = new sg.bigo.ads.common.d.b$2
            r0.<init>()
            sg.bigo.ads.common.f.c.a(r1, r0)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.d.b.b(java.lang.String):void");
    }

    @Override // sg.bigo.ads.common.d.b.e
    public final void c(String str) {
        sg.bigo.ads.common.d.a a2 = sg.bigo.ads.common.d.b.b.a(str);
        if (a2 != null) {
            a2.f18405i = 2;
        }
    }

    @Override // sg.bigo.ads.common.d.b.e
    public final void d(final String str) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.common.d.b.3
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.d.a a2 = sg.bigo.ads.common.d.b.b.a(str);
                if (a2 == null) {
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                b.a("download succeed", a2);
                a2.f18405i = 3;
                b.this.f18421a.remove(a2);
                b.this.f18422b.add(a2);
                b.this.f18425e.a(a2, 1, elapsedRealtime - a2.f18408l);
                sg.bigo.ads.common.f.c.a(b.this.f18426f);
                b.a("downloading to downloaded", a2);
                sg.bigo.ads.common.d.b.b.b(a2.f18397a);
                b.this.a();
            }
        });
    }
}
