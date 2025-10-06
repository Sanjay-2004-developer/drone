package com.bytedance.sdk.component.p179d.p182c.p183a.p184a;

import android.util.Log;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2377b;
import com.ironsource.sdk.constants.C7198a;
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
/* renamed from: com.bytedance.sdk.component.d.c.a.a.a */
/* loaded from: classes2.dex */
public final class C2362a implements Closeable {

    /* renamed from: a */
    static final Pattern f8059a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: c */
    public static final OutputStream f8060c = new OutputStream() { // from class: com.bytedance.sdk.component.d.c.a.a.a.2
        @Override // java.io.OutputStream
        public void write(int i2) throws IOException {
        }
    };

    /* renamed from: b */
    final ExecutorService f8061b;

    /* renamed from: d */
    private final File f8062d;

    /* renamed from: e */
    private final File f8063e;

    /* renamed from: f */
    private final File f8064f;

    /* renamed from: g */
    private final File f8065g;

    /* renamed from: h */
    private final int f8066h;

    /* renamed from: i */
    private long f8067i;

    /* renamed from: j */
    private final int f8068j;

    /* renamed from: l */
    private Writer f8070l;

    /* renamed from: n */
    private int f8072n;

    /* renamed from: k */
    private long f8069k = 0;

    /* renamed from: m */
    private final LinkedHashMap<String, b> f8071m = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: o */
    private long f8073o = -1;

    /* renamed from: p */
    private long f8074p = 0;

