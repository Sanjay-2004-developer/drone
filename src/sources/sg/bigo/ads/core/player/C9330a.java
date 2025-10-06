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
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p461d.C9041b;
import sg.bigo.ads.common.p461d.p462a.C9040a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.player.p511a.C9335d;

/* renamed from: sg.bigo.ads.core.player.a */
/* loaded from: classes4.dex */
public final class C9330a implements C9041b.b {

    /* renamed from: a */
    public static C9330a f27788a = new C9330a();

    /* renamed from: c */
    public List<InterfaceC9018n> f27790c;

    /* renamed from: d */
    public Map<String, a> f27791d;

    /* renamed from: e */
    public C9041b f27792e;

    /* renamed from: f */
    public C9040a f27793f;

    /* renamed from: h */
    private C9335d f27795h;

    /* renamed from: b */
    public final AtomicBoolean f27789b = new AtomicBoolean(false);

    /* renamed from: g */
    private long f27794g = 0;

    /* renamed from: sg.bigo.ads.core.player.a$a */
    public interface a {
        /* renamed from: a */
        void mo29530a(int i2);

        /* renamed from: a */
        void mo29531a(String str, C9039a c9039a, long j2, boolean z);

        /* renamed from: b */
        void mo29532b(int i2);
    }

    private C9330a() {
    }

    /* renamed from: a */
    private static Pair<Boolean, Integer> m31512a(InterfaceC9018n interfaceC9018n) {
        if (!interfaceC9018n.mo30175aA()) {
            return new Pair<>(Boolean.FALSE, 0);
        }
        InterfaceC8995e interfaceC8995e = C8996f.f26026a;
        if (interfaceC8995e == null || interfaceC8995e.mo29999m() == null) {
            return new Pair<>(Boolean.FALSE, 0);
        }
        return new Pair<>(Boolean.valueOf(interfaceC8995e.mo29999m().mo29983a(interfaceC9018n.mo30121s(), interfaceC9018n.mo30123u())), Integer.valueOf(interfaceC8995e.mo29999m().mo29982a(interfaceC9018n.mo30123u())));
    }

    /* renamed from: a */
    public static C9330a m31513a() {
        return f27788a;
    }

