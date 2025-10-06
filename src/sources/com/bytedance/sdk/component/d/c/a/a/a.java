package com.bytedance.sdk.component.d.c.a.a;

import android.util.Log;
import com.ironsource.sdk.constants.a;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* compiled from: DiskLruCache.java */
/* loaded from: classes2.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    static final Pattern f3417a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: c, reason: collision with root package name */
    public static final OutputStream f3418c = new OutputStream() { // from class: com.bytedance.sdk.component.d.c.a.a.a.2
        @Override // java.io.OutputStream
        public void write(int i2) throws IOException {
        }
    };

    /* renamed from: b, reason: collision with root package name */
    final ExecutorService f3419b;

    /* renamed from: d, reason: collision with root package name */
    private final File f3420d;

    /* renamed from: e, reason: collision with root package name */
    private final File f3421e;

    /* renamed from: f, reason: collision with root package name */
    private final File f3422f;

    /* renamed from: g, reason: collision with root package name */
    private final File f3423g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3424h;

    /* renamed from: i, reason: collision with root package name */
    private long f3425i;

    /* renamed from: j, reason: collision with root package name */
    private final int f3426j;

    /* renamed from: l, reason: collision with root package name */
    private Writer f3428l;

    /* renamed from: n, reason: collision with root package name */
    private int f3430n;

    /* renamed from: k, reason: collision with root package name */
    private long f3427k = 0;

    /* renamed from: m, reason: collision with root package name */
    private final LinkedHashMap<String, b> f3429m = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: o, reason: collision with root package name */
    private long f3431o = -1;

    /* renamed from: p, reason: collision with root package name */
    private long f3432p = 0;

    /* renamed from: q, reason: collision with root package name */
    private final Callable<Void> f3433q = new Callable<Void>() { // from class: com.bytedance.sdk.component.d.c.a.a.a.1
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                if (a.this.f3428l == null) {
                    return null;
                }
                a.this.h();
                if (a.this.f()) {
                    a.this.e();
                    a.this.f3430n = 0;
                }
                return null;
            }
        }
    };

    private a(File file, int i2, int i3, long j2, ExecutorService executorService) {
        this.f3420d = file;
        this.f3424h = i2;
        this.f3421e = new File(file, "journal");
        this.f3422f = new File(file, "journal.tmp");
        this.f3423g = new File(file, "journal.bkp");
        this.f3426j = i3;
        this.f3425i = j2;
        this.f3419b = executorService;
    }

    public static a a(File file, int i2, int i3, long j2, ExecutorService executorService) throws IOException {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                a(file2, file3, false);
            }
        }
        a aVar = new a(file, i2, i3, j2, executorService);
        if (aVar.f3421e.exists()) {
            try {
                aVar.c();
                aVar.d();
                return aVar;
            } catch (IOException e2) {
                Log.w("DiskLruCache ", file + " is corrupt: " + e2.getMessage() + ", removing");
                aVar.b();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i2, i3, j2, executorService);
        aVar2.e();
        return aVar2;
    }

    private void c() throws IOException {
        com.bytedance.sdk.component.d.c.a.a.c cVar = new com.bytedance.sdk.component.d.c.a.a.c(new FileInputStream(this.f3421e), d.f3460a);
        try {
            String a2 = cVar.a();
            String a3 = cVar.a();
            String a4 = cVar.a();
            String a5 = cVar.a();
            String a6 = cVar.a();
            if (!"libcore.io.DiskLruCache".equals(a2) || !"1".equals(a3) || !Integer.toString(this.f3424h).equals(a4) || !Integer.toString(this.f3426j).equals(a5) || !"".equals(a6)) {
                throw new IOException("unexpected journal header: [" + a2 + ", " + a3 + ", " + a5 + ", " + a6 + a.i.f11176e);
            }
            int i2 = 0;
            while (true) {
                try {
                    d(cVar.a());
                    i2++;
                } catch (EOFException unused) {
                    this.f3430n = i2 - this.f3429m.size();
                    if (cVar.b()) {
                        e();
                    } else {
                        this.f3428l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3421e, true), d.f3460a));
                    }
                    com.bytedance.sdk.component.d.c.c.b.a(cVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.d.c.c.b.a(cVar);
            throw th;
        }
    }

    private void d(String str) throws IOException {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i2 = indexOf + 1;
        int indexOf2 = str.indexOf(32, i2);
        if (indexOf2 == -1) {
            substring = str.substring(i2);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.f3429m.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i2, indexOf2);
        }
        b bVar = this.f3429m.get(substring);
        if (bVar == null) {
            bVar = new b(substring);
            this.f3429m.put(substring, bVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            bVar.f3444d = true;
            bVar.f3445e = null;
            bVar.a(split);
            return;
        }
        if (indexOf2 != -1 || indexOf != 5 || !str.startsWith("DIRTY")) {
            if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        bVar.f3445e = new C0119a(bVar);
    }

    private void d() throws IOException {
        a(this.f3422f);
        Iterator<b> it = this.f3429m.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i2 = 0;
            if (next.f3445e == null) {
                while (i2 < this.f3426j) {
                    this.f3427k += next.f3443c[i2];
                    i2++;
                }
            } else {
                next.f3445e = null;
                while (i2 < this.f3426j) {
                    a(next.a(i2));
                    a(next.b(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e() throws IOException {
        Writer writer = this.f3428l;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3422f), d.f3460a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f3424h));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f3426j));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (b bVar : this.f3429m.values()) {
                if (bVar.f3445e != null) {
                    bufferedWriter.write("DIRTY " + bVar.f3442b + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + bVar.f3442b + bVar.a() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.f3421e.exists()) {
                a(this.f3421e, this.f3423g, true);
            }
            a(this.f3422f, this.f3421e, false);
            this.f3423g.delete();
            this.f3428l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3421e, true), d.f3460a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized c a(String str) throws IOException {
        InputStream inputStream;
        g();
        e(str);
        b bVar = this.f3429m.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.f3444d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f3426j];
        for (int i2 = 0; i2 < this.f3426j; i2++) {
            try {
                inputStreamArr[i2] = new FileInputStream(bVar.a(i2));
            } catch (FileNotFoundException unused) {
                for (int i3 = 0; i3 < this.f3426j && (inputStream = inputStreamArr[i3]) != null; i3++) {
                    com.bytedance.sdk.component.d.c.c.b.a(inputStream);
                }
                return null;
            }
        }
        this.f3430n++;
        this.f3428l.append((CharSequence) ("READ " + str + '\n'));
        if (f()) {
            this.f3419b.submit(this.f3433q);
        }
        return new c(str, bVar.f3446f, inputStreamArr, bVar.f3443c);
    }

    public C0119a b(String str) throws IOException {
        return a(str, -1L);
    }

    private synchronized C0119a a(String str, long j2) throws IOException {
        g();
        e(str);
        b bVar = this.f3429m.get(str);
        if (j2 != -1 && (bVar == null || bVar.f3446f != j2)) {
            return null;
        }
        if (bVar == null) {
            bVar = new b(str);
            this.f3429m.put(str, bVar);
        } else if (bVar.f3445e != null) {
            return null;
        }
        C0119a c0119a = new C0119a(bVar);
        bVar.f3445e = c0119a;
        this.f3428l.write("DIRTY " + str + '\n');
        this.f3428l.flush();
        return c0119a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(C0119a c0119a, boolean z) throws IOException {
        b bVar = c0119a.f3436b;
        if (bVar.f3445e != c0119a) {
            throw new IllegalStateException();
        }
        if (z && !bVar.f3444d) {
            for (int i2 = 0; i2 < this.f3426j; i2++) {
                if (!c0119a.f3437c[i2]) {
                    c0119a.b();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                }
                if (!bVar.b(i2).exists()) {
                    c0119a.b();
                    return;
                }
            }
        }
        for (int i3 = 0; i3 < this.f3426j; i3++) {
            File b2 = bVar.b(i3);
            if (z) {
                if (b2.exists()) {
                    File a2 = bVar.a(i3);
                    b2.renameTo(a2);
                    long j2 = bVar.f3443c[i3];
                    long length = a2.length();
                    bVar.f3443c[i3] = length;
                    this.f3427k = (this.f3427k - j2) + length;
                }
            } else {
                a(b2);
            }
        }
        this.f3430n++;
        bVar.f3445e = null;
        if (bVar.f3444d | z) {
            bVar.f3444d = true;
            this.f3428l.write("CLEAN " + bVar.f3442b + bVar.a() + '\n');
            if (z) {
                long j3 = this.f3432p;
                this.f3432p = 1 + j3;
                bVar.f3446f = j3;
            }
        } else {
            this.f3429m.remove(bVar.f3442b);
            this.f3428l.write("REMOVE " + bVar.f3442b + '\n');
        }
        this.f3428l.flush();
        if (this.f3427k > this.f3425i || f()) {
            this.f3419b.submit(this.f3433q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        int i2 = this.f3430n;
        return i2 >= 2000 && i2 >= this.f3429m.size();
    }

    public synchronized boolean c(String str) throws IOException {
        g();
        e(str);
        b bVar = this.f3429m.get(str);
        if (bVar != null && bVar.f3445e == null) {
            for (int i2 = 0; i2 < this.f3426j; i2++) {
                File a2 = bVar.a(i2);
                if (a2.exists() && !a2.delete()) {
                    throw new IOException("failed to delete " + a2);
                }
                this.f3427k -= bVar.f3443c[i2];
                bVar.f3443c[i2] = 0;
            }
            this.f3430n++;
            this.f3428l.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f3429m.remove(str);
            if (f()) {
                this.f3419b.submit(this.f3433q);
            }
            return true;
        }
        return false;
    }

    private void g() {
        if (this.f3428l == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void a() throws IOException {
        g();
        h();
        this.f3428l.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f3428l == null) {
            return;
        }
        Iterator it = new ArrayList(this.f3429m.values()).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f3445e != null) {
                bVar.f3445e.b();
            }
        }
        h();
        this.f3428l.close();
        this.f3428l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() throws IOException {
        long j2 = this.f3425i;
        long j3 = this.f3431o;
        if (j3 >= 0) {
            j2 = j3;
        }
        while (this.f3427k > j2) {
            c(this.f3429m.entrySet().iterator().next().getKey());
        }
        this.f3431o = -1L;
    }

    public void b() throws IOException {
        close();
        d.a(this.f3420d);
    }

    private void e(String str) {
        if (f3417a.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* compiled from: DiskLruCache.java */
    public final class c implements Closeable {

        /* renamed from: b, reason: collision with root package name */
        private final String f3448b;

        /* renamed from: c, reason: collision with root package name */
        private final long f3449c;

        /* renamed from: d, reason: collision with root package name */
        private final InputStream[] f3450d;

        /* renamed from: e, reason: collision with root package name */
        private final long[] f3451e;

        private c(String str, long j2, InputStream[] inputStreamArr, long[] jArr) {
            this.f3448b = str;
            this.f3449c = j2;
            this.f3450d = inputStreamArr;
            this.f3451e = jArr;
        }

        public InputStream a(int i2) {
            return this.f3450d[i2];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f3450d) {
                com.bytedance.sdk.component.d.c.c.b.a(inputStream);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bytedance.sdk.component.d.c.a.a.a$a, reason: collision with other inner class name */
    public final class C0119a {

        /* renamed from: b, reason: collision with root package name */
        private final b f3436b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean[] f3437c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3438d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f3439e;

        private C0119a(b bVar) {
            this.f3436b = bVar;
            this.f3437c = bVar.f3444d ? null : new boolean[a.this.f3426j];
        }

        public OutputStream a(int i2) throws IOException {
            FileOutputStream fileOutputStream;
            C0120a c0120a;
            if (i2 < 0 || i2 >= a.this.f3426j) {
                throw new IllegalArgumentException("Expected index " + i2 + " to be greater than 0 and less than the maximum value count of " + a.this.f3426j);
            }
            synchronized (a.this) {
                if (this.f3436b.f3445e != this) {
                    throw new IllegalStateException();
                }
                if (!this.f3436b.f3444d) {
                    this.f3437c[i2] = true;
                }
                File b2 = this.f3436b.b(i2);
                try {
                    fileOutputStream = new FileOutputStream(b2);
                } catch (FileNotFoundException unused) {
                    a.this.f3420d.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(b2);
                    } catch (FileNotFoundException unused2) {
                        return a.f3418c;
                    }
                }
                c0120a = new C0120a(fileOutputStream);
            }
            return c0120a;
        }

        public void a() throws IOException {
            if (this.f3438d) {
                a.this.a(this, false);
                a.this.c(this.f3436b.f3442b);
            } else {
                a.this.a(this, true);
            }
            this.f3439e = true;
        }

        public void b() throws IOException {
            a.this.a(this, false);
        }

        /* compiled from: DiskLruCache.java */
        /* renamed from: com.bytedance.sdk.component.d.c.a.a.a$a$a, reason: collision with other inner class name */
        private class C0120a extends FilterOutputStream {
            private C0120a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i2) {
                try {
                    this.out.write(i2);
                } catch (IOException unused) {
                    C0119a.this.f3438d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i2, int i3) {
                try {
                    this.out.write(bArr, i2, i3);
                } catch (IOException unused) {
                    C0119a.this.f3438d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    C0119a.this.f3438d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    C0119a.this.f3438d = true;
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    private final class b {

        /* renamed from: b, reason: collision with root package name */
        private final String f3442b;

        /* renamed from: c, reason: collision with root package name */
        private final long[] f3443c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3444d;

        /* renamed from: e, reason: collision with root package name */
        private C0119a f3445e;

        /* renamed from: f, reason: collision with root package name */
        private long f3446f;

        private b(String str) {
            this.f3442b = str;
            this.f3443c = new long[a.this.f3426j];
        }

        public String a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j2 : this.f3443c) {
                sb.append(' ');
                sb.append(j2);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String[] strArr) throws IOException {
            if (strArr.length != a.this.f3426j) {
                throw b(strArr);
            }
            for (int i2 = 0; i2 < strArr.length; i2++) {
                try {
                    this.f3443c[i2] = Long.parseLong(strArr[i2]);
                } catch (NumberFormatException unused) {
                    throw b(strArr);
                }
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File a(int i2) {
            return new File(a.this.f3420d, this.f3442b + "." + i2);
        }

        public File b(int i2) {
            return new File(a.this.f3420d, this.f3442b + "." + i2 + ".tmp");
        }
    }
}