    /* renamed from: q */
    private final Callable<Void> f8075q = new Callable<Void>() { // from class: com.bytedance.sdk.component.d.c.a.a.a.1
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (C2362a.this) {
                if (C2362a.this.f8070l == null) {
                    return null;
                }
                C2362a.this.m12539h();
                if (C2362a.this.m12537f()) {
                    C2362a.this.m12534e();
                    C2362a.this.f8072n = 0;
                }
                return null;
            }
        }
    };

    private C2362a(File file, int i2, int i3, long j2, ExecutorService executorService) {
        this.f8062d = file;
        this.f8066h = i2;
        this.f8063e = new File(file, "journal");
        this.f8064f = new File(file, "journal.tmp");
        this.f8065g = new File(file, "journal.bkp");
        this.f8068j = i3;
        this.f8067i = j2;
        this.f8061b = executorService;
    }

    /* renamed from: a */
    public static C2362a m12521a(File file, int i2, int i3, long j2, ExecutorService executorService) throws IOException {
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
                m12526a(file2, file3, false);
            }
        }
        C2362a c2362a = new C2362a(file, i2, i3, j2, executorService);
        if (c2362a.f8063e.exists()) {
            try {
                c2362a.m12528c();
                c2362a.m12530d();
                return c2362a;
            } catch (IOException e2) {
                Log.w("DiskLruCache ", file + " is corrupt: " + e2.getMessage() + ", removing");
                c2362a.m12543b();
            }
        }
        file.mkdirs();
        C2362a c2362a2 = new C2362a(file, i2, i3, j2, executorService);
        c2362a2.m12534e();
        return c2362a2;
    }

    /* renamed from: c */
    private void m12528c() throws IOException {
        C2364c c2364c = new C2364c(new FileInputStream(this.f8063e), C2365d.f8102a);
        try {
            String m12570a = c2364c.m12570a();
            String m12570a2 = c2364c.m12570a();
            String m12570a3 = c2364c.m12570a();
            String m12570a4 = c2364c.m12570a();
            String m12570a5 = c2364c.m12570a();
            if (!"libcore.io.DiskLruCache".equals(m12570a) || !"1".equals(m12570a2) || !Integer.toString(this.f8066h).equals(m12570a3) || !Integer.toString(this.f8068j).equals(m12570a4) || !"".equals(m12570a5)) {
                throw new IOException("unexpected journal header: [" + m12570a + ", " + m12570a2 + ", " + m12570a4 + ", " + m12570a5 + C7198a.i.f17669e);
            }
            int i2 = 0;
            while (true) {
                try {
                    m12532d(c2364c.m12570a());
                    i2++;
                } catch (EOFException unused) {
                    this.f8072n = i2 - this.f8071m.size();
                    if (c2364c.m12571b()) {
                        m12534e();
                    } else {
                        this.f8070l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8063e, true), C2365d.f8102a));
                    }
                    C2377b.m12644a(c2364c);
                    return;
                }
            }
        } catch (Throwable th) {
            C2377b.m12644a(c2364c);
            throw th;
        }
    }

    /* renamed from: d */
    private void m12532d(String str) throws IOException {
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
                this.f8071m.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i2, indexOf2);
        }
        b bVar = this.f8071m.get(substring);
        if (bVar == null) {
            bVar = new b(substring);
            this.f8071m.put(substring, bVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            bVar.f8086d = true;
            bVar.f8087e = null;
            bVar.m12556a(split);
            return;
        }
        if (indexOf2 != -1 || indexOf != 5 || !str.startsWith("DIRTY")) {
            if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        bVar.f8087e = new a(bVar);
    }

    /* renamed from: d */
    private void m12530d() throws IOException {
        m12525a(this.f8064f);
        Iterator<b> it = this.f8071m.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i2 = 0;
            if (next.f8087e == null) {
                while (i2 < this.f8068j) {
                    this.f8069k += next.f8085c[i2];
                    i2++;
                }
            } else {
                next.f8087e = null;
                while (i2 < this.f8068j) {
                    m12525a(next.m12563a(i2));
                    m12525a(next.m12565b(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public synchronized void m12534e() throws IOException {
        Writer writer = this.f8070l;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8064f), C2365d.f8102a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f8066h));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f8068j));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (b bVar : this.f8071m.values()) {
                if (bVar.f8087e != null) {
                    bufferedWriter.write("DIRTY " + bVar.f8084b + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + bVar.f8084b + bVar.m12564a() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.f8063e.exists()) {
                m12526a(this.f8063e, this.f8065g, true);
            }
            m12526a(this.f8064f, this.f8063e, false);
            this.f8065g.delete();
            this.f8070l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8063e, true), C2365d.f8102a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    /* renamed from: a */
    private static void m12525a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m12526a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m12525a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized c m12540a(String str) throws IOException {
        InputStream inputStream;
        m12538g();
        m12535e(str);
        b bVar = this.f8071m.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.f8086d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f8068j];
        for (int i2 = 0; i2 < this.f8068j; i2++) {
            try {
                inputStreamArr[i2] = new FileInputStream(bVar.m12563a(i2));
            } catch (FileNotFoundException unused) {
                for (int i3 = 0; i3 < this.f8068j && (inputStream = inputStreamArr[i3]) != null; i3++) {
                    C2377b.m12644a(inputStream);
                }
                return null;
            }
        }
        this.f8072n++;
        this.f8070l.append((CharSequence) ("READ " + str + '\n'));
        if (m12537f()) {
            this.f8061b.submit(this.f8075q);
        }
        return new c(str, bVar.f8088f, inputStreamArr, bVar.f8085c);
    }

    /* renamed from: b */
    public a m12542b(String str) throws IOException {
        return m12520a(str, -1L);
    }

    /* renamed from: a */
    private synchronized a m12520a(String str, long j2) throws IOException {
        m12538g();
        m12535e(str);
        b bVar = this.f8071m.get(str);
        if (j2 != -1 && (bVar == null || bVar.f8088f != j2)) {
            return null;
        }
        if (bVar == null) {
            bVar = new b(str);
            this.f8071m.put(str, bVar);
        } else if (bVar.f8087e != null) {
            return null;
        }
        a aVar = new a(bVar);
        bVar.f8087e = aVar;
        this.f8070l.write("DIRTY " + str + '\n');
        this.f8070l.flush();
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m12523a(a aVar, boolean z) throws IOException {
        b bVar = aVar.f8078b;
        if (bVar.f8087e != aVar) {
            throw new IllegalStateException();
        }
        if (z && !bVar.f8086d) {
            for (int i2 = 0; i2 < this.f8068j; i2++) {
                if (!aVar.f8079c[i2]) {
                    aVar.m12551b();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                }
                if (!bVar.m12565b(i2).exists()) {
                    aVar.m12551b();
                    return;
                }
            }
        }
        for (int i3 = 0; i3 < this.f8068j; i3++) {
            File m12565b = bVar.m12565b(i3);
            if (z) {
                if (m12565b.exists()) {
                    File m12563a = bVar.m12563a(i3);
                    m12565b.renameTo(m12563a);
                    long j2 = bVar.f8085c[i3];
                    long length = m12563a.length();
                    bVar.f8085c[i3] = length;
                    this.f8069k = (this.f8069k - j2) + length;
                }
            } else {
                m12525a(m12565b);
            }
        }
        this.f8072n++;
        bVar.f8087e = null;
        if (bVar.f8086d | z) {
            bVar.f8086d = true;
            this.f8070l.write("CLEAN " + bVar.f8084b + bVar.m12564a() + '\n');
            if (z) {
                long j3 = this.f8074p;
                this.f8074p = 1 + j3;
                bVar.f8088f = j3;
            }
        } else {
            this.f8071m.remove(bVar.f8084b);
            this.f8070l.write("REMOVE " + bVar.f8084b + '\n');
        }
        this.f8070l.flush();
        if (this.f8069k > this.f8067i || m12537f()) {
            this.f8061b.submit(this.f8075q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m12537f() {
        int i2 = this.f8072n;
        return i2 >= 2000 && i2 >= this.f8071m.size();
    }

    /* renamed from: c */
    public synchronized boolean m12544c(String str) throws IOException {
        m12538g();
        m12535e(str);
        b bVar = this.f8071m.get(str);
        if (bVar != null && bVar.f8087e == null) {
            for (int i2 = 0; i2 < this.f8068j; i2++) {
                File m12563a = bVar.m12563a(i2);
                if (m12563a.exists() && !m12563a.delete()) {
                    throw new IOException("failed to delete " + m12563a);
                }
                this.f8069k -= bVar.f8085c[i2];
                bVar.f8085c[i2] = 0;
            }
            this.f8072n++;
            this.f8070l.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f8071m.remove(str);
            if (m12537f()) {
                this.f8061b.submit(this.f8075q);
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    private void m12538g() {
        if (this.f8070l == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: a */
    public synchronized void m12541a() throws IOException {
        m12538g();
        m12539h();
        this.f8070l.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f8070l == null) {
            return;
        }
        Iterator it = new ArrayList(this.f8071m.values()).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f8087e != null) {
                bVar.f8087e.m12551b();
            }
        }
        m12539h();
        this.f8070l.close();
        this.f8070l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m12539h() throws IOException {
        long j2 = this.f8067i;
        long j3 = this.f8073o;
        if (j3 >= 0) {
            j2 = j3;
        }
        while (this.f8069k > j2) {
            m12544c(this.f8071m.entrySet().iterator().next().getKey());
        }
        this.f8073o = -1L;
    }

    /* renamed from: b */
    public void m12543b() throws IOException {
        close();
        C2365d.m12572a(this.f8062d);
    }

    /* renamed from: e */
    private void m12535e(String str) {
        if (f8059a.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bytedance.sdk.component.d.c.a.a.a$c */
    public final class c implements Closeable {

        /* renamed from: b */
        private final String f8090b;

        /* renamed from: c */
        private final long f8091c;

        /* renamed from: d */
        private final InputStream[] f8092d;

        /* renamed from: e */
        private final long[] f8093e;

        private c(String str, long j2, InputStream[] inputStreamArr, long[] jArr) {
            this.f8090b = str;
            this.f8091c = j2;
            this.f8092d = inputStreamArr;
            this.f8093e = jArr;
        }

        /* renamed from: a */
        public InputStream m12566a(int i2) {
            return this.f8092d[i2];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f8092d) {
                C2377b.m12644a(inputStream);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bytedance.sdk.component.d.c.a.a.a$a */
    public final class a {

        /* renamed from: b */
        private final b f8078b;

        /* renamed from: c */
        private final boolean[] f8079c;

        /* renamed from: d */
        private boolean f8080d;

        /* renamed from: e */
        private boolean f8081e;

        private a(b bVar) {
            this.f8078b = bVar;
            this.f8079c = bVar.f8086d ? null : new boolean[C2362a.this.f8068j];
        }

        /* renamed from: a */
        public OutputStream m12549a(int i2) throws IOException {
            FileOutputStream fileOutputStream;
            C9436a c9436a;
            if (i2 < 0 || i2 >= C2362a.this.f8068j) {
                throw new IllegalArgumentException("Expected index " + i2 + " to be greater than 0 and less than the maximum value count of " + C2362a.this.f8068j);
            }
            synchronized (C2362a.this) {
                if (this.f8078b.f8087e != this) {
                    throw new IllegalStateException();
                }
                if (!this.f8078b.f8086d) {
                    this.f8079c[i2] = true;
                }
                File m12565b = this.f8078b.m12565b(i2);
                try {
                    fileOutputStream = new FileOutputStream(m12565b);
                } catch (FileNotFoundException unused) {
                    C2362a.this.f8062d.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(m12565b);
                    } catch (FileNotFoundException unused2) {
                        return C2362a.f8060c;
                    }
                }
                c9436a = new C9436a(fileOutputStream);
            }
            return c9436a;
        }

        /* renamed from: a */
        public void m12550a() throws IOException {
            if (this.f8080d) {
                C2362a.this.m12523a(this, false);
                C2362a.this.m12544c(this.f8078b.f8084b);
            } else {
                C2362a.this.m12523a(this, true);
            }
            this.f8081e = true;
        }

        /* renamed from: b */
        public void m12551b() throws IOException {
            C2362a.this.m12523a(this, false);
        }

        /* compiled from: DiskLruCache.java */
        /* renamed from: com.bytedance.sdk.component.d.c.a.a.a$a$a, reason: collision with other inner class name */
        private class C9436a extends FilterOutputStream {
            private C9436a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i2) {
                try {
                    this.out.write(i2);
                } catch (IOException unused) {
                    a.this.f8080d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i2, int i3) {
                try {
                    this.out.write(bArr, i2, i3);
                } catch (IOException unused) {
                    a.this.f8080d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    a.this.f8080d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    a.this.f8080d = true;
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bytedance.sdk.component.d.c.a.a.a$b */
    private final class b {

        /* renamed from: b */
        private final String f8084b;

        /* renamed from: c */
        private final long[] f8085c;

        /* renamed from: d */
        private boolean f8086d;

        /* renamed from: e */
        private a f8087e;

        /* renamed from: f */
        private long f8088f;

        private b(String str) {
            this.f8084b = str;
            this.f8085c = new long[C2362a.this.f8068j];
        }

        /* renamed from: a */
        public String m12564a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j2 : this.f8085c) {
                sb.append(' ');
                sb.append(j2);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m12556a(String[] strArr) throws IOException {
            if (strArr.length != C2362a.this.f8068j) {
                throw m12558b(strArr);
            }
            for (int i2 = 0; i2 < strArr.length; i2++) {
                try {
                    this.f8085c[i2] = Long.parseLong(strArr[i2]);
                } catch (NumberFormatException unused) {
                    throw m12558b(strArr);
                }
            }
        }

        /* renamed from: b */
        private IOException m12558b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m12563a(int i2) {
            return new File(C2362a.this.f8062d, this.f8084b + "." + i2);
        }

        /* renamed from: b */
        public File m12565b(int i2) {
            return new File(C2362a.this.f8062d, this.f8084b + "." + i2 + ".tmp");
        }
    }
}
