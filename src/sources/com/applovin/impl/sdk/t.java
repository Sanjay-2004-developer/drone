package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.sdk.e.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class t {
    private final String TAG = "FileManager";
    private final Object aEU = new Object();
    private final Set<String> aEV = new HashSet();
    private final x logger;
    private final n sdk;

    t(n nVar) {
        this.sdk = nVar;
        this.logger = nVar.BN();
    }

    public File a(String str, Context context) {
        return a(str, true, context);
    }

    private File a(String str, boolean z, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (x.Fn()) {
                this.logger.f("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (x.Fn()) {
            this.logger.f("FileManager", "Looking up cached resource: " + str);
        }
        String replace = str.contains("icon") ? str.replace("/", "_").replace(".", "_") : str;
        File K = K(context);
        File file = new File(K, replace);
        if (com.applovin.impl.sdk.utils.u.a(com.applovin.impl.sdk.c.b.aLU, this.sdk)) {
            boolean z2 = file.length() == 0;
            boolean equals = str.equals(".nomedia");
            if (file.exists() && z2 && !equals) {
                this.sdk.Cs().a(r.a.FILE_ERROR, "removeEmptyCachedResource", file.getAbsolutePath());
                b(file);
            }
        }
        if (z) {
            try {
                K.mkdirs();
            } catch (Throwable th) {
                if (x.Fn()) {
                    this.logger.c("FileManager", "Unable to make cache directory at " + K, th);
                }
                this.sdk.Cs().d("FileManager", "createCacheDir", th);
                return null;
            }
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    public String a(File file) {
        FileInputStream fileInputStream;
        if (file == null) {
            return null;
        }
        boolean Fn = x.Fn();
        ?? r2 = Fn;
        if (Fn) {
            x xVar = this.logger;
            xVar.f("FileManager", "Reading resource from filesystem: " + file.getName());
            r2 = xVar;
        }
        try {
            try {
                c(file);
                fileInputStream = new FileInputStream(file);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = fileInputStream.read(bArr, 0, 8192);
                        if (read >= 0) {
                            try {
                                byteArrayOutputStream.write(bArr, 0, read);
                            } catch (Throwable th) {
                                com.applovin.impl.sdk.utils.u.a((Closeable) byteArrayOutputStream, this.sdk);
                                this.sdk.Cs().d("FileManager", "readFile", th);
                                com.applovin.impl.sdk.utils.u.a((Closeable) fileInputStream, this.sdk);
                                d(file);
                                return null;
                            }
                        } else {
                            String byteArrayOutputStream2 = byteArrayOutputStream.toString(C.UTF8_NAME);
                            com.applovin.impl.sdk.utils.u.a((Closeable) fileInputStream, this.sdk);
                            d(file);
                            return byteArrayOutputStream2;
                        }
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    if (x.Fn()) {
                        this.logger.g("FileManager", "File not found. " + e);
                    }
                    this.sdk.Cs().d("FileManager", "readFileNotFound", e);
                    com.applovin.impl.sdk.utils.u.a((Closeable) fileInputStream, this.sdk);
                    d(file);
                    return null;
                } catch (IOException e3) {
                    e = e3;
                    if (x.Fn()) {
                        this.logger.f("FileManager", "Failed to read file: " + file.getName() + e);
                    }
                    this.sdk.Cs().d("FileManager", "readFileIO", e);
                    com.applovin.impl.sdk.utils.u.a((Closeable) fileInputStream, this.sdk);
                    d(file);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (x.Fn()) {
                        this.logger.c("FileManager", "Unknown failure to read file.", th);
                    }
                    this.sdk.Cs().d("FileManager", "readFile", th);
                    com.applovin.impl.sdk.utils.u.a((Closeable) fileInputStream, this.sdk);
                    d(file);
                    return null;
                }
            } catch (Throwable th3) {
                com.applovin.impl.sdk.utils.u.a((Closeable) r2, this.sdk);
                d(file);
                throw th3;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
            fileInputStream = null;
        } catch (IOException e5) {
            e = e5;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010e A[Catch: all -> 0x0173, TRY_LEAVE, TryCatch #1 {all -> 0x0173, blocks: (B:53:0x0108, B:55:0x010e), top: B:52:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.io.InputStream r11, java.io.File r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.t.a(java.io.InputStream, java.io.File, boolean):boolean");
    }

    public boolean a(File file, String str, List<String> list, com.applovin.impl.sdk.d.e eVar) {
        return a(file, str, list, true, eVar);
    }

    private boolean a(File file, String str, List<String> list, boolean z, com.applovin.impl.sdk.d.e eVar) {
        InputStream inputStream;
        if (g(file)) {
            if (x.Fn()) {
                this.logger.f("FileManager", "File exists for " + str);
            }
            if (eVar == null) {
                return true;
            }
            eVar.bX(file.length());
            return true;
        }
        try {
            inputStream = a(str, list, z, eVar);
            try {
                boolean a2 = a(inputStream, file);
                com.applovin.impl.sdk.utils.u.a((Closeable) inputStream, this.sdk);
                return a2;
            } catch (Throwable th) {
                th = th;
                com.applovin.impl.sdk.utils.u.a((Closeable) inputStream, this.sdk);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public InputStream a(String str, List<String> list, boolean z, com.applovin.impl.sdk.d.e eVar) {
        if (z && !com.applovin.impl.sdk.utils.u.d(str, list)) {
            if (x.Fn()) {
                this.logger.f("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            }
            return null;
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aNN)).booleanValue() && !str.contains(DtbConstants.HTTPS)) {
            if (x.Fn()) {
                this.logger.h("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            }
            str = str.replace("http://", DtbConstants.HTTPS);
        }
        if (x.Fn()) {
            this.logger.f("FileManager", "Loading " + str + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aNL)).intValue());
            httpURLConnection.setReadTimeout(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aNM)).intValue());
            httpURLConnection.setDefaultUseCaches(true);
            httpURLConnection.setUseCaches(true);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            int responseCode = httpURLConnection.getResponseCode();
            eVar.gO(responseCode);
            this.sdk.Cs().b(str, "loadResource", responseCode);
            if (responseCode >= 200 && responseCode < 300) {
                if (x.Fn()) {
                    this.logger.f("FileManager", "Opened stream to resource " + str);
                }
                return httpURLConnection.getInputStream();
            }
            return null;
        } catch (Throwable th) {
            if (x.Fn()) {
                this.logger.c("FileManager", "Error loading " + str, th);
            }
            this.sdk.Cs().d("FileManager", "loadResource-" + str, th);
            eVar.p(th);
            return null;
        }
    }

    public boolean a(InputStream inputStream, File file) {
        if (file == null) {
            return false;
        }
        if (x.Fn()) {
            this.logger.f("FileManager", "Caching " + file.getAbsolutePath() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        if (!a(inputStream, file, false)) {
            if (x.Fn()) {
                this.logger.i("FileManager", "Unable to cache " + file.getAbsolutePath());
            }
            return false;
        }
        if (!x.Fn()) {
            return true;
        }
        this.logger.f("FileManager", "Caching completed for " + file);
        return true;
    }

    public String a(Context context, String str, String str2, List<String> list, boolean z, com.applovin.impl.sdk.d.e eVar) {
        return a(context, str, str2, list, z, false, eVar);
    }

    public String a(Context context, String str, String str2, List<String> list, boolean z, boolean z2, com.applovin.impl.sdk.d.e eVar) {
        if (!StringUtils.isValidString(str)) {
            if (x.Fn()) {
                this.logger.f("FileManager", "Nothing to cache, skipping...");
            }
            this.sdk.Cs().a(r.a.FILE_ERROR, "cacheResource", (String) null);
            return null;
        }
        String a2 = com.applovin.impl.sdk.utils.u.a(Uri.parse(str), str2, this.sdk);
        File a3 = a(a2, context);
        if (!a(a3, str, list, z, eVar)) {
            return null;
        }
        if (x.Fn()) {
            this.logger.f("FileManager", "Caching succeeded for file " + a2);
        }
        return z2 ? Uri.fromFile(a3).toString() : a2;
    }

    public void H(Context context) {
        if (Fa() && this.sdk.Bp()) {
            if (x.Fn()) {
                this.logger.f("FileManager", "Compacting cache...");
            }
            a(I(context), context);
        }
    }

    private long I(Context context) {
        boolean z;
        long EZ = EZ();
        boolean z2 = EZ != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List<String> b2 = this.sdk.b(com.applovin.impl.sdk.c.b.aLO);
        long j2 = 0;
        for (File file : J(context)) {
            if (!z2 || b2.contains(file.getName()) || e(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= EZ) {
                z = false;
            } else {
                if (x.Fn()) {
                    this.logger.f("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                z = b(file);
            }
            if (z) {
                this.sdk.BR().a(com.applovin.impl.sdk.d.f.aSY);
            } else {
                j2 += file.length();
            }
        }
        return j2;
    }

    private void a(long j2, Context context) {
        if (Fa()) {
            long intValue = ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aLK)).intValue();
            if (intValue == -1) {
                if (x.Fn()) {
                    this.logger.f("FileManager", "Cache has no maximum size set; skipping drop...");
                }
            } else {
                if (bO(j2) > intValue) {
                    if (x.Fn()) {
                        this.logger.f("FileManager", "Cache has exceeded maximum size; dropping...");
                    }
                    Iterator<File> it = J(context).iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                    this.sdk.BR().a(com.applovin.impl.sdk.d.f.aSZ);
                    return;
                }
                if (x.Fn()) {
                    this.logger.f("FileManager", "Cache is present but under size limit; not dropping...");
                }
            }
        }
    }

    public void b(final com.applovin.impl.sdk.ad.e eVar, final Context context) {
        this.sdk.BO().a(new com.applovin.impl.sdk.e.ab(this.sdk, false, "removeCachedResourcesForAd", new Runnable() { // from class: com.applovin.impl.sdk.t$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                t.this.e(eVar, context);
            }
        }), q.b.BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(com.applovin.impl.sdk.ad.e eVar, Context context) {
        ArrayList arrayList = new ArrayList(eVar.Gn());
        arrayList.add(eVar.FI());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b(a(((Uri) it.next()).getLastPathSegment(), context));
        }
    }

    public void c(final com.applovin.impl.sdk.ad.e eVar, final Context context) {
        this.sdk.BO().a(new com.applovin.impl.sdk.e.ab(this.sdk, false, "removeCachedVideoResourceForAd", new Runnable() { // from class: com.applovin.impl.sdk.t$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                t.this.d(eVar, context);
            }
        }), q.b.BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.applovin.impl.sdk.ad.e eVar, Context context) {
        b(a(eVar.FI().getLastPathSegment(), context));
    }

    private boolean b(File file) {
        if (x.Fn()) {
            this.logger.f("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            c(file);
            boolean delete = file.delete();
            if (!delete) {
                this.sdk.Cs().a(r.a.FILE_ERROR, "removeFile", file.getAbsolutePath());
            }
            return delete;
        } catch (Throwable th) {
            try {
                if (x.Fn()) {
                    this.logger.c("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.sdk.Cs().d("FileManager", "removeFile", th);
                d(file);
                return false;
            } finally {
                d(file);
            }
        }
    }

    private long EZ() {
        long longValue = ((Long) this.sdk.a(com.applovin.impl.sdk.c.b.aLJ)).longValue();
        if (longValue < 0 || !Fa()) {
            return -1L;
        }
        return longValue;
    }

    private boolean Fa() {
        return ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aLI)).booleanValue();
    }

    private long bO(long j2) {
        return j2 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    private void c(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            boolean add = this.aEV.add(absolutePath);
            while (!add) {
                try {
                    this.aEU.wait();
                    add = this.aEV.add(absolutePath);
                } catch (InterruptedException e2) {
                    if (x.Fn()) {
                        this.logger.c("FileManager", "Lock '" + absolutePath + "' interrupted", e2);
                    }
                    throw new RuntimeException(e2);
                }
            }
        }
    }

    private void d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            if (!this.aEV.remove(absolutePath)) {
                this.sdk.Cs().a(r.a.FILE_ERROR, "unlockFile", absolutePath);
            }
            this.aEU.notifyAll();
        }
    }

    private boolean e(File file) {
        boolean contains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            contains = this.aEV.contains(absolutePath);
        }
        return contains;
    }

    private boolean f(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            if (this.aEV.contains(absolutePath)) {
                return false;
            }
            c(file);
            return true;
        }
    }

    private List<File> J(Context context) {
        File[] listFiles;
        File K = K(context);
        if (K.isDirectory() && (listFiles = K.listFiles()) != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.emptyList();
    }

    private File K(Context context) {
        return new File(context.getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    public boolean b(String str, Context context) {
        boolean z = false;
        File a2 = a(str, false, context);
        if (!f(a2)) {
            return false;
        }
        if (a2.exists() && !a2.isDirectory()) {
            z = true;
        }
        d(a2);
        return z;
    }

    public boolean c(String str, Context context) {
        return g(a(str, false, context));
    }

    public boolean g(File file) {
        if (!com.applovin.impl.sdk.utils.u.a(com.applovin.impl.sdk.c.b.aLZ, this.sdk)) {
            return (file == null || !file.exists() || file.isDirectory()) ? false : true;
        }
        if (file == null) {
            return false;
        }
        com.applovin.impl.sdk.utils.u.LE();
        c(file);
        boolean z = file.exists() && !file.isDirectory();
        d(file);
        return z;
    }

    public void L(Context context) {
        try {
            a(".nomedia", context);
            File file = new File(K(context), ".nomedia");
            if (g(file)) {
                return;
            }
            if (x.Fn()) {
                this.logger.f("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (x.Fn()) {
                this.logger.i("FileManager", "Failed to create .nomedia file");
            }
            this.sdk.Cs().a(r.a.FILE_ERROR, "createNoMediaFile", (String) null);
        } catch (IOException e2) {
            if (x.Fn()) {
                this.logger.c("FileManager", "Failed to create .nomedia file", e2);
            }
        }
    }
}
