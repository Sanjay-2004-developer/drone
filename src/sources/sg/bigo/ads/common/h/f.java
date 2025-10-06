package sg.bigo.ads.common.h;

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
import sg.bigo.ads.common.h.b;
import sg.bigo.ads.common.j;
import sg.bigo.ads.common.l.h;
import sg.bigo.ads.common.utils.g;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, b> f18540a;

    /* renamed from: b, reason: collision with root package name */
    public final List<b> f18541b;

    /* renamed from: c, reason: collision with root package name */
    public sg.bigo.ads.common.d.a.a f18542c;

    /* renamed from: d, reason: collision with root package name */
    final Handler f18543d;

    /* renamed from: e, reason: collision with root package name */
    private long f18544e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final f f18562a = new f(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        final String f18563a;

        /* renamed from: b, reason: collision with root package name */
        final String f18564b;

        /* renamed from: c, reason: collision with root package name */
        final boolean f18565c;

        /* renamed from: d, reason: collision with root package name */
        volatile boolean f18566d;

        /* renamed from: f, reason: collision with root package name */
        private final List<e> f18568f;

        /* renamed from: g, reason: collision with root package name */
        private final Object f18569g;

        private b(String str, String str2, boolean z, e eVar) {
            ArrayList arrayList = new ArrayList();
            this.f18568f = arrayList;
            this.f18566d = false;
            this.f18569g = new Object();
            this.f18563a = str;
            this.f18564b = str2;
            this.f18565c = z;
            arrayList.add(eVar);
        }

        /* synthetic */ b(f fVar, String str, String str2, boolean z, e eVar, byte b2) {
            this(str, str2, z, eVar);
        }

        static /* synthetic */ void a(b bVar, int i2, String str, String str2) {
            synchronized (bVar.f18569g) {
                sg.bigo.ads.common.k.a.a(0, 5, "ImageLoader", "Failed to download image: " + bVar.f18563a);
                Iterator<e> it = bVar.f18568f.iterator();
                while (it.hasNext()) {
                    it.next().a(i2, str, str2);
                }
                f.this.f18540a.remove(bVar.f18563a);
                f.this.a();
            }
        }

        static /* synthetic */ void a(b bVar, final Bitmap bitmap, final String str, final long j2, final String str2) {
            synchronized (bVar.f18569g) {
                sg.bigo.ads.common.k.a.a(0, 4, "ImageLoader", "Succeed to download image: " + bVar.f18563a);
                for (final e eVar : bVar.f18568f) {
                    f.this.f18543d.post(new Runnable() { // from class: sg.bigo.ads.common.h.f.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            eVar.a(bitmap, new d(1, str, j2, str2));
                        }
                    });
                }
                f.this.f18540a.remove(bVar.f18563a);
                f.this.a();
            }
        }

        final void a(e eVar) {
            synchronized (this.f18569g) {
                this.f18568f.add(eVar);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f18563a.equals(((b) obj).f18563a);
        }
    }

    private f() {
        this.f18540a = new ConcurrentHashMap();
        this.f18541b = new CopyOnWriteArrayList();
        this.f18544e = -1L;
        this.f18543d = new Handler(Looper.getMainLooper());
        this.f18542c = new sg.bigo.ads.common.d.a.a();
    }

    /* synthetic */ f(byte b2) {
        this();
    }

    static File a(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        Throwable th;
        String d2 = j.d();
        sg.bigo.ads.common.utils.f.a(d2, str);
        File file = new File(d2, str);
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
            g.a((Closeable) inputStream);
            g.a(fileOutputStream);
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            g.a((Closeable) inputStream);
            g.a(fileOutputStream2);
            return file;
        } catch (Throwable th3) {
            th = th3;
            g.a((Closeable) inputStream);
            g.a(fileOutputStream);
            throw th;
        }
        return file;
    }

    static String a(String str) {
        return j.d() + File.separator + str;
    }

    static String a(String str, String str2) {
        return !TextUtils.isEmpty(str2) ? str2 : String.valueOf(str.hashCode());
    }

    private void b(final String str, final boolean z, final e eVar) {
        final String a2 = a(str, (String) null);
        final String a3 = a(a2);
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.common.h.f.2

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f18552e = null;

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.h.b bVar;
                final sg.bigo.ads.common.b b2 = sg.bigo.ads.common.utils.d.b(a3);
                if (b2 == null) {
                    f.this.a(str, this.f18552e, z, eVar);
                    return;
                }
                bVar = b.a.f18535a;
                bVar.a(a2, b2);
                final long a4 = sg.bigo.ads.common.utils.f.a(a3, 2);
                sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "Obtain the bitmap from local file, mimeType=" + b2.f18330b);
                f.this.f18543d.post(new Runnable() { // from class: sg.bigo.ads.common.h.f.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        eVar.a(b2.f18329a, new d(0, b2.f18330b, a4, b2.f18331c));
                    }
                });
                new File(a3).setLastModified(System.currentTimeMillis());
                f.this.b();
            }
        });
    }

    final synchronized void a() {
        if (this.f18541b.isEmpty()) {
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "scheduleDownload");
        while (true) {
            if (!(this.f18540a.size() < this.f18542c.f18416a)) {
                sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "Current size of waiting list: " + this.f18541b.size());
                return;
            } else {
                if (this.f18541b.isEmpty()) {
                    return;
                }
                final b remove = this.f18541b.remove(0);
                this.f18540a.put(remove.f18563a, remove);
                sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.common.h.f.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        final b bVar = remove;
                        if (bVar.f18566d) {
                            return;
                        }
                        bVar.f18566d = true;
                        sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(sg.bigo.ads.common.p.a.a(), new sg.bigo.ads.common.l.b.d(bVar.f18563a), bVar.f18565c);
                        aVar.f18631g = sg.bigo.ads.common.l.a.e.h();
                        sg.bigo.ads.common.l.g.a(aVar, new sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.a, sg.bigo.ads.common.l.c.a>() { // from class: sg.bigo.ads.common.h.f.b.2
                            @Override // sg.bigo.ads.common.l.b
                            public final /* bridge */ /* synthetic */ sg.bigo.ads.common.l.c.a a(sg.bigo.ads.common.l.c.a aVar2) {
                                return aVar2;
                            }

                            @Override // sg.bigo.ads.common.l.b
                            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, sg.bigo.ads.common.l.c.a aVar3) {
                                sg.bigo.ads.common.h.b bVar2;
                                sg.bigo.ads.common.l.c.a aVar4 = aVar3;
                                b.this.f18566d = false;
                                String a2 = aVar4.a("Content-Type");
                                sg.bigo.ads.common.k.a.a(0, 4, "ImageLoader", "Content-Type:".concat(String.valueOf(a2)));
                                if (Build.VERSION.SDK_INT == 28 && "image/webp".equalsIgnoreCase(a2)) {
                                    b.a(b.this, IronSourceConstants.RV_AD_UNIT_CAPPED, "Not support parsing webp images in Android P.", a2);
                                    return;
                                }
                                String a3 = f.a(b.this.f18563a, b.this.f18564b);
                                InputStream inputStream = aVar4.f18639b;
                                sg.bigo.ads.common.b b2 = inputStream == null ? null : sg.bigo.ads.common.utils.d.b(f.a(inputStream, a3).getPath());
                                if (b2 == null) {
                                    b.a(b.this, 1304, "Failed to parse image.", a2);
                                    return;
                                }
                                sg.bigo.ads.common.k.a.a(0, 4, "ImageLoader", "mimeType:" + b2.f18330b);
                                if (q.a((CharSequence) b2.f18330b)) {
                                    b2.f18330b = a2;
                                }
                                bVar2 = b.a.f18535a;
                                bVar2.a(a3, b2);
                                b.a(b.this, b2.f18329a, b2.f18330b, sg.bigo.ads.common.utils.f.a(f.a(a3), 2), b2.f18331c);
                                f.this.b();
                            }

                            @Override // sg.bigo.ads.common.l.b
                            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, h hVar) {
                                b.this.f18566d = false;
                                b.a(b.this, hVar.f18655a, hVar.getMessage(), "");
                            }
                        });
                    }
                });
            }
        }
    }

    final void a(String str, String str2, boolean z, e eVar) {
        if (!URLUtil.isNetworkUrl(str)) {
            eVar.a(IronSourceConstants.RV_AUCTION_FAILED, "Unknown scheme.", "");
            return;
        }
        if (this.f18542c.b()) {
            eVar.a(IronSourceConstants.RV_AUCTION_SUCCESS, "Unable to download image.", "");
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "Obtain the bitmap through network.");
        if (this.f18540a.containsKey(str)) {
            sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "The target url is already in the requesting list: ".concat(String.valueOf(str)));
            b bVar = this.f18540a.get(str);
            if (bVar != null) {
                bVar.a(eVar);
                return;
            }
            return;
        }
        b bVar2 = new b(this, str, str2, z, eVar, (byte) 0);
        int indexOf = this.f18541b.indexOf(bVar2);
        if (indexOf < 0) {
            this.f18541b.add(bVar2);
            a();
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "The target url is already in the waiting list: ".concat(String.valueOf(str)));
            this.f18541b.get(indexOf).a(eVar);
        }
    }

    final void a(String str, boolean z, final e eVar) {
        sg.bigo.ads.common.h.b bVar;
        sg.bigo.ads.common.h.b bVar2;
        String a2 = a(str, (String) null);
        bVar = b.a.f18535a;
        final sg.bigo.ads.common.b a3 = bVar.a(a2);
        if (a3 != null) {
            if (!a3.f18329a.isRecycled()) {
                sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "Get bitmap from cache, mimeType=" + a3.f18330b);
                this.f18543d.post(new Runnable() { // from class: sg.bigo.ads.common.h.f.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        eVar.a(a3.f18329a, new d(2, a3.f18330b, 0L, a3.f18331c));
                    }
                });
                return;
            }
            bVar2 = b.a.f18535a;
            bVar2.b(a2);
        }
        if (sg.bigo.ads.common.utils.f.b(a(a2))) {
            b(str, z, eVar);
        } else {
            a(str, null, z, eVar);
        }
    }

    public final synchronized void b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f18544e > 3600000) {
            this.f18544e = currentTimeMillis;
            sg.bigo.ads.common.f.c.a(0, new Runnable() { // from class: sg.bigo.ads.common.h.f.4
                @Override // java.lang.Runnable
                public final void run() {
                    File[] listFiles;
                    final f fVar = f.this;
                    if (sg.bigo.ads.common.f.c.b()) {
                        return;
                    }
                    sg.bigo.ads.common.k.a.a(0, 3, "ImageLoader", "Start check and delete expired images.");
                    File file = new File(j.d());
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
                    long currentTimeMillis2 = System.currentTimeMillis() - fVar.f18542c.f18417b;
                    for (int i2 = 0; i2 < listFiles.length; i2++) {
                        File file2 = listFiles[i2];
                        if (i2 >= fVar.f18542c.a() || file2.lastModified() <= currentTimeMillis2) {
                            file2.delete();
                        }
                    }
                }
            });
        }
    }
}
