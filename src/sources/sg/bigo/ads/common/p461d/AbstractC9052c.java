package sg.bigo.ads.common.p461d;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.C9101h;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.C9096d;
import sg.bigo.ads.common.p478p.C9111a;

/* renamed from: sg.bigo.ads.common.d.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9052c {

    /* renamed from: a */
    public String f26237a = "";

    /* renamed from: b */
    public boolean f26238b = false;

    /* renamed from: c */
    protected int f26239c = 0;

    /* renamed from: d */
    protected boolean f26240d = false;

    /* renamed from: a */
    protected abstract String mo30358a();

    /* renamed from: a */
    protected abstract void mo30359a(String str);

    /* renamed from: a */
    protected abstract boolean mo30360a(String str, String str2);

    /* renamed from: b */
    protected abstract String mo30361b();

    /* renamed from: b */
    protected final void m30362b(String str, String str2) {
        File file = new File(mo30361b());
        if (file.exists() || file.mkdir()) {
            try {
                FileWriter fileWriter = new FileWriter(new File(file, mo30364c()));
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
                C9080a.m30531a(0, 4, mo30358a(), "Write JS file successfully");
                mo30359a(str2);
            } catch (Exception e2) {
                C9080a.m30532a(0, mo30358a(), "write JS file error: " + e2.getMessage());
            }
        }
    }

    /* renamed from: b */
    protected abstract boolean mo30363b(String str);

    /* renamed from: c */
    protected abstract String mo30364c();

    /* renamed from: c */
    public final void m30365c(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C9088a c9088a = new C9088a(C9111a.m30665a(), new C9091d(str));
        c9088a.f26403g = RunnableC9086e.m30567h();
        C9100g.m30590a(c9088a, new AbstractC9087b<C9088a, C9096d>() { // from class: sg.bigo.ads.common.d.c.1
            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ C9096d mo30373a(C9093a c9093a) {
                return new C9096d(c9093a);
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30374a(C9088a c9088a2, C9096d c9096d) {
                String m30587a = c9096d.m30587a();
                if (TextUtils.isEmpty(m30587a) || !AbstractC9052c.this.mo30363b(m30587a)) {
                    AbstractC9052c.this.m30370h();
                    return;
                }
                AbstractC9052c.this.f26237a = m30587a;
                AbstractC9052c.this.f26238b = true;
                C9080a.m30531a(0, 4, AbstractC9052c.this.mo30358a(), "Fetch js from network successfully");
                C9060c.m30439a(0, new Runnable() { // from class: sg.bigo.ads.common.d.c.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC9052c.this.m30362b(AbstractC9052c.this.f26237a, str);
                    }
                });
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30375a(C9088a c9088a2, C9101h c9101h) {
                C9080a.m30531a(0, 5, AbstractC9052c.this.mo30358a(), "fetch js from network fail: " + c9101h.getMessage());
                AbstractC9052c.this.m30370h();
            }
        });
    }

    /* renamed from: d */
    protected abstract String mo30366d();

    /* renamed from: e */
    protected abstract String mo30367e();

    /* renamed from: f */
    protected abstract String mo30368f();

    /* renamed from: g */
    public final void m30369g() {
        if (mo30360a(mo30367e(), mo30368f())) {
            C9080a.m30531a(0, 3, mo30358a(), "start fetch newest js content: " + mo30367e());
            m30365c(mo30367e());
        }
    }

    /* renamed from: h */
    protected final void m30370h() {
        if (this.f26238b) {
            return;
        }
        if (this.f26239c < 2) {
            C9080a.m30531a(0, 3, mo30358a(), "try to re-fetch JS content...");
            this.f26239c++;
            m30365c(mo30366d());
            return;
        }
        C9080a.m30531a(0, 5, mo30358a(), "the retry times has reached the limit");
        if (this.f26240d) {
            return;
        }
        this.f26240d = true;
        if (TextUtils.isEmpty(mo30367e())) {
            return;
        }
        C9080a.m30531a(0, 3, mo30358a(), "start fetch newest js content: " + mo30367e());
        m30365c(mo30367e());
    }

    /* renamed from: i */
    public final String m30371i() {
        File file = new File(mo30361b() + File.separator + mo30364c());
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
            C9080a.m30532a(0, mo30358a(), "get JS from file error: " + e2.getMessage());
            return null;
        }
    }

    /* renamed from: j */
    public final boolean m30372j() {
        return new File(mo30361b() + File.separator + mo30364c()).exists();
    }
}
