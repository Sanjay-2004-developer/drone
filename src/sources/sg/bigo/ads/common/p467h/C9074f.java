package sg.bigo.ads.common.p467h;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.common.C9024b;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p461d.p462a.C9040a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9070b;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.C9101h;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p478p.C9111a;
import sg.bigo.ads.common.utils.C9119d;
import sg.bigo.ads.common.utils.C9121f;
import sg.bigo.ads.common.utils.C9122g;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.h.f */
/* loaded from: classes4.dex */
public final class C9074f {

    /* renamed from: a */
    public final Map<String, b> f26312a;

    /* renamed from: b */
    public final List<b> f26313b;

    /* renamed from: c */
    public C9040a f26314c;

    /* renamed from: d */
    final Handler f26315d;

    /* renamed from: e */
    private long f26316e;

    /* renamed from: sg.bigo.ads.common.h.f$a */
    public static class a {

        /* renamed from: a */
        private static final C9074f f26334a = new C9074f(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: sg.bigo.ads.common.h.f$b */
    public class b {

        /* renamed from: a */
        final String f26335a;

        /* renamed from: b */
        final String f26336b;

        /* renamed from: c */
        final boolean f26337c;

        /* renamed from: d */
        volatile boolean f26338d;

        /* renamed from: f */
        private final List<InterfaceC9073e> f26340f;

        /* renamed from: g */
        private final Object f26341g;

        private b(String str, String str2, boolean z, InterfaceC9073e interfaceC9073e) {
            ArrayList arrayList = new ArrayList();
            this.f26340f = arrayList;
            this.f26338d = false;
            this.f26341g = new Object();
            this.f26335a = str;
            this.f26336b = str2;
            this.f26337c = z;
            arrayList.add(interfaceC9073e);
        }

        /* synthetic */ b(C9074f c9074f, String str, String str2, boolean z, InterfaceC9073e interfaceC9073e, byte b2) {
            this(str, str2, z, interfaceC9073e);
        }

        /* renamed from: a */
        static /* synthetic */ void m30495a(b bVar, int i2, String str, String str2) {
            synchronized (bVar.f26341g) {
                C9080a.m30531a(0, 5, "ImageLoader", "Failed to download image: " + bVar.f26335a);
                Iterator<InterfaceC9073e> it = bVar.f26340f.iterator();
                while (it.hasNext()) {
                    it.next().mo29500a(i2, str, str2);
                }
                C9074f.this.f26312a.remove(bVar.f26335a);
                C9074f.this.m30490a();
            }
        }

        /* renamed from: a */
        static /* synthetic */ void m30496a(b bVar, final Bitmap bitmap, final String str, final long j2, final String str2) {
            synchronized (bVar.f26341g) {
                C9080a.m30531a(0, 4, "ImageLoader", "Succeed to download image: " + bVar.f26335a);
                for (final InterfaceC9073e interfaceC9073e : bVar.f26340f) {
                    C9074f.this.f26315d.post(new Runnable() { // from class: sg.bigo.ads.common.h.f.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC9073e.mo29501a(bitmap, new C9072d(1, str, j2, str2));
                        }
                    });
                }
                C9074f.this.f26312a.remove(bVar.f26335a);
                C9074f.this.m30490a();
            }
        }

        /* renamed from: a */
        final void m30497a(InterfaceC9073e interfaceC9073e) {
            synchronized (this.f26341g) {
                this.f26340f.add(interfaceC9073e);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f26335a.equals(((b) obj).f26335a);
        }
    }

    private C9074f() {
        this.f26312a = new ConcurrentHashMap();
        this.f26313b = new CopyOnWriteArrayList();
        this.f26316e = -1L;
        this.f26315d = new Handler(Looper.getMainLooper());
        this.f26314c = new C9040a();
    }

    /* synthetic */ C9074f(byte b2) {
        this();
    }

    /* renamed from: a */
    static File m30486a(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        Throwable th;
        String m30519d = C9077j.m30519d();
        C9121f.m30730a(m30519d, str);
        File file = new File(m30519d, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (IOException unused) {
        } catch (Throwable th2) {
            fileOutputStream = null;
            th = th2;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.flush();
            C9122g.m30740a((Closeable) inputStream);
            C9122g.m30740a(fileOutputStream);
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            C9122g.m30740a((Closeable) inputStream);
            C9122g.m30740a(fileOutputStream2);
            return file;
        } catch (Throwable th3) {
            th = th3;
            C9122g.m30740a((Closeable) inputStream);
            C9122g.m30740a(fileOutputStream);
            throw th;
        }
        return file;
    }

    /* renamed from: a */
    static String m30487a(String str) {
        return C9077j.m30519d() + File.separator + str;
    }

    /* renamed from: a */
    static String m30488a(String str, String str2) {
        return !TextUtils.isEmpty(str2) ? str2 : String.valueOf(str.hashCode());
    }

    /* renamed from: b */
    private void m30489b(final String str, final boolean z, final InterfaceC9073e interfaceC9073e) {
        final String m30488a = m30488a(str, (String) null);
        final String m30487a = m30487a(m30488a);
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.common.h.f.2

            /* renamed from: e */
            final /* synthetic */ String f26324e = null;

            @Override // java.lang.Runnable
            public final void run() {
                C9070b c9070b;
                final C9024b m30721b = C9119d.m30721b(m30487a);
                if (m30721b == null) {
                    C9074f.this.m30491a(str, this.f26324e, z, interfaceC9073e);
                    return;
                }
                c9070b = C9070b.a.f26307a;
                c9070b.m30482a(m30488a, m30721b);
                final long m30727a = C9121f.m30727a(m30487a, 2);
                C9080a.m30531a(0, 3, "ImageLoader", "Obtain the bitmap from local file, mimeType=" + m30721b.f26102b);
                C9074f.this.f26315d.post(new Runnable() { // from class: sg.bigo.ads.common.h.f.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC9073e.mo29501a(m30721b.f26101a, new C9072d(0, m30721b.f26102b, m30727a, m30721b.f26103c));
                    }
                });
                new File(m30487a).setLastModified(System.currentTimeMillis());
                C9074f.this.m30493b();
            }
        });
    }

