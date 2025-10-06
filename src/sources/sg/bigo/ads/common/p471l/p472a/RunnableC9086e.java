package sg.bigo.ads.common.p471l.p472a;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.InterfaceC9061g;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.p473b.AbstractC9090c;

/* renamed from: sg.bigo.ads.common.l.a.e */
/* loaded from: classes4.dex */
public class RunnableC9086e implements Runnable {

    /* renamed from: a */
    private static final Map<String, ExecutorService> f26387a = new HashMap();

    /* renamed from: b */
    private static InterfaceC9061g f26388b;

    /* renamed from: c */
    private final ExecutorService f26389c;

    /* renamed from: d */
    private final AbstractC9090c f26390d;

    /* renamed from: e */
    private final AbstractC9087b f26391e;

    public RunnableC9086e(ExecutorService executorService, AbstractC9090c abstractC9090c, AbstractC9087b abstractC9087b) {
        this.f26389c = executorService == null ? m30559a("DefaultNet", 5) : executorService;
        this.f26390d = abstractC9090c;
        this.f26391e = abstractC9087b;
    }

    /* renamed from: a */
    public static ExecutorService m30558a() {
        return m30559a("DefaultNet", 5);
    }

    /* renamed from: a */
    private static synchronized ExecutorService m30559a(String str, int i2) {
        ExecutorService executorService;
        synchronized (RunnableC9086e.class) {
            if (TextUtils.isEmpty(str)) {
                str = "DefaultNet";
            }
            Map<String, ExecutorService> map = f26387a;
            executorService = map.get(str);
            if (executorService == null) {
                executorService = new ThreadPoolExecutor(0, i2, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9059b(str));
                map.put(str, executorService);
            }
        }
        return executorService;
    }

    /* renamed from: a */
    public static void m30560a(InterfaceC9061g interfaceC9061g) {
        f26388b = interfaceC9061g;
    }

    /* renamed from: b */
    public static ExecutorService m30561b() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("ConfigNet", interfaceC9061g != null ? interfaceC9061g.mo30456a() : 3);
    }

    /* renamed from: c */
    public static ExecutorService m30562c() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("ReportNet", interfaceC9061g != null ? interfaceC9061g.mo30457b() : 2);
    }

    /* renamed from: d */
    public static ExecutorService m30563d() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("AdNet", interfaceC9061g != null ? interfaceC9061g.mo30458c() : 12);
    }

    /* renamed from: e */
    public static ExecutorService m30564e() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("CallbackNet", interfaceC9061g != null ? interfaceC9061g.mo30459d() : 3);
    }

    /* renamed from: f */
    public static ExecutorService m30565f() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("VastNet", interfaceC9061g != null ? interfaceC9061g.mo30460e() : 3);
    }

    /* renamed from: g */
    public static ExecutorService m30566g() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("TrackerNet", interfaceC9061g != null ? interfaceC9061g.mo30461f() : 10);
    }

    /* renamed from: h */
    public static ExecutorService m30567h() {
        InterfaceC9061g interfaceC9061g = f26388b;
        return m30559a("CreativeNet", interfaceC9061g != null ? interfaceC9061g.mo30462g() : 5);
    }

    /* renamed from: i */
    public static void m30568i() {
    }

    /* renamed from: a */
    protected void mo30548a(AbstractC9090c abstractC9090c, AbstractC9087b abstractC9087b) {
    }

    /* renamed from: j */
    public final void m30569j() {
        this.f26389c.execute(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC9087b abstractC9087b = this.f26391e;
        if (abstractC9087b != null) {
            abstractC9087b.mo30570a((AbstractC9087b) this.f26390d);
        }
        mo30548a(this.f26390d, this.f26391e);
    }
}
