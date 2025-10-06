package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1718e;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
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

/* renamed from: com.applovin.impl.sdk.t */
/* loaded from: classes.dex */
public class C1789t {
    private final String TAG = "FileManager";
    private final Object aEU = new Object();
    private final Set<String> aEV = new HashSet();
    private final C1820x logger;
    private final C1760n sdk;

    C1789t(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: a */
    public File m9586a(String str, Context context) {
        return m9573a(str, true, context);
    }

    /* renamed from: a */
    private File m9573a(String str, boolean z, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("FileManager", "Looking up cached resource: " + str);
        }
        String replace = str.contains("icon") ? str.replace("/", "_").replace(".", "_") : str;
        File m9572K = m9572K(context);
        File file = new File(m9572K, replace);
        if (AbstractC1812u.m9926a(C1709b.aLU, this.sdk)) {
            boolean z2 = file.length() == 0;
            boolean equals = str.equals(".nomedia");
            if (file.exists() && z2 && !equals) {
                this.sdk.m9156Cs().m9558a(C1787r.a.FILE_ERROR, "removeEmptyCachedResource", file.getAbsolutePath());
                m9576b(file);
            }
        }
        if (z) {
            try {
                m9572K.mkdirs();
            } catch (Throwable th) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c("FileManager", "Unable to make cache directory at " + m9572K, th);
                }
                this.sdk.m9156Cs().m9562d("FileManager", "createCacheDir", th);
                return null;
            }
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* renamed from: a */
    public String m9590a(File file) {
        FileInputStream fileInputStream;
        if (file == null) {
            return null;
        }
        boolean m10022Fn = C1820x.m10022Fn();
        ?? r2 = m10022Fn;
        if (m10022Fn) {
            C1820x c1820x = this.logger;
            c1820x.m10033f("FileManager", "Reading resource from filesystem: " + file.getName());
            r2 = c1820x;
        }
        try {
            try {
                m9578c(file);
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
                                AbstractC1812u.m9917a((Closeable) byteArrayOutputStream, this.sdk);
                                this.sdk.m9156Cs().m9562d("FileManager", "readFile", th);
                                AbstractC1812u.m9917a((Closeable) fileInputStream, this.sdk);
                                m9580d(file);
                                return null;
                            }
                        } else {
                            String byteArrayOutputStream2 = byteArrayOutputStream.toString(C7963C.UTF8_NAME);
                            AbstractC1812u.m9917a((Closeable) fileInputStream, this.sdk);
                            m9580d(file);
                            return byteArrayOutputStream2;
                        }
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10034g("FileManager", "File not found. " + e);
                    }
                    this.sdk.m9156Cs().m9562d("FileManager", "readFileNotFound", e);
                    AbstractC1812u.m9917a((Closeable) fileInputStream, this.sdk);
                    m9580d(file);
                    return null;
                } catch (IOException e3) {
                    e = e3;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("FileManager", "Failed to read file: " + file.getName() + e);
                    }
                    this.sdk.m9156Cs().m9562d("FileManager", "readFileIO", e);
                    AbstractC1812u.m9917a((Closeable) fileInputStream, this.sdk);
                    m9580d(file);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c("FileManager", "Unknown failure to read file.", th);
                    }
                    this.sdk.m9156Cs().m9562d("FileManager", "readFile", th);
                    AbstractC1812u.m9917a((Closeable) fileInputStream, this.sdk);
                    m9580d(file);
                    return null;
                }
            } catch (Throwable th3) {
                AbstractC1812u.m9917a((Closeable) r2, this.sdk);
                m9580d(file);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m9593a(java.io.InputStream r11, java.io.File r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C1789t.m9593a(java.io.InputStream, java.io.File, boolean):boolean");
    }

    /* renamed from: a */
    public boolean m9591a(File file, String str, List<String> list, C1718e c1718e) {
        return m9575a(file, str, list, true, c1718e);
    }

    /* renamed from: a */
    private boolean m9575a(File file, String str, List<String> list, boolean z, C1718e c1718e) {
        InputStream inputStream;
        if (m9598g(file)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("FileManager", "File exists for " + str);
            }
            if (c1718e == null) {
                return true;
            }
            c1718e.m8771bX(file.length());
            return true;
        }
        try {
            inputStream = m9587a(str, list, z, c1718e);
            try {
                boolean m9592a = m9592a(inputStream, file);
                AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                return m9592a;
            } catch (Throwable th) {
                th = th;
                AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: a */
    public InputStream m9587a(String str, List<String> list, boolean z, C1718e c1718e) {
        if (z && !AbstractC1812u.m9957d(str, list)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            }
            return null;
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aNN)).booleanValue() && !str.contains(DtbConstants.HTTPS)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            }
            str = str.replace("http://", DtbConstants.HTTPS);
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("FileManager", "Loading " + str + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(((Integer) this.sdk.m9165a(C1709b.aNL)).intValue());
            httpURLConnection.setReadTimeout(((Integer) this.sdk.m9165a(C1709b.aNM)).intValue());
            httpURLConnection.setDefaultUseCaches(true);
            httpURLConnection.setUseCaches(true);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            int responseCode = httpURLConnection.getResponseCode();
            c1718e.m8772gO(responseCode);
            this.sdk.m9156Cs().m9561b(str, "loadResource", responseCode);
            if (responseCode >= 200 && responseCode < 300) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("FileManager", "Opened stream to resource " + str);
                }
                return httpURLConnection.getInputStream();
            }
            return null;
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("FileManager", "Error loading " + str, th);
            }
            this.sdk.m9156Cs().m9562d("FileManager", "loadResource-" + str, th);
            c1718e.m8773p(th);
            return null;
        }
    }

    /* renamed from: a */
    public boolean m9592a(InputStream inputStream, File file) {
        if (file == null) {
            return false;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("FileManager", "Caching " + file.getAbsolutePath() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        if (!m9593a(inputStream, file, false)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("FileManager", "Unable to cache " + file.getAbsolutePath());
            }
            return false;
        }
        if (!C1820x.m10022Fn()) {
            return true;
        }
        this.logger.m10033f("FileManager", "Caching completed for " + file);
        return true;
    }

    /* renamed from: a */
    public String m9588a(Context context, String str, String str2, List<String> list, boolean z, C1718e c1718e) {
        return m9589a(context, str, str2, list, z, false, c1718e);
    }

    /* renamed from: a */
    public String m9589a(Context context, String str, String str2, List<String> list, boolean z, boolean z2, C1718e c1718e) {
        if (!StringUtils.isValidString(str)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("FileManager", "Nothing to cache, skipping...");
            }
            this.sdk.m9156Cs().m9558a(C1787r.a.FILE_ERROR, "cacheResource", (String) null);
            return null;
        }
        String m9905a = AbstractC1812u.m9905a(Uri.parse(str), str2, this.sdk);
        File m9586a = m9586a(m9905a, context);
        if (!m9575a(m9586a, str, list, z, c1718e)) {
            return null;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("FileManager", "Caching succeeded for file " + m9905a);
        }
        return z2 ? Uri.fromFile(m9586a).toString() : m9905a;
    }

    /* renamed from: H */
    public void m9584H(Context context) {
        if (m9569Fa() && this.sdk.m9119Bp()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("FileManager", "Compacting cache...");
            }
            m9574a(m9570I(context), context);
        }
    }

    /* renamed from: I */
    private long m9570I(Context context) {
        boolean z;
        long m9568EZ = m9568EZ();
        boolean z2 = m9568EZ != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List<String> m9178b = this.sdk.m9178b(C1709b.aLO);
        long j2 = 0;
        for (File file : m9571J(context)) {
            if (!z2 || m9178b.contains(file.getName()) || m9582e(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= m9568EZ) {
                z = false;
            } else {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                z = m9576b(file);
            }
            if (z) {
                this.sdk.m9109BR().m8783a(C1719f.aSY);
            } else {
                j2 += file.length();
            }
        }
        return j2;
    }

    /* renamed from: a */
    private void m9574a(long j2, Context context) {
        if (m9569Fa()) {
            long intValue = ((Integer) this.sdk.m9165a(C1709b.aLK)).intValue();
            if (intValue == -1) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("FileManager", "Cache has no maximum size set; skipping drop...");
                }
            } else {
                if (m9577bO(j2) > intValue) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("FileManager", "Cache has exceeded maximum size; dropping...");
                    }
                    Iterator<File> it = m9571J(context).iterator();
                    while (it.hasNext()) {
                        m9576b(it.next());
                    }
                    this.sdk.m9109BR().m8783a(C1719f.aSZ);
                    return;
                }
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("FileManager", "Cache is present but under size limit; not dropping...");
                }
            }
        }
    }

    /* renamed from: b */
    public void m9594b(final AbstractC1694e abstractC1694e, final Context context) {
        this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, false, "removeCachedResourcesForAd", new Runnable() { // from class: com.applovin.impl.sdk.t$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1789t.this.m9581e(abstractC1694e, context);
            }
        }), C1742q.b.BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m9581e(AbstractC1694e abstractC1694e, Context context) {
        ArrayList arrayList = new ArrayList(abstractC1694e.m8584Gn());
        arrayList.add(abstractC1694e.mo7122FI());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m9576b(m9586a(((Uri) it.next()).getLastPathSegment(), context));
        }
    }

    /* renamed from: c */
    public void m9596c(final AbstractC1694e abstractC1694e, final Context context) {
        this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, false, "removeCachedVideoResourceForAd", new Runnable() { // from class: com.applovin.impl.sdk.t$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1789t.this.m9579d(abstractC1694e, context);
            }
        }), C1742q.b.BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m9579d(AbstractC1694e abstractC1694e, Context context) {
        m9576b(m9586a(abstractC1694e.mo7122FI().getLastPathSegment(), context));
    }

    /* renamed from: b */
    private boolean m9576b(File file) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            m9578c(file);
            boolean delete = file.delete();
            if (!delete) {
                this.sdk.m9156Cs().m9558a(C1787r.a.FILE_ERROR, "removeFile", file.getAbsolutePath());
            }
            return delete;
        } catch (Throwable th) {
            try {
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.sdk.m9156Cs().m9562d("FileManager", "removeFile", th);
                m9580d(file);
                return false;
            } finally {
                m9580d(file);
            }
        }
    }

    /* renamed from: EZ */
    private long m9568EZ() {
        long longValue = ((Long) this.sdk.m9165a(C1709b.aLJ)).longValue();
        if (longValue < 0 || !m9569Fa()) {
            return -1L;
        }
        return longValue;
    }

    /* renamed from: Fa */
    private boolean m9569Fa() {
        return ((Boolean) this.sdk.m9165a(C1709b.aLI)).booleanValue();
    }

    /* renamed from: bO */
    private long m9577bO(long j2) {
        return j2 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* renamed from: c */
    private void m9578c(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            boolean add = this.aEV.add(absolutePath);
            while (!add) {
                try {
                    this.aEU.wait();
                    add = this.aEV.add(absolutePath);
                } catch (InterruptedException e2) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c("FileManager", "Lock '" + absolutePath + "' interrupted", e2);
                    }
                    throw new RuntimeException(e2);
                }
            }
        }
    }

    /* renamed from: d */
    private void m9580d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            if (!this.aEV.remove(absolutePath)) {
                this.sdk.m9156Cs().m9558a(C1787r.a.FILE_ERROR, "unlockFile", absolutePath);
            }
            this.aEU.notifyAll();
        }
    }

    /* renamed from: e */
    private boolean m9582e(File file) {
        boolean contains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            contains = this.aEV.contains(absolutePath);
        }
        return contains;
    }

    /* renamed from: f */
    private boolean m9583f(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.aEU) {
            if (this.aEV.contains(absolutePath)) {
                return false;
            }
            m9578c(file);
            return true;
        }
    }

    /* renamed from: J */
    private List<File> m9571J(Context context) {
        File[] listFiles;
        File m9572K = m9572K(context);
        if (m9572K.isDirectory() && (listFiles = m9572K.listFiles()) != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.emptyList();
    }

    /* renamed from: K */
    private File m9572K(Context context) {
        return new File(context.getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    /* renamed from: b */
    public boolean m9595b(String str, Context context) {
        boolean z = false;
        File m9573a = m9573a(str, false, context);
        if (!m9583f(m9573a)) {
            return false;
        }
        if (m9573a.exists() && !m9573a.isDirectory()) {
            z = true;
        }
        m9580d(m9573a);
        return z;
    }

    /* renamed from: c */
    public boolean m9597c(String str, Context context) {
        return m9598g(m9573a(str, false, context));
    }

    /* renamed from: g */
    public boolean m9598g(File file) {
        if (!AbstractC1812u.m9926a(C1709b.aLZ, this.sdk)) {
            return (file == null || !file.exists() || file.isDirectory()) ? false : true;
        }
        if (file == null) {
            return false;
        }
        AbstractC1812u.m9878LE();
        m9578c(file);
        boolean z = file.exists() && !file.isDirectory();
        m9580d(file);
        return z;
    }

    /* renamed from: L */
    public void m9585L(Context context) {
        try {
            m9586a(".nomedia", context);
            File file = new File(m9572K(context), ".nomedia");
            if (m9598g(file)) {
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("FileManager", "Failed to create .nomedia file");
            }
            this.sdk.m9156Cs().m9558a(C1787r.a.FILE_ERROR, "createNoMediaFile", (String) null);
        } catch (IOException e2) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("FileManager", "Failed to create .nomedia file", e2);
            }
        }
    }
}
