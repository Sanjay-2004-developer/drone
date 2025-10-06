package sg.bigo.ads.core.player;

import android.text.TextUtils;
import android.util.Pair;
import androidx.work.WorkRequest;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.a.e;
import sg.bigo.ads.api.a.f;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.d.b;
import sg.bigo.ads.common.j;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a implements b.InterfaceC0342b {

    /* renamed from: a, reason: collision with root package name */
    public static a f19902a = new a();

    /* renamed from: c, reason: collision with root package name */
    public List<n> f19904c;

    /* renamed from: d, reason: collision with root package name */
    public Map<String, InterfaceC0374a> f19905d;

    /* renamed from: e, reason: collision with root package name */
    public sg.bigo.ads.common.d.b f19906e;

    /* renamed from: f, reason: collision with root package name */
    public sg.bigo.ads.common.d.a.a f19907f;

    /* renamed from: h, reason: collision with root package name */
    private sg.bigo.ads.core.player.a.d f19909h;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f19903b = new AtomicBoolean(false);

    /* renamed from: g, reason: collision with root package name */
    private long f19908g = 0;

    /* renamed from: sg.bigo.ads.core.player.a$a, reason: collision with other inner class name */
    public interface InterfaceC0374a {
        void a(int i2);

        void a(String str, sg.bigo.ads.common.d.a aVar, long j2, boolean z);

        void b(int i2);
    }

    private a() {
    }

    private static Pair<Boolean, Integer> a(n nVar) {
        if (!nVar.aA()) {
            return new Pair<>(Boolean.FALSE, 0);
        }
        e eVar = f.f18255a;
        if (eVar == null || eVar.m() == null) {
            return new Pair<>(Boolean.FALSE, 0);
        }
        return new Pair<>(Boolean.valueOf(eVar.m().a(nVar.s(), nVar.u())), Integer.valueOf(eVar.m().a(nVar.u())));
    }

    public static a a() {
        return f19902a;
    }

    private void a(File file) {
        sg.bigo.ads.common.d.b.a("filterAdFiles dir = " + file.getAbsolutePath(), (sg.bigo.ads.common.d.a) null);
        if (file.exists()) {
            long currentTimeMillis = System.currentTimeMillis();
            String c2 = j.c();
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            Arrays.sort(listFiles, new Comparator<File>() { // from class: sg.bigo.ads.core.player.a.3
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file2, File file3) {
                    long lastModified = file2.lastModified() - file3.lastModified();
                    if (lastModified > 0) {
                        return -1;
                    }
                    return lastModified == 0 ? 0 : 1;
                }
            });
            for (int i2 = 0; i2 < listFiles.length; i2++) {
                File file2 = listFiles[i2];
                sg.bigo.ads.common.d.a.a aVar = this.f19907f;
                long lastModified = file2.lastModified();
                int a2 = aVar.a();
                long j2 = aVar.f18417b + lastModified;
                boolean z = true;
                if (!(j2 < currentTimeMillis) && i2 < a2) {
                    z = false;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "DownloadConfig", "needDelete lastModifiedTs=" + lastModified + ", numTmp=" + a2);
                if (z) {
                    sg.bigo.ads.common.d.b.a("delete expired file name = " + file2.getName(), (sg.bigo.ads.common.d.a) null);
                    File file3 = new File(c2, file2.getName());
                    if (file3.exists()) {
                        sg.bigo.ads.common.d.b.a("delete expired cover name = " + file2.getName(), (sg.bigo.ads.common.d.a) null);
                        file3.delete();
                    }
                    file2.delete();
                }
            }
        }
    }

    static /* synthetic */ void a(a aVar) {
        aVar.a(new File(j.b()));
    }

    private static boolean a(n nVar, sg.bigo.ads.common.d.a aVar) {
        return TextUtils.equals(nVar.az(), aVar.a());
    }

    private static sg.bigo.ads.core.player.a.d d() {
        sg.bigo.ads.common.d.b.a("start HttpProxyCacheServer ServerSocket", (sg.bigo.ads.common.d.a) null);
        return new sg.bigo.ads.core.player.a.d();
    }

    private void e() {
        if (System.currentTimeMillis() - this.f19908g > 3600000) {
            c();
        }
    }

    public final void a(n nVar, InterfaceC0374a interfaceC0374a) {
        String aw = nVar.aw();
        String ax = nVar.ax();
        Pair<Boolean, Integer> a2 = a(nVar);
        if (q.a((CharSequence) aw) || q.a((CharSequence) ax)) {
            nVar.g(5);
            if (((Boolean) a2.first).booleanValue()) {
                interfaceC0374a.a("10103", null, 0L, true);
                return;
            } else {
                interfaceC0374a.b(10103);
                return;
            }
        }
        this.f19904c.add(nVar);
        this.f19905d.put(nVar.aq(), interfaceC0374a);
        sg.bigo.ads.common.d.a aVar = new sg.bigo.ads.common.d.a(aw, nVar.ay(), ax, nVar.aA(), nVar.aa(), a2);
        sg.bigo.ads.common.d.b.a("downloadMedia", aVar);
        this.f19906e.a(aVar, false);
    }

    @Override // sg.bigo.ads.common.d.b.InterfaceC0342b
    public final void a(sg.bigo.ads.common.d.a aVar) {
        Iterator<n> it = this.f19904c.iterator();
        boolean z = !q.a((CharSequence) aVar.f18411o);
        while (z && it.hasNext()) {
            n next = it.next();
            if (a(next, aVar)) {
                next.b(aVar.f18411o);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // sg.bigo.ads.common.d.b.InterfaceC0342b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(sg.bigo.ads.common.d.a r27, int r28, long r29) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.a.a(sg.bigo.ads.common.d.a, int, long):void");
    }

    @Override // sg.bigo.ads.common.d.b.InterfaceC0342b
    public final void a(sg.bigo.ads.common.d.a aVar, String str, long j2, long j3) {
        String str2;
        n nVar;
        String str3 = str;
        sg.bigo.ads.common.d.b.a("callback download failed error= ".concat(String.valueOf(str)), aVar);
        sg.bigo.ads.common.d.b.a("callback download failed error= ".concat(String.valueOf(str)), aVar);
        Iterator<n> it = this.f19904c.iterator();
        boolean z = !q.a((CharSequence) aVar.f18411o);
        while (it.hasNext()) {
            n next = it.next();
            if (a(next, aVar)) {
                if (z) {
                    next.b(aVar.f18411o);
                }
                if (next != null) {
                    next.g(("Unable to download media file.".equals(str3) || "internal storage is not enough".equals(str3)) ? 5 : j3 == 0 ? 0 : 1);
                }
                InterfaceC0374a remove = this.f19905d.remove(next.aq());
                if (remove != null) {
                    if (aVar.f18413q) {
                        sg.bigo.ads.common.d.b.a("listener is valid, execute AdProxy filltime callback", aVar);
                        remove.a(str, aVar, j2, true);
                        nVar = next;
                        str2 = str3;
                    } else {
                        nVar = next;
                        str2 = str3;
                        sg.bigo.ads.core.d.a.a(next, aVar.f18398b, str, j2, aVar.f18402f / 1024, 2, "video", aVar.f18410n);
                        sg.bigo.ads.common.d.b.a("listener is valid, execute AdProxy failure callback", aVar);
                        remove.b(q.a(str2, -1));
                    }
                    this.f19905d.remove(nVar.aq());
                } else {
                    str2 = str3;
                }
                it.remove();
            } else {
                str2 = str3;
            }
            str3 = str2;
        }
        e();
    }

    public final sg.bigo.ads.core.player.a.d b() {
        sg.bigo.ads.core.player.a.d dVar = this.f19909h;
        if (dVar != null) {
            return dVar;
        }
        sg.bigo.ads.core.player.a.d d2 = d();
        this.f19909h = d2;
        return d2;
    }

    @Override // sg.bigo.ads.common.d.b.InterfaceC0342b
    public final void b(sg.bigo.ads.common.d.a aVar) {
        sg.bigo.ads.common.d.b.a("callback download fill time source=", aVar);
        sg.bigo.ads.common.d.b.a("callback download fill time", aVar);
        boolean z = !q.a((CharSequence) aVar.f18411o);
        for (n nVar : this.f19904c) {
            if (a(nVar, aVar)) {
                if (z) {
                    nVar.b(aVar.f18411o);
                }
                nVar.g(2);
                InterfaceC0374a interfaceC0374a = this.f19905d.get(nVar.aq());
                if (interfaceC0374a != null) {
                    interfaceC0374a.a("", aVar, 0L, false);
                }
            }
        }
        e();
    }

    public final void c() {
        this.f19908g = System.currentTimeMillis();
        sg.bigo.ads.common.d.b.a("start resource delete task", (sg.bigo.ads.common.d.a) null);
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.2
            @Override // java.lang.Runnable
            public final void run() {
                a.a(a.this);
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }
}