    /* renamed from: a */
    private void m31514a(File file) {
        C9041b.m30312a("filterAdFiles dir = " + file.getAbsolutePath(), (C9039a) null);
        if (file.exists()) {
            long currentTimeMillis = System.currentTimeMillis();
            String m30518c = C9077j.m30518c();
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
                C9040a c9040a = this.f27793f;
                long lastModified = file2.lastModified();
                int m30305a = c9040a.m30305a();
                long j2 = c9040a.f26189b + lastModified;
                boolean z = true;
                if (!(j2 < currentTimeMillis) && i2 < m30305a) {
                    z = false;
                }
                C9080a.m30531a(0, 3, "DownloadConfig", "needDelete lastModifiedTs=" + lastModified + ", numTmp=" + m30305a);
                if (z) {
                    C9041b.m30312a("delete expired file name = " + file2.getName(), (C9039a) null);
                    File file3 = new File(m30518c, file2.getName());
                    if (file3.exists()) {
                        C9041b.m30312a("delete expired cover name = " + file2.getName(), (C9039a) null);
                        file3.delete();
                    }
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m31515a(C9330a c9330a) {
        c9330a.m31514a(new File(C9077j.m30516b()));
    }

    /* renamed from: a */
    private static boolean m31517a(InterfaceC9018n interfaceC9018n, C9039a c9039a) {
        return TextUtils.equals(interfaceC9018n.mo30215az(), c9039a.m30301a());
    }

    /* renamed from: d */
    private static C9335d m31518d() {
        C9041b.m30312a("start HttpProxyCacheServer ServerSocket", (C9039a) null);
        return new C9335d();
    }

    /* renamed from: e */
    private void m31519e() {
        if (System.currentTimeMillis() - this.f27794g > 3600000) {
            m31522c();
        }
    }

    /* renamed from: a */
    public final void m31520a(InterfaceC9018n interfaceC9018n, a aVar) {
        String mo30212aw = interfaceC9018n.mo30212aw();
        String mo30213ax = interfaceC9018n.mo30213ax();
        Pair<Boolean, Integer> m31512a = m31512a(interfaceC9018n);
        if (C9132q.m30789a((CharSequence) mo30212aw) || C9132q.m30789a((CharSequence) mo30213ax)) {
            interfaceC9018n.mo30223g(5);
            if (((Boolean) m31512a.first).booleanValue()) {
                aVar.mo29531a("10103", null, 0L, true);
                return;
            } else {
                aVar.mo29532b(10103);
                return;
            }
        }
        this.f27790c.add(interfaceC9018n);
        this.f27791d.put(interfaceC9018n.mo30206aq(), aVar);
        C9039a c9039a = new C9039a(mo30212aw, interfaceC9018n.mo30214ay(), mo30213ax, interfaceC9018n.mo30175aA(), interfaceC9018n.mo30100aa(), m31512a);
        C9041b.m30312a("downloadMedia", c9039a);
        this.f27792e.m30319a(c9039a, false);
    }

    @Override // sg.bigo.ads.common.p461d.C9041b.b
    /* renamed from: a */
    public final void mo30325a(C9039a c9039a) {
        Iterator<InterfaceC9018n> it = this.f27790c.iterator();
        boolean z = !C9132q.m30789a((CharSequence) c9039a.f26183o);
        while (z && it.hasNext()) {
            InterfaceC9018n next = it.next();
            if (m31517a(next, c9039a)) {
                next.mo30217b(c9039a.f26183o);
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
    @Override // sg.bigo.ads.common.p461d.C9041b.b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo30326a(sg.bigo.ads.common.p461d.C9039a r27, int r28, long r29) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.C9330a.mo30326a(sg.bigo.ads.common.d.a, int, long):void");
    }

    @Override // sg.bigo.ads.common.p461d.C9041b.b
    /* renamed from: a */
    public final void mo30327a(C9039a c9039a, String str, long j2, long j3) {
        String str2;
        InterfaceC9018n interfaceC9018n;
        String str3 = str;
        C9041b.m30312a("callback download failed error= ".concat(String.valueOf(str)), c9039a);
        C9041b.m30312a("callback download failed error= ".concat(String.valueOf(str)), c9039a);
        Iterator<InterfaceC9018n> it = this.f27790c.iterator();
        boolean z = !C9132q.m30789a((CharSequence) c9039a.f26183o);
        while (it.hasNext()) {
            InterfaceC9018n next = it.next();
            if (m31517a(next, c9039a)) {
                if (z) {
                    next.mo30217b(c9039a.f26183o);
                }
                if (next != null) {
                    next.mo30223g(("Unable to download media file.".equals(str3) || "internal storage is not enough".equals(str3)) ? 5 : j3 == 0 ? 0 : 1);
                }
                a remove = this.f27791d.remove(next.mo30206aq());
                if (remove != null) {
                    if (c9039a.f26185q) {
                        C9041b.m30312a("listener is valid, execute AdProxy filltime callback", c9039a);
                        remove.mo29531a(str, c9039a, j2, true);
                        interfaceC9018n = next;
                        str2 = str3;
                    } else {
                        interfaceC9018n = next;
                        str2 = str3;
                        C9252a.m31154a(next, c9039a.f26170b, str, j2, c9039a.f26174f / 1024, 2, "video", c9039a.f26182n);
                        C9041b.m30312a("listener is valid, execute AdProxy failure callback", c9039a);
                        remove.mo29532b(C9132q.m30782a(str2, -1));
                    }
                    this.f27791d.remove(interfaceC9018n.mo30206aq());
                } else {
                    str2 = str3;
                }
                it.remove();
            } else {
                str2 = str3;
            }
            str3 = str2;
        }
        m31519e();
    }

    /* renamed from: b */
    public final C9335d m31521b() {
        C9335d c9335d = this.f27795h;
        if (c9335d != null) {
            return c9335d;
        }
        C9335d m31518d = m31518d();
        this.f27795h = m31518d;
        return m31518d;
    }

    @Override // sg.bigo.ads.common.p461d.C9041b.b
    /* renamed from: b */
    public final void mo30328b(C9039a c9039a) {
        C9041b.m30312a("callback download fill time source=", c9039a);
        C9041b.m30312a("callback download fill time", c9039a);
        boolean z = !C9132q.m30789a((CharSequence) c9039a.f26183o);
        for (InterfaceC9018n interfaceC9018n : this.f27790c) {
            if (m31517a(interfaceC9018n, c9039a)) {
                if (z) {
                    interfaceC9018n.mo30217b(c9039a.f26183o);
                }
                interfaceC9018n.mo30223g(2);
                a aVar = this.f27791d.get(interfaceC9018n.mo30206aq());
                if (aVar != null) {
                    aVar.mo29531a("", c9039a, 0L, false);
                }
            }
        }
        m31519e();
    }

    /* renamed from: c */
    public final void m31522c() {
        this.f27794g = System.currentTimeMillis();
        C9041b.m30312a("start resource delete task", (C9039a) null);
        C9060c.m30440a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C9330a.m31515a(C9330a.this);
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }
}