    /* renamed from: a */
    final synchronized void m30490a() {
        if (this.f26313b.isEmpty()) {
            return;
        }
        C9080a.m30531a(0, 3, "ImageLoader", "scheduleDownload");
        while (true) {
            if (!(this.f26312a.size() < this.f26314c.f26188a)) {
                C9080a.m30531a(0, 3, "ImageLoader", "Current size of waiting list: " + this.f26313b.size());
                return;
            } else {
                if (this.f26313b.isEmpty()) {
                    return;
                }
                final b remove = this.f26313b.remove(0);
                this.f26312a.put(remove.f26335a, remove);
                C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.common.h.f.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        final b bVar = remove;
                        if (bVar.f26338d) {
                            return;
                        }
                        bVar.f26338d = true;
                        C9088a c9088a = new C9088a(C9111a.m30665a(), new C9091d(bVar.f26335a), bVar.f26337c);
                        c9088a.f26403g = RunnableC9086e.m30567h();
                        C9100g.m30590a(c9088a, new AbstractC9087b<C9088a, C9093a>() { // from class: sg.bigo.ads.common.h.f.b.2
                            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
                            /* renamed from: a */
                            public final /* bridge */ /* synthetic */ C9093a mo30373a(C9093a c9093a) {
                                return c9093a;
                            }

                            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
                            /* renamed from: a */
                            public final /* synthetic */ void mo30374a(C9088a c9088a2, C9093a c9093a) {
                                C9070b c9070b;
                                C9093a c9093a2 = c9093a;
                                b.this.f26338d = false;
                                String m30585a = c9093a2.m30585a("Content-Type");
                                C9080a.m30531a(0, 4, "ImageLoader", "Content-Type:".concat(String.valueOf(m30585a)));
                                if (Build.VERSION.SDK_INT == 28 && "image/webp".equalsIgnoreCase(m30585a)) {
                                    b.m30495a(b.this, IronSourceConstants.RV_AD_UNIT_CAPPED, "Not support parsing webp images in Android P.", m30585a);
                                    return;
                                }
                                String m30488a = C9074f.m30488a(b.this.f26335a, b.this.f26336b);
                                InputStream inputStream = c9093a2.f26411b;
                                C9024b m30721b = inputStream == null ? null : C9119d.m30721b(C9074f.m30486a(inputStream, m30488a).getPath());
                                if (m30721b == null) {
                                    b.m30495a(b.this, 1304, "Failed to parse image.", m30585a);
                                    return;
                                }
                                C9080a.m30531a(0, 4, "ImageLoader", "mimeType:" + m30721b.f26102b);
                                if (C9132q.m30789a((CharSequence) m30721b.f26102b)) {
                                    m30721b.f26102b = m30585a;
                                }
                                c9070b = C9070b.a.f26307a;
                                c9070b.m30482a(m30488a, m30721b);
                                b.m30496a(b.this, m30721b.f26101a, m30721b.f26102b, C9121f.m30727a(C9074f.m30487a(m30488a), 2), m30721b.f26103c);
                                C9074f.this.m30493b();
                            }

                            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
                            /* renamed from: a */
                            public final /* synthetic */ void mo30375a(C9088a c9088a2, C9101h c9101h) {
                                b.this.f26338d = false;
                                b.m30495a(b.this, c9101h.f26427a, c9101h.getMessage(), "");
                            }
                        });
                    }
                });
            }
        }
    }

    /* renamed from: a */
    final void m30491a(String str, String str2, boolean z, InterfaceC9073e interfaceC9073e) {
        if (!URLUtil.isNetworkUrl(str)) {
            interfaceC9073e.mo29500a(IronSourceConstants.RV_AUCTION_FAILED, "Unknown scheme.", "");
            return;
        }
        if (this.f26314c.m30307b()) {
            interfaceC9073e.mo29500a(IronSourceConstants.RV_AUCTION_SUCCESS, "Unable to download image.", "");
            return;
        }
        C9080a.m30531a(0, 3, "ImageLoader", "Obtain the bitmap through network.");
        if (this.f26312a.containsKey(str)) {
            C9080a.m30531a(0, 3, "ImageLoader", "The target url is already in the requesting list: ".concat(String.valueOf(str)));
            b bVar = this.f26312a.get(str);
            if (bVar != null) {
                bVar.m30497a(interfaceC9073e);
                return;
            }
            return;
        }
        b bVar2 = new b(this, str, str2, z, interfaceC9073e, (byte) 0);
        int indexOf = this.f26313b.indexOf(bVar2);
        if (indexOf < 0) {
            this.f26313b.add(bVar2);
            m30490a();
        } else {
            C9080a.m30531a(0, 3, "ImageLoader", "The target url is already in the waiting list: ".concat(String.valueOf(str)));
            this.f26313b.get(indexOf).m30497a(interfaceC9073e);
        }
    }

    /* renamed from: a */
    final void m30492a(String str, boolean z, final InterfaceC9073e interfaceC9073e) {
        C9070b c9070b;
        C9070b c9070b2;
        String m30488a = m30488a(str, (String) null);
        c9070b = C9070b.a.f26307a;
        final C9024b m30481a = c9070b.m30481a(m30488a);
        if (m30481a != null) {
            if (!m30481a.f26101a.isRecycled()) {
                C9080a.m30531a(0, 3, "ImageLoader", "Get bitmap from cache, mimeType=" + m30481a.f26102b);
                this.f26315d.post(new Runnable() { // from class: sg.bigo.ads.common.h.f.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC9073e.mo29501a(m30481a.f26101a, new C9072d(2, m30481a.f26102b, 0L, m30481a.f26103c));
                    }
                });
                return;
            }
            c9070b2 = C9070b.a.f26307a;
            c9070b2.m30483b(m30488a);
        }
        if (C9121f.m30732b(m30487a(m30488a))) {
            m30489b(str, z, interfaceC9073e);
        } else {
            m30491a(str, null, z, interfaceC9073e);
        }
    }

    /* renamed from: b */
    public final synchronized void m30493b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f26316e > 3600000) {
            this.f26316e = currentTimeMillis;
            C9060c.m30439a(0, new Runnable() { // from class: sg.bigo.ads.common.h.f.4
                @Override // java.lang.Runnable
                public final void run() {
                    File[] listFiles;
                    final C9074f c9074f = C9074f.this;
                    if (C9060c.m30446b()) {
                        return;
                    }
                    C9080a.m30531a(0, 3, "ImageLoader", "Start check and delete expired images.");
                    File file = new File(C9077j.m30519d());
                    if (!file.exists() || (listFiles = file.listFiles()) == null) {
                        return;
                    }
                    Arrays.sort(listFiles, new Comparator<File>() { // from class: sg.bigo.ads.common.h.f.5
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(File file2, File file3) {
                            long lastModified = file2.lastModified() - file3.lastModified();
                            if (lastModified > 0) {
                                return -1;
                            }
                            return lastModified == 0 ? 0 : 1;
                        }
                    });
                    long currentTimeMillis2 = System.currentTimeMillis() - c9074f.f26314c.f26189b;
                    for (int i2 = 0; i2 < listFiles.length; i2++) {
                        File file2 = listFiles[i2];
                        if (i2 >= c9074f.f26314c.m30305a() || file2.lastModified() <= currentTimeMillis2) {
                            file2.delete();
                        }
                    }
                }
            });
        }
    }
}
