package sg.bigo.ads.common.l.a;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.g;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, ExecutorService> f18615a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static g f18616b;

    /* renamed from: c, reason: collision with root package name */
    private final ExecutorService f18617c;

    /* renamed from: d, reason: collision with root package name */
    private final sg.bigo.ads.common.l.b.c f18618d;

    /* renamed from: e, reason: collision with root package name */
    private final sg.bigo.ads.common.l.b f18619e;

    public e(ExecutorService executorService, sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.b bVar) {
        this.f18617c = executorService == null ? a("DefaultNet", 5) : executorService;
        this.f18618d = cVar;
        this.f18619e = bVar;
    }

    public static ExecutorService a() {
        return a("DefaultNet", 5);
    }

    private static synchronized ExecutorService a(String str, int i2) {
        ExecutorService executorService;
        synchronized (e.class) {
            if (TextUtils.isEmpty(str)) {
                str = "DefaultNet";
            }
            Map<String, ExecutorService> map = f18615a;
            executorService = map.get(str);
            if (executorService == null) {
                executorService = new ThreadPoolExecutor(0, i2, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new sg.bigo.ads.common.f.b(str));
                map.put(str, executorService);
            }
        }
        return executorService;
    }

    public static void a(g gVar) {
        f18616b = gVar;
    }

    public static ExecutorService b() {
        g gVar = f18616b;
        return a("ConfigNet", gVar != null ? gVar.a() : 3);
    }

    public static ExecutorService c() {
        g gVar = f18616b;
        return a("ReportNet", gVar != null ? gVar.b() : 2);
    }

    public static ExecutorService d() {
        g gVar = f18616b;
        return a("AdNet", gVar != null ? gVar.c() : 12);
    }

    public static ExecutorService e() {
        g gVar = f18616b;
        return a("CallbackNet", gVar != null ? gVar.d() : 3);
    }

    public static ExecutorService f() {
        g gVar = f18616b;
        return a("VastNet", gVar != null ? gVar.e() : 3);
    }

    public static ExecutorService g() {
        g gVar = f18616b;
        return a("TrackerNet", gVar != null ? gVar.f() : 10);
    }

    public static ExecutorService h() {
        g gVar = f18616b;
        return a("CreativeNet", gVar != null ? gVar.g() : 5);
    }

    public static void i() {
    }

    protected void a(sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.b bVar) {
    }

    public final void j() {
        this.f18617c.execute(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        sg.bigo.ads.common.l.b bVar = this.f18619e;
        if (bVar != null) {
            bVar.a((sg.bigo.ads.common.l.b) this.f18618d);
        }
        a(this.f18618d, this.f18619e);
    }
}
