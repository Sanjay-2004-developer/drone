package com.adcolony.sdk;

import com.adcolony.sdk.C0666e0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.util.LinkedList;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.adcolony.sdk.w */
/* loaded from: classes.dex */
class C0704w {

    /* renamed from: a */
    private LinkedList<Runnable> f857a = new LinkedList<>();

    /* renamed from: b */
    private boolean f858b;

    /* renamed from: com.adcolony.sdk.w$a */
    class a implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$a$a, reason: collision with other inner class name */
        class RunnableC9407a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f860a;

            RunnableC9407a(C0675h0 c0675h0) {
                this.f860a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m984g(this.f860a);
                C0704w.this.m965a();
            }
        }

        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new RunnableC9407a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$b */
    class b implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$b$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f863a;

            a(C0675h0 c0675h0) {
                this.f863a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m970a(this.f863a, new File(C0660c0.m337h(this.f863a.m537a(), "filepath")));
                C0704w.this.m965a();
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$c */
    class c implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$c$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f866a;

            a(C0675h0 c0675h0) {
                this.f866a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m979d(this.f866a);
                C0704w.this.m965a();
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$d */
    class d implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$d$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f869a;

            a(C0675h0 c0675h0) {
                this.f869a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m980e(this.f869a);
                C0704w.this.m965a();
            }
        }

        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$e */
    class e implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$e$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f872a;

            a(C0675h0 c0675h0) {
                this.f872a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m982f(this.f872a);
                C0704w.this.m965a();
            }
        }

        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$f */
    class f implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$f$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f875a;

            a(C0675h0 c0675h0) {
                this.f875a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m974b(this.f875a);
                C0704w.this.m965a();
            }
        }

        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$g */
    class g implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$g$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f878a;

            a(C0675h0 c0675h0) {
                this.f878a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m976c(this.f878a);
                C0704w.this.m965a();
            }
        }

        g() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$h */
    class h implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$h$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f881a;

            a(C0675h0 c0675h0) {
                this.f881a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m986h(this.f881a);
                C0704w.this.m965a();
            }
        }

        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.w$i */
    class i implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.w$i$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f884a;

            a(C0675h0 c0675h0) {
                this.f884a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0704w.this.m969a(this.f884a);
                C0704w.this.m965a();
            }
        }

        i() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0704w.this.m968a(new a(c0675h0));
        }
    }

    C0704w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m976c(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "filepath");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            int m333d = C0660c0.m333d(m537a, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
            int m333d2 = C0660c0.m333d(m537a, "size");
            boolean m326b = C0660c0.m326b(m537a, "gunzip");
            String m337h2 = C0660c0.m337h(m537a, "output_filepath");
            InputStream c0705w0 = new C0705w0(new FileInputStream(m337h), m333d, m333d2);
            if (m326b) {
                c0705w0 = new GZIPInputStream(c0705w0, 1024);
            }
            if (m337h2.equals("")) {
                StringBuilder sb = new StringBuilder(c0705w0.available());
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = c0705w0.read(bArr, 0, 1024);
                    if (read < 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, read, "ISO-8859-1"));
                }
                C0660c0.m327b(m323b, "size", sb.length());
                C0660c0.m320a(m323b, "data", sb.toString());
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(m337h2);
                byte[] bArr2 = new byte[1024];
                int i2 = 0;
                while (true) {
                    int read2 = c0705w0.read(bArr2, 0, 1024);
                    if (read2 < 0) {
                        break;
                    }
                    fileOutputStream.write(bArr2, 0, read2);
                    i2 += read2;
                }
                fileOutputStream.close();
                C0660c0.m327b(m323b, "size", i2);
            }
            c0705w0.close();
            C0660c0.m329b(m323b, "success", true);
            c0675h0.m538a(m323b).m541c();
            return true;
        } catch (IOException unused) {
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        } catch (OutOfMemoryError unused2) {
            new C0666e0.a().m427a("Out of memory error - disabling AdColony.").m428a(C0666e0.f463h);
            C0653a.m159b().m646b(true);
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m979d(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "filepath");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        String[] list = new File(m337h).list();
        if (list == null) {
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        }
        C0667e1 m309a = C0660c0.m309a();
        for (String str : list) {
            C0670f1 m323b2 = C0660c0.m323b();
            C0660c0.m320a(m323b2, "filename", str);
            if (new File(m337h + str).isDirectory()) {
                C0660c0.m329b(m323b2, "is_folder", true);
            } else {
                C0660c0.m329b(m323b2, "is_folder", false);
            }
            C0660c0.m315a(m309a, m323b2);
        }
        C0660c0.m329b(m323b, "success", true);
        C0660c0.m318a(m323b, "entries", m309a);
        c0675h0.m538a(m323b).m541c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m980e(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "filepath");
        String m337h2 = C0660c0.m337h(m537a, "encoding");
        boolean z = m337h2 != null && m337h2.equals("utf8");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            StringBuilder m988a = m988a(m337h, z);
            C0660c0.m329b(m323b, "success", true);
            C0660c0.m320a(m323b, "data", m988a.toString());
            c0675h0.m538a(m323b).m541c();
            return m988a.toString();
        } catch (IOException unused) {
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m982f(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "filepath");
        String m337h2 = C0660c0.m337h(m537a, "new_filepath");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            if (new File(m337h).renameTo(new File(m337h2))) {
                C0660c0.m329b(m323b, "success", true);
                c0675h0.m538a(m323b).m541c();
                return true;
            }
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        } catch (Exception unused) {
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m984g(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "filepath");
        String m337h2 = C0660c0.m337h(m537a, "data");
        boolean equals = C0660c0.m337h(m537a, "encoding").equals("utf8");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            m989a(m337h, m337h2, equals);
            C0660c0.m329b(m323b, "success", true);
            c0675h0.m538a(m323b).m541c();
            return true;
        } catch (IOException unused) {
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean m986h(C0675h0 c0675h0) {
        boolean z;
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "filepath");
        String m337h2 = C0660c0.m337h(m537a, "bundle_path");
        C0667e1 m310a = C0660c0.m310a(m537a, "bundle_filenames");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            try {
                File file = new File(m337h2);
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                byte[] bArr = new byte[32];
                randomAccessFile.readInt();
                int readInt = randomAccessFile.readInt();
                C0667e1 c0667e1 = new C0667e1();
                byte[] bArr2 = new byte[1024];
                int i2 = 0;
                while (i2 < readInt) {
                    File file2 = file;
                    randomAccessFile.seek((i2 * 44) + 8);
                    randomAccessFile.read(bArr);
                    randomAccessFile.readInt();
                    int readInt2 = randomAccessFile.readInt();
                    int readInt3 = randomAccessFile.readInt();
                    c0667e1.m441f(readInt3);
                    try {
                        String str = m337h + m310a.m430a(i2);
                        C0667e1 c0667e12 = m310a;
                        String str2 = m337h;
                        randomAccessFile.seek(readInt2);
                        FileOutputStream fileOutputStream = new FileOutputStream(str);
                        int i3 = readInt3 % 1024;
                        int i4 = 0;
                        for (int i5 = readInt3 / 1024; i4 < i5; i5 = i5) {
                            randomAccessFile.read(bArr2, 0, 1024);
                            fileOutputStream.write(bArr2, 0, 1024);
                            i4++;
                        }
                        randomAccessFile.read(bArr2, 0, i3);
                        fileOutputStream.write(bArr2, 0, i3);
                        fileOutputStream.close();
                        i2++;
                        m337h = str2;
                        file = file2;
                        m310a = c0667e12;
                    } catch (JSONException unused) {
                        new C0666e0.a().m427a("Couldn't extract file name at index ").m425a(i2).m427a(" unpacking ad unit bundle at ").m427a(m337h2).m428a(C0666e0.f463h);
                        z = false;
                        try {
                            C0660c0.m329b(m323b, "success", false);
                            c0675h0.m538a(m323b).m541c();
                            return false;
                        } catch (IOException unused2) {
                            new C0666e0.a().m427a("Failed to find or open ad unit bundle at path: ").m427a(m337h2).m428a(C0666e0.f464i);
                            C0660c0.m329b(m323b, "success", z);
                            c0675h0.m538a(m323b).m541c();
                            return z;
                        }
                    }
                }
                File file3 = file;
                randomAccessFile.close();
                file3.delete();
                C0660c0.m329b(m323b, "success", true);
                C0660c0.m318a(m323b, "file_sizes", c0667e1);
                c0675h0.m538a(m323b).m541c();
                return true;
            } catch (OutOfMemoryError unused3) {
                new C0666e0.a().m427a("Out of memory error - disabling AdColony.").m428a(C0666e0.f463h);
                C0653a.m159b().m646b(true);
                C0660c0.m329b(m323b, "success", false);
                c0675h0.m538a(m323b).m541c();
                return false;
            }
        } catch (IOException unused4) {
            z = false;
        }
    }

    /* renamed from: b */
    void m991b() {
        C0653a.m158a("FileSystem.save", new a());
        C0653a.m158a("FileSystem.delete", new b());
        C0653a.m158a("FileSystem.listing", new c());
        C0653a.m158a("FileSystem.load", new d());
        C0653a.m158a("FileSystem.rename", new e());
        C0653a.m158a("FileSystem.exists", new f());
        C0653a.m158a("FileSystem.extract", new g());
        C0653a.m158a("FileSystem.unpack_bundle", new h());
        C0653a.m158a("FileSystem.create_directory", new i());
    }

    /* renamed from: a */
    void m989a(String str, String str2, boolean z) throws IOException {
        BufferedWriter bufferedWriter;
        if (z) {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str), C0674h.f508a));
        } else {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str)));
        }
        bufferedWriter.write(str2);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m970a(C0675h0 c0675h0, File file) {
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        if (m990a(file)) {
            C0660c0.m329b(m323b, "success", true);
            c0675h0.m538a(m323b).m541c();
            return true;
        }
        C0660c0.m329b(m323b, "success", false);
        c0675h0.m538a(m323b).m541c();
        return false;
    }

    /* renamed from: a */
    boolean m990a(File file) {
        try {
            if (file.isDirectory()) {
                if (file.list().length == 0) {
                    return file.delete();
                }
                String[] list = file.list();
                if (list.length > 0) {
                    return m990a(new File(file, list[0]));
                }
                if (file.list().length == 0) {
                    return file.delete();
                }
                return false;
            }
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    StringBuilder m988a(String str, boolean z) throws IOException {
        BufferedReader bufferedReader;
        File file = new File(str);
        StringBuilder sb = new StringBuilder((int) file.length());
        if (z) {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file.getAbsolutePath()), C0674h.f508a));
        } else {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file.getAbsolutePath())));
        }
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
                sb.append("\n");
            } else {
                bufferedReader.close();
                return sb;
            }
        }
    }

    /* renamed from: a */
    private boolean m973a(String str) {
        return new File(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m969a(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "filepath");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            if (new File(m337h).mkdir()) {
                C0660c0.m329b(m323b, "success", true);
                c0675h0.m538a(m323b).m541c();
                return true;
            }
            C0660c0.m329b(m323b, "success", false);
            return false;
        } catch (Exception unused) {
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m968a(Runnable runnable) {
        if (this.f857a.isEmpty() && !this.f858b) {
            this.f858b = true;
            runnable.run();
        } else {
            this.f857a.push(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m965a() {
        this.f858b = false;
        if (this.f857a.isEmpty()) {
            return;
        }
        this.f858b = true;
        this.f857a.removeLast().run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m974b(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "filepath");
        C0653a.m159b().m675z().m964h();
        C0670f1 m323b = C0660c0.m323b();
        try {
            boolean m973a = m973a(m337h);
            C0660c0.m329b(m323b, "result", m973a);
            C0660c0.m329b(m323b, "success", true);
            c0675h0.m538a(m323b).m541c();
            return m973a;
        } catch (Exception e2) {
            C0660c0.m329b(m323b, "result", false);
            C0660c0.m329b(m323b, "success", false);
            c0675h0.m538a(m323b).m541c();
            e2.printStackTrace();
            return false;
        }
    }
}
