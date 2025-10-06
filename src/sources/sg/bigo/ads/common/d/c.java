package sg.bigo.ads.common.d;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import sg.bigo.ads.common.l.a.e;
import sg.bigo.ads.common.l.b.d;
import sg.bigo.ads.common.l.g;
import sg.bigo.ads.common.l.h;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public String f18465a = "";

    /* renamed from: b, reason: collision with root package name */
    public boolean f18466b = false;

    /* renamed from: c, reason: collision with root package name */
    protected int f18467c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f18468d = false;

    protected abstract String a();

    protected abstract void a(String str);

    protected abstract boolean a(String str, String str2);

    protected abstract String b();

    protected final void b(String str, String str2) {
        File file = new File(b());
        if (file.exists() || file.mkdir()) {
            try {
                FileWriter fileWriter = new FileWriter(new File(file, c()));
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
                sg.bigo.ads.common.k.a.a(0, 4, a(), "Write JS file successfully");
                a(str2);
            } catch (Exception e2) {
                sg.bigo.ads.common.k.a.a(0, a(), "write JS file error: " + e2.getMessage());
            }
        }
    }

    protected abstract boolean b(String str);

    protected abstract String c();

    public final void c(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(sg.bigo.ads.common.p.a.a(), new d(str));
        aVar.f18631g = e.h();
        g.a(aVar, new sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.a, sg.bigo.ads.common.l.c.d>() { // from class: sg.bigo.ads.common.d.c.1
            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ sg.bigo.ads.common.l.c.d a(sg.bigo.ads.common.l.c.a aVar2) {
                return new sg.bigo.ads.common.l.c.d(aVar2);
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, sg.bigo.ads.common.l.c.d dVar) {
                String a2 = dVar.a();
                if (TextUtils.isEmpty(a2) || !c.this.b(a2)) {
                    c.this.h();
                    return;
                }
                c.this.f18465a = a2;
                c.this.f18466b = true;
                sg.bigo.ads.common.k.a.a(0, 4, c.this.a(), "Fetch js from network successfully");
                sg.bigo.ads.common.f.c.a(0, new Runnable() { // from class: sg.bigo.ads.common.d.c.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.b(c.this.f18465a, str);
                    }
                });
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, h hVar) {
                sg.bigo.ads.common.k.a.a(0, 5, c.this.a(), "fetch js from network fail: " + hVar.getMessage());
                c.this.h();
            }
        });
    }

    protected abstract String d();

    protected abstract String e();

    protected abstract String f();

    public final void g() {
        if (a(e(), f())) {
            sg.bigo.ads.common.k.a.a(0, 3, a(), "start fetch newest js content: " + e());
            c(e());
        }
    }

    protected final void h() {
        if (this.f18466b) {
            return;
        }
        if (this.f18467c < 2) {
            sg.bigo.ads.common.k.a.a(0, 3, a(), "try to re-fetch JS content...");
            this.f18467c++;
            c(d());
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 5, a(), "the retry times has reached the limit");
        if (this.f18468d) {
            return;
        }
        this.f18468d = true;
        if (TextUtils.isEmpty(e())) {
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, a(), "start fetch newest js content: " + e());
        c(e());
    }

    public final String i() {
        File file = new File(b() + File.separator + c());
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    fileInputStream.close();
                    return sb.toString();
                }
                sb.append(readLine);
            }
        } catch (Exception e2) {
            sg.bigo.ads.common.k.a.a(0, a(), "get JS from file error: " + e2.getMessage());
            return null;
        }
    }

    public final boolean j() {
        return new File(b() + File.separator + c()).exists();
    }
}
